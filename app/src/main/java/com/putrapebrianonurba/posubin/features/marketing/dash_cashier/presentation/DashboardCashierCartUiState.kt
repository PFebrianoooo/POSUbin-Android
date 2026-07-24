package com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation

import com.putrapebrianonurba.posubin.domain.model.cart.response.Cart
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.form.CustomerFormState
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.form.CustomerPaymentFormState

data class DashboardCashierCartUiState(
    // EXCEPTION
    val isNoInternet: Boolean = false,
    val isLoading: Boolean = true,
    val errorMessage: String? = null,

    // DATA CART
    val cart: Cart? = null,

    // SKU
    val skuQtyField: Map<Int, String> = emptyMap(),

    // CUSTOMER FORM
    val customerForm: CustomerFormState = CustomerFormState(),
    val paymentForm: CustomerPaymentFormState = CustomerPaymentFormState()
)


