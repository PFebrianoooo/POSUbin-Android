package com.putrapebrianonurba.posubin.domain.model.cart.response

data class Cart(
    val cartId: Int,
    val items: List<SkuCart>,
    val total: Int

)