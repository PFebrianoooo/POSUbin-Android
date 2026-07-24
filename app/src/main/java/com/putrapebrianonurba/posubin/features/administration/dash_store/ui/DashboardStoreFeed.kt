package com.putrapebrianonurba.posubin.features.administration.dash_store.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Assignment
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.putrapebrianonurba.posubin.R
import com.putrapebrianonurba.posubin.core.components.EmptyContent
import com.putrapebrianonurba.posubin.core.components.ErrorToast
import com.putrapebrianonurba.posubin.core.components.ExpandableStoreInventoryCard
import com.putrapebrianonurba.posubin.core.components.IconButton
import com.putrapebrianonurba.posubin.core.components.StoreInventoryChartCard
import com.putrapebrianonurba.posubin.core.components.navigation.TopNavigationBar
import com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreFeedViewModel
import kotlinx.coroutines.delay

@Composable
fun DashboardStoreFeed(
    viewModel: DashboardStoreFeedViewModel,
    onNavigateAnalytics: () -> Unit,
    onNavigateTransaction: () -> Unit,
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
                viewModel.streamStoreInventory()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)

        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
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
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            // ANALYTICS NAVIGATION
            item {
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
            item {
                Text(
                    text = "Katalog Keramik",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier
                        .padding(start = 14.dp)
                )
            }

            // TOGGLE OPTION MENU
            item {
                // CONTAINER TAB ROW
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp)
                        .height(42.dp)
                        .border(
                            width = 2.dp,
                            color = MaterialTheme.colorScheme.onBackground,
                            shape = RoundedCornerShape(10.dp)
                        )
                        .clip(RoundedCornerShape(10.dp))
                ) {
                    // LIST TOGGLE BUTTON
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .background(
                                if (uiState.showOptions == 0)
                                    MaterialTheme.colorScheme.primary
                                else Color.White
                            )
                            .clickable { viewModel.toggleShowOptions(0) },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Daftar",
                            style = MaterialTheme.typography.bodyLarge,
                            color =
                                if (uiState.showOptions == 0)
                                    MaterialTheme.colorScheme.background
                                else MaterialTheme.colorScheme.secondary
                        )
                    }

                    // GRAPHIC TOGGLE BUTTON
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .background(
                                if (uiState.showOptions == 1)
                                    MaterialTheme.colorScheme.primary
                                else Color.White
                            )
                            .clickable { viewModel.toggleShowOptions(1) },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Grafik",
                            style = MaterialTheme.typography.bodyLarge,
                            color =
                                if (uiState.showOptions == 1)
                                    MaterialTheme.colorScheme.background
                                else MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }


            // INVENTORY TILES OPTIONS
            when {
                uiState.isLoading -> {  }
                uiState.inventories.isEmpty() -> {
                    item {
                        EmptyContent("Produk masih kosong\n ayo tambahkan terlebih dahulu")
                    }
                }
                else -> {
                    when(uiState.showOptions) {
                        0 -> {
                            itemsIndexed(uiState.inventories) { index, inventory ->
                                ExpandableStoreInventoryCard(index, inventory)
                            }
                        }
                        1 -> {
                            itemsIndexed(uiState.inventories) { index, inventory ->
                                StoreInventoryChartCard(index, inventory)
                            }
                        }
                    }
                }
            }
        }

        // TOP BAR
        TopNavigationBar(
            leading = {
                Text(
                    text = "Dashboard Toko",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            },
            trailing = {
                IconButton(
                    icon = Icons.AutoMirrored.Filled.Assignment,
                    size = 22.dp,
                    onClick = { onNavigateTransaction() }
                )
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
            ErrorToast(message = uiState.errorMessage.orEmpty(),)
        }
    }
}


