package com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.putrapebrianonurba.posubin.core.constants.CommonError
import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.core.utils.common.orEmpty
import com.putrapebrianonurba.posubin.domain.model.product.request.AddNewSkuRequest
import com.putrapebrianonurba.posubin.domain.model.product.request.AddNewTileRequest
import com.putrapebrianonurba.posubin.domain.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File
import javax.inject.Inject

@HiltViewModel
class DashboardTilesNewTileViewModel @Inject constructor(
    private val productRepository: ProductRepository
): ViewModel() {
    // UI STATE
    private val _uiState = MutableStateFlow(DashboardTilesNewTileUiState())
    val uiState= _uiState.asStateFlow()

    // MAIN FUNCTIONALITY
    fun performNewTile(context: Context) {
        val state = _uiState.value

        if (state.productName.isBlank() || state.skus.isEmpty()) {
            _uiState.update { it.copy(errorMessage = CommonError.CHOOSE_FIELD_AND_FILL.message) }
            return
        }

        viewModelScope.launch {
            val uploadedUrls = uploadImagesSequentially(context, state.selectedLocalImages)

            if (state.selectedLocalImages.isNotEmpty() && uploadedUrls.isEmpty()) {
                return@launch
            }

            val requestBody = AddNewTileRequest(
                name = state.productName,
                description = state.description,
                images = uploadedUrls,
                skus = state.skus
            )

            productRepository.postTile(requestBody).collect { result ->
                when (result) {
                    is Resource.Success -> {
                        _uiState.update {
                            it.copy(
                                productName = "",
                                description = "",
                                skus = emptyList(),
                                selectedLocalImages = emptyList(),
                                errorMessage = result.data?.message
                            )
                        }
                    }
                    else -> {
                        _uiState.update { it.copy(errorMessage = result.message) }
                    }
                }
            }
        }

    }

    private suspend fun uploadImagesSequentially(context: Context, uris: List<Uri>): List<String> {
        val uploadedUrls = mutableListOf<String>()
        var isErrorOccurred = false

        for (uri in uris) {
            val file = uriToFile(context, uri)
            if (file != null) {
                val requestFile = file.asRequestBody("image/*".toMediaTypeOrNull())
                val multipartBody = MultipartBody.Part.createFormData("image", file.name, requestFile)

                productRepository.uploadProductImage(multipartBody).collect { result ->
                    when (result) {
                        is Resource.Success -> {
                            uploadedUrls.add(result.data?.imageUrl.orEmpty())
                        }
                        else -> {
                            isErrorOccurred = true
                            _uiState.update { it.copy(errorMessage = result.message) }
                        }
                    }
                }
            }
            if (isErrorOccurred) return emptyList()
        }
        return uploadedUrls
    }

    private fun uriToFile(context: Context, uri: Uri): File? {
        return try {
            val file = File(context.cacheDir, "tile_${System.currentTimeMillis()}.jpg")
            context.contentResolver.openInputStream(uri)?.use { input ->
                file.outputStream().use { output -> input.copyTo(output) }
            }
            file
        } catch (e: Exception) { null }
    }

    fun performNewSkuToTemp() {
        val current = _uiState.value
        if (current.newSku.isBlank() || current.newPrice.isBlank()) {
            _uiState.update { it.copy(errorMessage = CommonError.CHOOSE_SIZE_AND_PRICE.message) }
            return
        }

        val priceInt = current.newPrice.toDoubleOrNull()
        if (priceInt == null) {
            _uiState.update { it.copy(errorMessage = CommonError.CHOOSE_PRICE.message) }
            return
        }

        val newSkuRequest = AddNewSkuRequest(sku = current.newSku, price = priceInt)
        _uiState.update { state ->
            state.copy(
                skus = state.skus + newSkuRequest,
                onSkusSelected = false,
                newSku = "",
                newPrice = ""
            )
        }
    }

    fun onImagesSelected(uris: List<Uri>) {
        val current = _uiState.value
        if ((current.selectedLocalImages.size + 1) > 5) {
            _uiState.update { it.copy(errorMessage = CommonError.CHOOSE_IMAGE_LESS_THAN_BOUNDS.message) }
            return
        } else {
            _uiState.update { it.copy(selectedLocalImages = it.selectedLocalImages + uris) }
        }
    }

    // OTHER FUNCTIONALITY
    fun resetErrorMessage() = _uiState.update { it.copy(errorMessage = null) }

    fun onProductNameChange(name: String) = _uiState.update { it.copy(productName = name) }

    fun onDescriptionChange(description: String)  = _uiState.update { it.copy(description = description) }

    fun onNewSkuChange(newSku: String) = _uiState.update { it.copy(newSku = newSku)}

    fun onNewPriceChange(newprice: String) = _uiState.update { it.copy(newPrice = newprice) }

    fun toggleSkuSheet() {
        _uiState.update { current ->
            if (current.onSkusSelected) {
                current.copy(onSkusSelected = false)
            } else {
                current.copy(
                    onSkusSelected = true,
                    newSku = "",
                    newPrice = ""
                )
            }
        }
    }

}