package com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.putrapebrianonurba.posubin.core.constants.CommonError
import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.domain.model.order.request.AddOrderRequest
import com.putrapebrianonurba.posubin.domain.repository.CartRepository
import com.putrapebrianonurba.posubin.domain.repository.OrderRepository
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.form.CustomerFormState
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.form.CustomerPaymentFormState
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
class DashboardCashierCartViewModel @Inject constructor(
    private val cartRepository: CartRepository,
    private val orderRepository: OrderRepository
): ViewModel() {
    // UI STATE
    private val _uiState = MutableStateFlow(DashboardCashierCartUiState())
    val uiState = _uiState.asStateFlow()

    // INIT
    init { streamCart() }

    // MAIN FUNCTIONALITY
    private fun streamCart() {
        viewModelScope.launch {
            cartRepository.getCart().collect { result ->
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
                            current.copy(cart = result.data)
                        }
                    }
                }
            }
        }
    }

    fun performOrder(context: Context, onSuccess: () -> Unit) {
        val state = _uiState.value
        val form = state.customerForm
        val payment = state.paymentForm

        val isFormInvalid = form.customerName.isBlank() ||
                form.customerPhone.isBlank() ||
                form.customerAddress.isBlank()

        val isPaymentInvalid = payment.paymentMethod.isBlank() ||
                payment.selectedLocalImage == null

        if (isFormInvalid || isPaymentInvalid) {
            _uiState.update { it.copy(errorMessage = CommonError.FILL_ALL_FIELD.message) }
            return
        }

        viewModelScope.launch {
            val uploadedProofUrl = uploadPaymentProof(context, payment.selectedLocalImage)

            if (uploadedProofUrl == null) {
                _uiState.update { it.copy(errorMessage = CommonError.FAILED_UPLOAD.message) }
                return@launch
            }

            val requestBody = AddOrderRequest(
                customerName = form.customerName,
                customerPhone = form.customerPhone,
                customerAddress = form.customerAddress,
                paymentMethod = payment.paymentMethod,
                paymentProofUrl = uploadedProofUrl
            )

            orderRepository.postOrder(requestBody).collect { result ->
                when (result) {
                    is Resource.Success -> {
                        _uiState.update {
                            it.copy(
                                customerForm = CustomerFormState(),
                                paymentForm = CustomerPaymentFormState(),
                                errorMessage = result.data?.message
                            )
                        }
                        onSuccess()
                    }
                    else -> {
                        _uiState.update { it.copy(errorMessage = result.message) }
                    }
                }
            }
        }
    }

    private suspend fun uploadPaymentProof(context: Context, uri: Uri): String? {
        var imageUrl: String? = null
        val file = uriToFile(context, uri) ?: return null

        val requestFile = file.asRequestBody("image/*".toMediaTypeOrNull())
        val multipartBody = MultipartBody.Part.createFormData("image", file.name, requestFile)

        orderRepository.uploadPaymentProofImage(multipartBody).collect { result ->
            when (result) {
                is Resource.Success -> {
                    imageUrl = result.data?.imageUrl
                }
                else -> {
                    _uiState.update { it.copy(errorMessage = result.message) }
                }
            }
        }
        return imageUrl
    }

    private fun uriToFile(context: Context, uri: Uri): File? {
        return try {
            val file = File(context.cacheDir, "proof_${System.currentTimeMillis()}.jpg")
            context.contentResolver.openInputStream(uri)?.use { input ->
                file.outputStream().use { output -> input.copyTo(output) }
            }
            file
        } catch (e: Exception) { null }
    }

    fun performDeleteSku(id: Int) {
        viewModelScope.launch {
            cartRepository.deleteSkuItem(id).collect { result ->
                _uiState.update { current ->
                    when(result) {
                        is Resource.Success -> {
                            streamCart()
                            current.copy(
                                errorMessage = result.data?.message
                            )
                        }
                        else -> {
                            current.copy(errorMessage = result.message)
                        }
                    }
                }
            }
        }
    }

    fun performIncreaseQty(id: Int) {
        viewModelScope.launch {
            cartRepository.increaseSkuItem(id).collect { result ->
                _uiState.update { current ->
                    when(result) {
                        is Resource.Success -> {
                            streamCart()
                            current.copy(
                                errorMessage = result.data?.message
                            )
                        }
                        else -> {
                            current.copy(errorMessage = result.message)
                        }
                    }
                }
            }
        }
    }

    fun performDecreaseQty(id: Int) {
        viewModelScope.launch {
            cartRepository.decreaseSkuItem(id).collect { result ->
                _uiState.update { current ->
                    when(result) {
                        is Resource.Success -> {
                            streamCart()
                            current.copy(
                                errorMessage = result.data?.message
                            )
                        }
                        else -> {
                            current.copy(errorMessage = result.message)
                        }
                    }
                }
            }
        }
    }

    fun performChangeQty(id: Int) {
        val currentQtyString = _uiState.value.skuQtyField[id] ?: return
        val qty = currentQtyString.toIntOrNull() ?: 0

        if (qty < 0) {
            _uiState.update { it.copy(errorMessage = CommonError.CHOOSE_QTY_MORE_THAN_ONE.message) }
            return
        }

        viewModelScope.launch {
            cartRepository.updateSkuItem(id = id, qty = qty).collect { result ->
                _uiState.update { current ->
                    when(result) {
                        is Resource.Success -> {
                            streamCart()
                            current.copy(
                                errorMessage = result.data?.message
                            )
                        }
                        else -> {
                            current.copy(errorMessage = result.message)
                        }
                    }
                }
            }
        }
    }

    // OTHER FUNCTIONALITY
    fun onValueChange(skuId: Int, newValue: String) {
        _uiState.update { current ->
            val newMap = current.skuQtyField.toMutableMap()
            newMap[skuId] = newValue
            current.copy(skuQtyField = newMap)
        }
    }

    fun resetErrorMessage() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    fun onCustomerNameChange(newValue: String) {
        _uiState.update {
            it.copy(customerForm = it.customerForm.copy(customerName = newValue))
        }
    }

    fun onCustomerPhoneChange(newValue: String) {
        _uiState.update {
            it.copy(customerForm = it.customerForm.copy(customerPhone = newValue))
        }
    }

    fun onCustomerAddressChange(newValue: String) {
        _uiState.update {
            it.copy(customerForm = it.customerForm.copy(customerAddress = newValue))
        }
    }

    fun onImageSelected(uri: Uri?) {
        _uiState.update {
            it.copy(paymentForm = it.paymentForm.copy(selectedLocalImage = uri))
        }
    }

    fun onPaymentSelected(paymentMethod: String) {
        _uiState.update {
            it.copy(paymentForm = it.paymentForm.copy(paymentMethod = paymentMethod))
        }
    }

    companion object {
        val paymentMethod = listOf("CASH", "TRANSFER")
    }

}