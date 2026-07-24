package com.putrapebrianonurba.posubin.core.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Remove
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.CachePolicy
import coil.request.ImageRequest
import com.putrapebrianonurba.posubin.R
import com.putrapebrianonurba.posubin.domain.model.cart.response.SkuCart

@Composable
fun CartSkuItemCard(
    index: Int,
    sku: SkuCart,
    onDeleteSku: (Int) -> Unit,
    onDecreaseQty: (Int) -> Unit,
    onIncreaseQty: (Int) -> Unit,
    textFieldValue: String,
    onValueChange: (String) -> Unit,
    onKeyboardDone: (Int) -> Unit,
    isVisibleRecommended: Boolean = false,
) {

    val context = LocalContext.current
    val imageRequest = remember(sku.thumbnail) {
        ImageRequest.Builder(context)
            .data(sku.thumbnail)
            .placeholder(R.drawable.ic_demand_thumbnail)
            .error(R.drawable.ic_demand_thumbnail)
            .diskCachePolicy(CachePolicy.ENABLED)
            .memoryCachePolicy(CachePolicy.ENABLED)
            .size(300)
            .build()
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp),
        color = MaterialTheme.colorScheme.onBackground,
        shape = RoundedCornerShape(10.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(7.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // PRODUCT NAME
                Text(
                    text = "${index + 1}. " + sku.product,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.secondary,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)

                )

                Text(
                    text = "Hapus",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.Red.copy(alpha = 0.5f),
                    modifier = Modifier
                        .clickable(
                            indication = null,
                            interactionSource = remember { MutableInteractionSource() },
                            onClick = { onDeleteSku(sku.skuId) }
                        )
                )
            }

            HorizontalDivider(
                color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f),
                thickness = 0.5.dp
            )

            // SKU PRODUCT
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    AsyncImage(
                        model = imageRequest,
                        contentDescription = sku.product,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(70.dp)
                            .clip(RoundedCornerShape(10.dp))
                    )

                    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        Text(
                            text = "Ukuran dipilih",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.secondary,
                        )

                        Text(
                            text = sku.sku,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.secondary,
                        )
                    }
                }

                // SKU QTY
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    // DECREASE BUTTON
                    IconButton(
                        icon = Icons.Outlined.Remove,
                        tint = Color.White,
                        modifier = Modifier
                            .clip(RoundedCornerShape(4.dp))
                            .background(MaterialTheme.colorScheme.primary),
                        size = 20.dp,
                        onClick = { onDecreaseQty(sku.skuId) },
                    )

                    // TEXT FIELD
                    BasicTextField(
                        value = textFieldValue,
                        placeholder = sku.qty.toString(),
                        onValueChange = { onValueChange(it) },
                        modifier = Modifier
                            .width(45.dp)
                            .height(25.dp),
                        onKeyboardDone = { onKeyboardDone(sku.skuId) }
                    )

                    // INCREASE
                    IconButton(
                        icon = Icons.Outlined.Add,
                        tint = Color.White,
                        modifier = Modifier
                            .clip(RoundedCornerShape(4.dp))
                            .background(MaterialTheme.colorScheme.primary),
                        size = 20.dp,
                        onClick = { onIncreaseQty(sku.skuId) },
                    )
                }


            }

            if (isVisibleRecommended) {
                HorizontalDivider(
                    color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f),
                    thickness = 0.5.dp
                )

                // RECOMMENDED QUANTITY
                Text(
                    text = "Direkomendasikan untuk varian keramik ini sebanyak ${sku.recommendedQty} buah",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Start
                )
            }
        }
    }
}