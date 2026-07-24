package com.putrapebrianonurba.posubin.features.owner.dash_overview.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.lifecycle.repeatOnLifecycle
import com.putrapebrianonurba.posubin.core.components.AnalyticsOverview
import com.putrapebrianonurba.posubin.core.components.ErrorToast
import com.putrapebrianonurba.posubin.core.components.navigation.TopNavigationBar
import com.putrapebrianonurba.posubin.features.owner.dash_overview.presentation.DashboardOverviewFeedViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive

@Composable
fun DashboardOverviewFeed (
    viewModel: DashboardOverviewFeedViewModel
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
                viewModel.streamOverview()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)

        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    LaunchedEffect(lifecycleOwner.lifecycle) {
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            while (isActive) {
                viewModel.streamOverview()
                delay(10000)
            }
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
                bottom = WindowInsets.navigationBars.asPaddingValues()
                    .calculateBottomPadding() + 55.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            when {
                uiState.isLoading -> {  }
                else -> {
                    item {
                        uiState.overview?.let { overview ->
                            AnalyticsOverview(overview)
                        }
                    }
                }
            }
        }

        // TOP BAR
        TopNavigationBar(
            modifier = Modifier.align(Alignment.TopCenter),
            leading = {
                // TEXT
                Text(
                    text = "Ikhstisar Bisnis",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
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
            ErrorToast(message = uiState.errorMessage.orEmpty())
        }
    }
}