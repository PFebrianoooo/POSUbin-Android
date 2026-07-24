package com.putrapebrianonurba.posubin.features.administration.dash_demand.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.putrapebrianonurba.posubin.core.components.BottomBarDetail
import com.putrapebrianonurba.posubin.core.components.BottomSheet
import com.putrapebrianonurba.posubin.core.components.DetailProduct
import com.putrapebrianonurba.posubin.core.components.ErrorToast
import com.putrapebrianonurba.posubin.core.components.IconButton
import com.putrapebrianonurba.posubin.core.components.TextButton
import com.putrapebrianonurba.posubin.core.components.TextOptionItem
import com.putrapebrianonurba.posubin.core.components.navigation.TopNavigationBar
import com.putrapebrianonurba.posubin.core.utils.common.orEmpty
import com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation.DashboardDemandDetailViewModel
import kotlinx.coroutines.delay

@Composable
fun DashboardDemandDetail(
    viewModel: DashboardDemandDetailViewModel,
    onNavigateBack: () -> Unit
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

    Box(modifier = Modifier.fillMaxSize()) {
        // CONTENT
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(
                top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding() + 40.dp,
                bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding() + 55.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            when {
                uiState.isLoading -> {}
                else -> {
                    item {
                        uiState.selectedTile?.let { tile ->
                            DetailProduct(
                                tile,
                                option = 2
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
                // ICON
                IconButton(
                    icon = Icons.Default.ArrowBackIosNew,
                    size = 22.dp,
                    onClick = onNavigateBack
                )
            }
        )

        // BOTTOM BAR
        BottomBarDetail(
            modifier = Modifier.align(Alignment.BottomCenter),
            onHandleClick = { viewModel.toggleSheet() }
        )

        // SHEET CART
        BottomSheet(
            isVisible = uiState.isSelected,
            onDismiss = { viewModel.toggleSheet() },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(
                    top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding() + 50.dp,
                    bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding(),
                )
        ) {
            // CONTENT
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // TITLE
                Text(
                    text = uiState.selectedTile?.name.orEmpty(),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.secondary,
                )

                HorizontalDivider(
                    color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f)
                )

                // SKUS & QUANTITY
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Pilihan Ukuran",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.secondary,
                    )
                    uiState.selectedTile?.skus.orEmpty().forEach { sku ->
                        val isSelected = uiState.selectedProductToCart?.skuId == sku.id
                        val currentQty = if (isSelected) uiState.selectedProductToCart?.quantity.toString() else "1"

                        TextOptionItem(
                            label = sku.sku,
                            selected = isSelected,
                            value = currentQty,
                            onSelected = { viewModel.onSkuSelected(sku.id) },
                            onValueChange = { viewModel.onQuantityChange(it) },
                            isVisible = true,
                            stock = sku.warehouseStock,
                            stockLabel = "Stok Gudang: "
                        )
                    }
                }

                // PROCEED BUTTON
                TextButton(
                    label = "Masukkan ke keranjang",
                    handleClick = { viewModel.performAddToCart() }
                )
            }
        }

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
    }
}