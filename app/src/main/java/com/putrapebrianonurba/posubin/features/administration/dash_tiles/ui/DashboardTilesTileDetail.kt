package com.putrapebrianonurba.posubin.features.administration.dash_tiles.ui

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.putrapebrianonurba.posubin.R
import com.putrapebrianonurba.posubin.core.components.BottomSheet
import com.putrapebrianonurba.posubin.core.components.ErrorToast
import com.putrapebrianonurba.posubin.core.components.IconButton
import com.putrapebrianonurba.posubin.core.components.OutlinedTextField
import com.putrapebrianonurba.posubin.core.components.TextButton
import com.putrapebrianonurba.posubin.core.components.navigation.TopNavigationBar
import com.putrapebrianonurba.posubin.core.utils.common.orEmpty
import com.putrapebrianonurba.posubin.core.utils.common.toRupiahFormat
import com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.DashboardTilesTileDetailViewModel
import kotlinx.coroutines.delay

@Composable
fun DashboardTilesTileDetail(
    viewModel: DashboardTilesTileDetailViewModel,
    onNavigateBack: () -> Unit
) {
    // UI STATE
    val uiState by viewModel.uiState.collectAsState()

    // CONTEXT
    val localContext = LocalContext.current

    // TOAST EFFECTS
    LaunchedEffect(uiState.errorMessage) {
        uiState.errorMessage?.let {
            delay(3000)
            viewModel.resetErrorMessage()
        }
    }

    // GET IMAGE FROM GALLERY
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetMultipleContents()
    ) { uris ->
        viewModel.onImagesSelected(uris)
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
                start = 14.dp,
                end = 14.dp
            ),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            when {
                uiState.isLoading -> {  }
                else -> {
                    // PRODUCT NAME
                    item {
                        OutlinedTextField(
                            label = "Nama Keramik",
                            value = uiState.tileForm.name,
                            placeholder = "",
                            onValueChange = { viewModel.onProductNameChange(it) },
                        )

                        Spacer(modifier = Modifier.height(10.dp))
                    }

                    // DESCRIPTION
                    item {
                        OutlinedTextField(
                            label = "Deskripsi Keramik",
                            value = uiState.tileForm.description,
                            placeholder = "",
                            onValueChange = { viewModel.onDescriptionChange(it) },
                        )

                        Spacer(modifier = Modifier.height(10.dp))
                    }

                    // IMAGES
                    item {
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth(),
                            color = MaterialTheme.colorScheme.onBackground,
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(7.dp)
                            ) {
                                // INFORMATION
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Gambar Keramik",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.secondary,
                                        lineHeight = 18.sp
                                    )

                                    IconButton(
                                        icon = Icons.Outlined.Add,
                                        tint = Color.White,
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(4.dp))
                                            .background(MaterialTheme.colorScheme.primary),
                                        size = 22.dp,
                                        onClick = {  galleryLauncher.launch("image/*") },
                                    )
                                }

                                // DIVIDER
                                HorizontalDivider(
                                    color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f),
                                    thickness = 0.5.dp
                                )

                                if (uiState.tileForm.images.isNotEmpty() || uiState.tileForm.selectedLocalImages.isNotEmpty()) {
                                    LazyRow(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    ) {
                                        items(uiState.tileForm.images) { imageUrl ->
                                            AsyncImage(
                                                model = imageUrl,
                                                placeholder = painterResource(R.drawable.ic_demand_thumbnail),
                                                error = painterResource(R.drawable.ic_demand_thumbnail),
                                                contentDescription = "DB Image",
                                                contentScale = ContentScale.Crop,
                                                modifier = Modifier
                                                    .size(70.dp)
                                                    .clip(RoundedCornerShape(10.dp))
                                            )
                                        }

                                        items(uiState.tileForm.selectedLocalImages) { localUri ->
                                            AsyncImage(
                                                model = localUri,
                                                placeholder = painterResource(R.drawable.ic_demand_thumbnail),
                                                error = painterResource(R.drawable.ic_demand_thumbnail),
                                                contentDescription = "Local Image",
                                                contentScale = ContentScale.Crop,
                                                modifier = Modifier
                                                    .size(70.dp)
                                                    .clip(RoundedCornerShape(10.dp))
                                            )
                                        }
                                    }
                                } else {
                                    Text(
                                        text = "Tidak ada gambar!",
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                }
                            }
                        }
                    }

                    // SKUS
                    item {
                        // CONTAINER
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth(),
                            color = MaterialTheme.colorScheme.onBackground,
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            // SUB CONTAINER
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(7.dp)
                            ){
                                // INFORMATION
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Ukuran Keramik",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.secondary,
                                        lineHeight = 18.sp
                                    )

                                    IconButton(
                                        icon = Icons.Outlined.Add,
                                        tint = Color.White,
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(4.dp))
                                            .background(MaterialTheme.colorScheme.primary),
                                        size = 22.dp,
                                        onClick = { viewModel.toggleSkuSheetForCreate() },
                                    )
                                }

                                // DIVIDER
                                HorizontalDivider(
                                    color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f),
                                    thickness = 0.5.dp
                                )

                                // SKUS INFORMATION
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .weight(1f),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Text(
                                            text = "No",
                                            style = MaterialTheme.typography.labelLarge,
                                            color = MaterialTheme.colorScheme.secondary,
                                        )

                                        Text(
                                            text = "Ukuran",
                                            style = MaterialTheme.typography.labelLarge,
                                            color = MaterialTheme.colorScheme.secondary,
                                        )
                                    }
                                    Text(
                                        text = "Harga",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.secondary,
                                    )
                                }

                                // SKUS
                                uiState.tileForm.skus.forEachIndexed { index, sku ->
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable(
                                                indication = null,
                                                interactionSource = remember { MutableInteractionSource() },
                                                onClick = { viewModel.toggleSkuSheetForEdit(sku) }
                                            ),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .weight(1f),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                                        ) {
                                            // NUMBER
                                            Text(
                                                text = "${index + 1}",
                                                style = MaterialTheme.typography.bodyLarge,
                                                color = MaterialTheme.colorScheme.secondary,
                                            )

                                            Text(
                                                text = sku.sku,
                                                style = MaterialTheme.typography.bodyLarge,
                                                color = MaterialTheme.colorScheme.secondary,
                                            )
                                        }

                                        Text(
                                            text = sku.price.toRupiahFormat(),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.secondary,
                                            textAlign = TextAlign.Center
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // CONFIRM NEW TILE
                    item {
                        TextButton(
                            label = "Perbarui",
                            handleClick = { viewModel.performUpdateTile(localContext) },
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
                    // ICON
                    IconButton(
                        icon = Icons.Default.ArrowBackIosNew,
                        size = 22.dp,
                        onClick = onNavigateBack
                    )

                    // TEXT
                    Text(
                        text = "Ubah Data Keramik",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            },
            trailing = {
                IconButton(
                    icon = Icons.Default.DeleteOutline,
                    size = 22.dp,
                    tint = Color.Red,
                    onClick = {
                        viewModel.performDeleteTile()
                    }
                )
            }
        )

        // SHEET
        BottomSheet(
            isVisible = uiState.skuSheet.isOpen,
            onDismiss = { viewModel.closeSheet() },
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
                AnimatedContent(
                    targetState = uiState.skuSheet.selectedSku != null,
                    transitionSpec = { fadeIn(tween(300)) togetherWith fadeOut(tween(300)) },
                ) { isEditMode ->
                    Text(
                        text = if (isEditMode) "Ubah Ukuran" else "Tambah Ukuran",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.secondary,
                    )
                }

                HorizontalDivider(color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f))

                // SKUS
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {
                    OutlinedTextField(
                        label = "Ukuran",
                        value = uiState.skuSheet.skuCode,
                        placeholder = "Masukkan ukuran keramik",
                        onValueChange = { viewModel.onNewSkuChange(it) },
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    OutlinedTextField(
                        label = "Harga",
                        value = uiState.skuSheet.price,
                        placeholder = "Masukkan harga keramik",
                        onValueChange = { viewModel.onNewPriceChange(it) },
                    )
                }

                // PROCEED BUTTON
                TextButton(
                    label = "Submit",
                    handleClick = { viewModel.performSubmitSku() }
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