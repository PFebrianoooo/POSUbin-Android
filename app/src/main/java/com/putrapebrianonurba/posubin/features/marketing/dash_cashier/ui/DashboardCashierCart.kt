package com.putrapebrianonurba.posubin.features.marketing.dash_cashier.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.putrapebrianonurba.posubin.core.components.BottomCartBar
import com.putrapebrianonurba.posubin.core.components.CartSkuItemCard
import com.putrapebrianonurba.posubin.core.components.EmptyContent
import com.putrapebrianonurba.posubin.core.components.ErrorToast
import com.putrapebrianonurba.posubin.core.components.IconButton
import com.putrapebrianonurba.posubin.core.components.navigation.TopNavigationBar
import com.putrapebrianonurba.posubin.core.utils.common.orEmpty
import com.putrapebrianonurba.posubin.core.utils.common.toRupiahFormat
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.DashboardCashierCartViewModel
import kotlinx.coroutines.delay

@Composable
fun DashboardCashierCart(
    viewModel: DashboardCashierCartViewModel,
    onNavigateBack: () -> Unit,
    onNavigateCheckout: () -> Unit
) {
    // UI STATE
    val uiState by viewModel.uiState.collectAsState()

    // TOAST EFFECT
    LaunchedEffect(uiState.errorMessage) {
        uiState.errorMessage?.let {
            delay(3000)
            viewModel.resetErrorMessage()
        }
    }

    // CONTAINER
    Box(modifier = Modifier.fillMaxSize()) {
        // CONTENT
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(
                top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding() + 55.dp,
                bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding() + 55.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            when {
                uiState.isLoading -> {}
                uiState.cart?.items.isNullOrEmpty() -> {
                    item {
                        EmptyContent("Keranjang masih kosong\nayo tambahkan terlebih dahulu")
                    }
                }
                else -> {
                    uiState.cart?.items?.let { sku ->
                        itemsIndexed(sku) { index, sku ->
                            CartSkuItemCard(
                                index = index,
                                sku = sku,
                                onDeleteSku = { viewModel.performDeleteSku(it) },
                                onDecreaseQty = { viewModel.performDecreaseQty(it) },
                                onIncreaseQty = { viewModel.performIncreaseQty(it) },
                                textFieldValue = uiState.skuQtyField[sku.skuId] ?: sku.qty.toString(),
                                onValueChange = { newValue -> viewModel.onValueChange(sku.skuId, newValue) },
                                onKeyboardDone = { viewModel.performChangeQty(sku.skuId)},
                            )
                        }
                    }
                }
            }
        }

        // TOP BAR
        TopNavigationBar(
            modifier = Modifier.align(Alignment.TopCenter),
            leading = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // ICON
                    IconButton(
                        icon = Icons.Default.ArrowBackIosNew,
                        size = 22.dp,
                        onClick = onNavigateBack
                    )

                    // TEXT
                    Text(
                        text = "Keranjang",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        )

        // TOAST
        AnimatedVisibility(
            visible = !uiState.errorMessage.isNullOrBlank(),
            enter = slideInVertically { it } + fadeIn(),
            exit = slideOutVertically { it } + fadeOut(),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 120.dp, start = 14.dp, end = 14.dp)
        ) {
            ErrorToast(message = uiState.errorMessage.orEmpty())
        }

        // BOTTOM BAR
        BottomCartBar(
            label = "Checkout",
            summary = if (uiState.cart?.total.orEmpty() > 0)
                "Total: Rp. ${uiState.cart?.total.toRupiahFormat()} "
            else "",
            modifier = Modifier.align(Alignment.BottomCenter),
            onCheckout = { if (!uiState.cart?.items.isNullOrEmpty()) onNavigateCheckout() }
        )

    }
}