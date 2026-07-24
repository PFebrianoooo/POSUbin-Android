package com.putrapebrianonurba.posubin.features.marketing.dash_cashier.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import com.putrapebrianonurba.posubin.R
import com.putrapebrianonurba.posubin.core.components.BottomSheet
import com.putrapebrianonurba.posubin.core.components.EmptyContent
import com.putrapebrianonurba.posubin.core.components.ErrorToast
import com.putrapebrianonurba.posubin.core.components.TextButton
import com.putrapebrianonurba.posubin.core.components.TextOptionItem
import com.putrapebrianonurba.posubin.core.components.TileItemCard
import com.putrapebrianonurba.posubin.core.components.navigation.SearchTopNavigationBar
import com.putrapebrianonurba.posubin.core.utils.common.orEmpty
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.DashboardCashierFeedViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive

@Composable
fun DashboardCashierFeed(
    viewModel: DashboardCashierFeedViewModel,
    onSearchClick: () -> Unit,
    onNavigateCart: () -> Unit,
    onNavigateAnalytics: () -> Unit,
    onNavigateDetail: (Int) -> Unit,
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

    // LIFECYCLE
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                viewModel.streamProductsTile()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)

        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    LaunchedEffect(lifecycleOwner.lifecycle) {
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            while (isActive) {
                viewModel.streamProductsTile()
                delay(10000)
            }
        }
    }

    // CONTAINER
    Box(modifier = Modifier.fillMaxSize()) {
        // CONTENT
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(
                top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding() + 60.dp,
                bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding() + 55.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // ANALYTICS
            item(span = { GridItemSpan(2) }) {
                Image(
                    painter = painterResource(R.drawable.ic_analytics),
                    contentDescription = R.drawable.ic_analytics.toString(),
                    modifier = Modifier
                        .padding(
                            start = 14.dp,
                            end = 14.dp
                        )
                        .clip(RoundedCornerShape(10.dp))
                        .clickable(
                            indication = null,
                            interactionSource = remember { MutableInteractionSource() },
                            onClick = { onNavigateAnalytics() }
                        )
                )
            }

            // CATALOGUE TITLE
            item(span = { GridItemSpan(2) }) {
                Text(
                    text = "Katalog Keramik",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier
                        .padding(start = 14.dp)
                )
            }

            when {
                uiState.isLoading -> {  }
                uiState.tiles.isEmpty() -> {
                    item(span = { GridItemSpan(2) }) {
                        EmptyContent("Produk masih kosong\n ayo tambahkan terlebih dahulu")
                    }
                }
                else -> {
                    // PRODUCT GRID
                    itemsIndexed(uiState.tiles) { index, tile ->
                        TileItemCard(
                            index = index,
                            tile = tile,
                            onCardClicked = { onNavigateDetail(it) },
                            addToCart = {
                                viewModel.toggleSheet(tile.id)
                            }
                        )
                    }
                }
            }

        }

        // TOP BAR
        SearchTopNavigationBar(
            modifier = Modifier
                .align(Alignment.TopCenter),
            onSearchClick = { onSearchClick() },
            onNavigateCart = { onNavigateCart() }
        )

        // SHEET CART
        BottomSheet(
            isVisible = uiState.isSelected,
            onDismiss = { viewModel.toggleSheet() },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(
                    top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding() + 50.dp,
                    bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding() + 50.dp,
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
                            stock = sku.storeStock,
                            stockLabel = "Stok Toko: "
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