package com.putrapebrianonurba.posubin.features.marketing.dash_cashier.ui

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.putrapebrianonurba.posubin.R
import com.putrapebrianonurba.posubin.core.components.BottomCartBar
import com.putrapebrianonurba.posubin.core.components.CustomerFormCard
import com.putrapebrianonurba.posubin.core.components.CustomerPaymentFormCard
import com.putrapebrianonurba.posubin.core.components.ErrorToast
import com.putrapebrianonurba.posubin.core.components.IconButton
import com.putrapebrianonurba.posubin.core.components.OutlinedTextField
import com.putrapebrianonurba.posubin.core.components.SkuItemCard
import com.putrapebrianonurba.posubin.core.components.navigation.TopNavigationBar
import com.putrapebrianonurba.posubin.core.utils.common.orEmpty
import com.putrapebrianonurba.posubin.core.utils.common.statusFormatter
import com.putrapebrianonurba.posubin.core.utils.common.toRupiahFormat
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.DashboardCashierCartViewModel
import kotlinx.coroutines.delay

@Composable
fun DashboardCashierCheckout(
    viewModel: DashboardCashierCartViewModel,
    onNavigateBack: () -> Unit,
    onNavigateTransaction: () -> Unit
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

    // GET IMAGE FROM GALLERY
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        viewModel.onImageSelected(uri)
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
                else -> {
                    // CART ITEMS
                    uiState.cart?.items?.let { skus ->
                        itemsIndexed(skus) { index, sku ->
                            SkuItemCard(
                                index = index,
                                sku = sku
                            )
                        }
                    }

                    // CUSTOMER FORM
                    item {
                        CustomerFormCard {
                            // NAME
                            OutlinedTextField(
                                value = uiState.customerForm.customerName,
                                label = "Nama",
                                placeholder = "Masukkan nama pelanggan",
                                onValueChange = { viewModel.onCustomerNameChange(it) },
                                color = MaterialTheme.colorScheme.onBackground,
                                modifier = Modifier.padding(top = 8.dp)
                            )

                            // PHONE
                            OutlinedTextField(
                                value = uiState.customerForm.customerPhone,
                                label = "Nomor Telp",
                                placeholder = "Masukkan no telp pelanggan",
                                onValueChange = { viewModel.onCustomerPhoneChange(it) },
                                color = MaterialTheme.colorScheme.onBackground
                            )

                            // ADDRESS
                            OutlinedTextField(
                                value = uiState.customerForm.customerAddress,
                                label = "Alamat",
                                placeholder = "Masukkan alamat pelanggan",
                                onValueChange = { viewModel.onCustomerAddressChange(it) },
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        }
                    }

                    // PAYMENT PROOF
                    item {
                        CustomerPaymentFormCard {
                            // TOGGLE PAYMENT METHOD
                            DashboardCashierCartViewModel.paymentMethod.forEach {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(30.dp)
                                        .clickable(
                                            indication = null,
                                            interactionSource = remember { MutableInteractionSource() },
                                            onClick = { viewModel.onPaymentSelected(it) }
                                        ),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                                ) {
                                    RadioButton(
                                        selected = uiState.paymentForm.paymentMethod == it,
                                        onClick = null,
                                        modifier = Modifier.scale(0.75f)
                                    )

                                    Text(
                                        text = statusFormatter(it),
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = MaterialTheme.colorScheme.secondary,
                                    )
                                }
                            }

                            // UPLOAD IMAGE
                            AnimatedVisibility(
                                visible = uiState.paymentForm.paymentMethod != "",
                                enter = fadeIn() + expandVertically(),
                                exit = fadeOut() + shrinkVertically()
                            ) {
                                Column(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Row(modifier = Modifier.fillMaxWidth()) {
                                        Text(
                                            text = "Tambah Bukti Pembayaran",
                                            style = MaterialTheme.typography.bodyLarge,
                                            color = MaterialTheme.colorScheme.secondary,
                                            modifier = Modifier.weight(1f)
                                        )

                                        IconButton(
                                            icon = Icons.Default.Add,
                                            size = 14.dp,
                                            onClick = { galleryLauncher.launch("image/*") }
                                        )
                                    }

                                    if (uiState.paymentForm.selectedLocalImage != null) {
                                        AsyncImage(
                                            model = uiState.paymentForm.selectedLocalImage,
                                            placeholder = painterResource(R.drawable.ic_demand_thumbnail),
                                            error = painterResource(R.drawable.ic_demand_thumbnail),
                                            contentDescription = uiState.paymentForm.selectedLocalImage.toString(),
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier
                                                .size(70.dp)
                                                .clip(RoundedCornerShape(10.dp))
                                        )
                                    }
                                }
                            }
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
                        text = "Checkout",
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
            label = "Buat Pesanan",
            summary = if (uiState.cart?.total.orEmpty() > 0)
                "Total: Rp. ${uiState.cart?.total.toRupiahFormat()} "
            else "",
            modifier = Modifier.align(Alignment.BottomCenter),
            onCheckout = {
                viewModel.performOrder(
                    context = context,
                    onSuccess = {
                        onNavigateTransaction()
                    }
                )
            }
        )

    }
}