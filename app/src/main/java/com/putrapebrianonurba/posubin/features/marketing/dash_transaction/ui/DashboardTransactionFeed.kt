package com.putrapebrianonurba.posubin.features.marketing.dash_transaction.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.putrapebrianonurba.posubin.R
import com.putrapebrianonurba.posubin.core.components.EmptyContent
import com.putrapebrianonurba.posubin.core.components.ErrorToast
import com.putrapebrianonurba.posubin.core.components.OrderHistoryItemCard
import com.putrapebrianonurba.posubin.core.components.navigation.TopNavigationBar
import com.putrapebrianonurba.posubin.features.marketing.dash_transaction.presentation.DashboardTransactionFeedViewModel
import kotlinx.coroutines.delay

@Composable
fun DashboardTransactionFeed(
    viewModel: DashboardTransactionFeedViewModel,
    onNavigateDetail: (Int) -> Unit
) {
    // UI STATE
    val uiState by viewModel.uiState.collectAsState()

    // CONTEXT
    val context = LocalContext.current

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
                uiState.isLoading -> {  }
                uiState.orders.isEmpty() -> {
                    item {
                        EmptyContent("Riwayat transaksi masih kosong")
                    }
                }
                else -> {
                    items(uiState.orders) { order ->
                        OrderHistoryItemCard(
                            order = order,
                            onClick = { onNavigateDetail(it) },
                            onPaymentProofClicked = { payment ->
                                viewModel.onTogglePaymentProof(payment)
                            },
                            isVisible = true,
                            onDownloadReceipt = { id ->
                                if(order.status == "COMPLETED") {
                                    viewModel.downloadInvoicePdf(
                                        id = id,
                                        context = context,
                                        onDownloadSuccess = {
                                            viewModel.showToast()
                                        }
                                    )
                                }
                            }
                        )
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
                    text = "Riwayat Transaksi",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        )

        // PREVIEW PAYMENT PROOF IMAGE
        AnimatedVisibility(
            visible = uiState.isPreviewVisible,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier.align(Alignment.Center)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = { viewModel.onClosePreview() }
                    ),
                contentAlignment = Alignment.Center
            ) {

                AsyncImage(
                    model = uiState.selectedImage,
                    contentDescription = uiState.selectedImage.toString(),
                    placeholder = painterResource(R.drawable.ic_demand_thumbnail),
                    error = painterResource(R.drawable.ic_demand_thumbnail),
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .aspectRatio(3f / 4f)
                        .padding(horizontal = 14.dp)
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