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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.putrapebrianonurba.posubin.core.components.ErrorToast
import com.putrapebrianonurba.posubin.core.components.IconButton
import com.putrapebrianonurba.posubin.core.components.OutlinedTextField
import com.putrapebrianonurba.posubin.core.components.TextButton
import com.putrapebrianonurba.posubin.core.components.navigation.TopNavigationBar
import com.putrapebrianonurba.posubin.core.utils.common.dateFormatter
import com.putrapebrianonurba.posubin.core.utils.common.orEmpty
import com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation.DashboardDemandEoqViewModel
import kotlinx.coroutines.delay

@Composable
fun DashboardDemandEoq(
    viewModel: DashboardDemandEoqViewModel,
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

    // CONTAINER
    Box(modifier = Modifier.fillMaxSize()) {
        // CONTENT
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(
                    top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding() + 70.dp,
                    bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding() + 55.dp,
                    start = 14.dp,
                    end = 14.dp
                ),
            verticalArrangement = Arrangement.spacedBy(25.dp)
        ) {
            when {
                uiState.isLoading -> {}
                else -> {
                    // ORDERING COST
                    OutlinedTextField(
                        value = uiState.orderingCost,
                        onValueChange = { viewModel.onOrderingCostChange(it) },
                        label = "Biaya Pemesanan",
                        placeholder = uiState.currentOrderingCost
                    )

                    // HOLDING COST
                    OutlinedTextField(
                        value = uiState.holdingCost,
                        onValueChange = { viewModel.onHoldingCostChange(it) },
                        label = "Biaya Penyimpanan",
                        placeholder = uiState.currentHoldingCost
                    )

                    Text(
                        text = "Diperbarui Terakhir pada\n ${dateFormatter(uiState.latestDate)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.End
                    )

                    // ACTION
                    TextButton(
                        label = "Simpan Perubahan",
                        handleClick = { viewModel.performUpdateEoq() }
                    )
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
                        text = "Parameter EOQ",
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