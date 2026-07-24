package com.putrapebrianonurba.posubin.features.marketing.dash_reception.ui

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.HorizontalDivider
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
import com.putrapebrianonurba.posubin.core.components.BottomSheet
import com.putrapebrianonurba.posubin.core.components.DemandHistoryDetailItemCard
import com.putrapebrianonurba.posubin.core.components.ErrorToast
import com.putrapebrianonurba.posubin.core.components.IconButton
import com.putrapebrianonurba.posubin.core.components.TextButton
import com.putrapebrianonurba.posubin.core.components.TextOptionItem
import com.putrapebrianonurba.posubin.core.components.navigation.TopNavigationBar
import com.putrapebrianonurba.posubin.core.utils.common.statusFormatter
import com.putrapebrianonurba.posubin.features.marketing.dash_reception.presentation.DashboardReceptionDetailViewModel
import kotlinx.coroutines.delay

@Composable
fun DashboardReceptionDetail(
    viewModel: DashboardReceptionDetailViewModel,
    onNavigateBack: () -> Unit
) {
    // UI STATE
    val uiState by viewModel.uiState.collectAsState()

    // TOAST EFFECTS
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
                viewModel.streamDemandHistoryDetail()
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
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // HISTORIES
            when {
                uiState.isLoading -> { }
                else -> {
                    item {
                        DemandHistoryDetailItemCard(
                            type = "Penerimaan",
                            historyDetail = uiState.selectedDetail,
                            isVisible = viewModel.onProgressDone(),
                            handleNewProgress =  { viewModel.toggleSheet() }
                        )
                    }
                }
            }
        }

        // TOP BAR
        TopNavigationBar(
            modifier = Modifier.align(Alignment.TopCenter),
            leading = {
                IconButton(
                    icon = Icons.Default.ArrowBackIosNew,
                    size = 22.dp,
                    onClick = onNavigateBack
                )
            }
        )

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
                    text = "Tambah Progress Permintaan",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.secondary,
                )

                HorizontalDivider(
                    color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f)
                )

                // SKUS & QUANTITY
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Status Permintaan",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.secondary,
                    )

                    DashboardReceptionDetailViewModel
                        .restockStatus
                        .forEachIndexed { index, status ->
                            val isSelected = uiState.newProgress?.status == status
                            val currentNote = if (isSelected) uiState.newProgress?.note.toString() else ""

                            TextOptionItem(
                                label = statusFormatter(status),
                                selected = isSelected,
                                value = currentNote,
                                onSelected = { viewModel.onStatusSelected(status) },
                                onValueChange = { viewModel.onNoteChange(it) },
                                modifier = Modifier.width(150.dp)
                            )
                        }
                }

                // PROCEED BUTTON
                TextButton(
                    label = "Submit",
                    handleClick = { viewModel.performNewProgress() }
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