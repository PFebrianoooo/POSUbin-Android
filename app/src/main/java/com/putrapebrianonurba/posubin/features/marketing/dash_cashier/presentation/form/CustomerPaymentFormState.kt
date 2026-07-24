package com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.form

import android.net.Uri

data class CustomerPaymentFormState(
    val paymentMethod: String = "",
    val selectedLocalImage: Uri? = null
)
