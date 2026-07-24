package com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation

import android.content.Context
import android.net.Uri
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.putrapebrianonurba.posubin.core.constants.CommonError
import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.core.utils.common.orEmpty
import com.putrapebrianonurba.posubin.data.remote.dto.product.request.UpdateSkuItemRequestDto
import com.putrapebrianonurba.posubin.data.remote.dto.product.request.UpdateTileRequestDto
import com.putrapebrianonurba.posubin.domain.model.product.response.Sku
import com.putrapebrianonurba.posubin.domain.repository.ProductRepository
import com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.form.SkuSheetFormState
import com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.form.TileFormState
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
class DashboardTilesTileDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val productRepository: ProductRepository
): ViewModel() {
    // UI STATE
    private val _uiState = MutableStateFlow(DashboardTilesTileDetailUiState())
    val uiState = _uiState.asStateFlow()

    // SAVED STATE
    private val productId = savedStateHandle["id"] ?: 0

    // INITIALIZER
    init {
        streamTileDetail()
    }

    // MAIN FUNCTIONALITY
    private fun streamTileDetail() {
        viewModelScope.launch {
            productRepository.getTileDetail(productId).collect { result ->
                _uiState.update { current ->
                    when(result) {
                        is Resource.NoInternet -> {
                            current.copy(isNoInternet = result.noInternet)
                        }
                        is Resource.Error -> {
                            current.copy(errorMessage = result.message)
                        }
                        is Resource.Loading -> {
                            current.copy(isLoading = result.isLoading)
                        }
                        is Resource.Success -> {
                            val tile = result.data
                            current.copy(
                                tileForm = TileFormState(
                                    name = tile?.name.orEmpty(),
                                    description = tile?.description.orEmpty(),
                                    images = tile?.images ?: emptyList(),
                                    skus = tile?.skus ?: emptyList(),
                                )
                            )
                        }
                    }
                }
            }
        }
    }

    fun performUpdateTile(context: Context) {
        val state = _uiState.value
        val form = state.tileForm

        if (form.name.isBlank() || form.skus.isEmpty()) {
            _uiState.update { it.copy(errorMessage = CommonError.CHOOSE_FIELD_AND_FILL.message) }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            val newUploadedUrls = uploadImagesSequentially(context, form.selectedLocalImages)

            if (form.selectedLocalImages.isNotEmpty() && newUploadedUrls.isEmpty()) {
                _uiState.update { it.copy(isLoading = false) }
                return@launch
            }

            val imagesToRemove = if (newUploadedUrls.isNotEmpty()) form.images else emptyList()

            val skuPayloads = form.skus.map {
                UpdateSkuItemRequestDto(
                    skuId = if (it.id == 0) null else it.id,
                    sku = it.sku,
                    price = it.price
                )
            }

            val updateRequestBody = UpdateTileRequestDto(
                name = form.name,
                description = form.description,
                skus = skuPayloads,
                imagesToRemove = imagesToRemove,
                images = newUploadedUrls
            )

            productRepository.updateTile(productId, updateRequestBody).collect { result ->
                _uiState.update { it.copy(isLoading = false) }
                when (result) {
                    is Resource.Success -> {
                        streamTileDetail()
                        _uiState.update { it.copy(errorMessage = result.data?.message) }
                    }
                    else -> {
                        _uiState.update { it.copy(errorMessage = result.message) }
                    }
                }
            }
        }
    }

    fun performDeleteTile() {
        viewModelScope.launch {
            productRepository.deleteTile(productId).collect { result ->
                _uiState.update { current ->
                    when(result) {
                        is Resource.Success -> {
                            current.copy(errorMessage = result.data?.message)
                        }
                        else -> {
                            current.copy(errorMessage = result.message)
                        }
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
            val file = File(context.cacheDir, "tile_update_${System.currentTimeMillis()}.jpg")
            context.contentResolver.openInputStream(uri)?.use { input ->
                file.outputStream().use { output -> input.copyTo(output) }
            }
            file
        } catch (e: Exception) { null }
    }

    fun performSubmitSku() {
        val form = _uiState.value.tileForm
        val sheet = _uiState.value.skuSheet
        val priceDouble = sheet.price.toDoubleOrNull()

        if (sheet.skuCode.isBlank() || sheet.price.isBlank()) {
            _uiState.update { it.copy(errorMessage = CommonError.CHOOSE_SIZE_AND_PRICE.message) }
            return
        }

        if (priceDouble == null) {
            _uiState.update { it.copy(errorMessage = CommonError.CHOOSE_PRICE.message) }
            return
        }

        _uiState.update { current ->
            val updatedSkus =
                if (sheet.selectedSku != null) {
                    form.skus.map { if (it.id == sheet.selectedSku.id)
                        it.copy(sku = sheet.skuCode, price = priceDouble) else it
                    }
                } else {
                    form.skus + Sku(id = 0, sku = sheet.skuCode, price = priceDouble)
                }

            current.copy(
                tileForm = current.tileForm.copy(skus = updatedSkus),
                skuSheet = SkuSheetFormState()
            )
        }
    }

    fun onImagesSelected(uris: List<Uri>) {
        val form = _uiState.value.tileForm
        val totalPredictions = form.images.size + form.selectedLocalImages.size + uris.size

        if (totalPredictions > 5) {
            _uiState.update { it.copy(errorMessage = CommonError.CHOOSE_IMAGE_LESS_THAN_BOUNDS.message) }
            return
        }

        _uiState.update {
            it.copy(tileForm = form.copy(
                selectedLocalImages = it.tileForm.selectedLocalImages + uris)
            )
        }
    }

    // OTHER FUNCTIONALITY
    fun resetErrorMessage() = _uiState.update { it.copy(errorMessage = null) }

    fun onProductNameChange(name: String) = _uiState.update {
        it.copy(tileForm = it.tileForm.copy(name = name))
    }

    fun onDescriptionChange(description: String) = _uiState.update {
        it.copy(tileForm = it.tileForm.copy(description = description))
    }

    fun onNewSkuChange(newSku: String) = _uiState.update {
        it.copy(skuSheet = it.skuSheet.copy(skuCode = newSku))
    }

    fun onNewPriceChange(newPrice: String) = _uiState.update {
        it.copy(skuSheet = it.skuSheet.copy(price = newPrice))
    }

    fun closeSheet() = _uiState.update {
        it.copy(skuSheet = it.skuSheet.copy(isOpen = false, selectedSku = null))
    }

    fun toggleSkuSheetForCreate() {
        _uiState.update { current ->
            current.copy(
                skuSheet = SkuSheetFormState(
                    isOpen = !current.skuSheet.isOpen
                )
            )
        }
    }

    fun toggleSkuSheetForEdit(sku: Sku) {
        _uiState.update { current ->
            current.copy(
                skuSheet = SkuSheetFormState(
                    isOpen = true,
                    selectedSku = sku,
                    skuCode = sku.sku,
                    price = sku.price.toInt().toString()
                )
            )
        }
    }
}