package com.putrapebrianonurba.posubin.features.administration.dash_tiles.ui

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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.putrapebrianonurba.posubin.core.components.AddTileItemCard
import com.putrapebrianonurba.posubin.core.components.ErrorToast
import com.putrapebrianonurba.posubin.core.components.TileItemCard
import com.putrapebrianonurba.posubin.core.components.navigation.TopNavigationBar
import com.putrapebrianonurba.posubin.core.utils.common.orEmpty
import com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.DashboardTilesFeedViewModel
import kotlinx.coroutines.delay

@Composable
fun DashboardTilesFeed(
    viewModel: DashboardTilesFeedViewModel,
    onNavigateAddNewTile: () -> Unit,
    onNavigateDetail: (Int) -> Unit
) {
    // UI STATE
    val uiState by viewModel.uiState.collectAsState()

    // LIFECYCLE
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                viewModel.streamProductTile()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)

        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }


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
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(
                top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding() + 55.dp,
                bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding() + 55.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // CREATE NEW TILE DATA
            item {
                AddTileItemCard(
                    isEnabled = !uiState.isNoInternet,
                    index = 0,
                    onCardClicked = { onNavigateAddNewTile() }
                )
            }

            // TILES CATALOGUE
            when {
                uiState.isLoading -> { }
                else -> {
                    itemsIndexed(uiState.tiles) { index, tile ->
                        TileItemCard(
                            index = index + 1,
                            tile = tile,
                            onCardClicked = { onNavigateDetail(it) },
                            showAddButton = false,
                            addToCart = {  }
                        )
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
                    // TEXT
                    Text(
                        text = "Manajemen Keramik",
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
    }
}