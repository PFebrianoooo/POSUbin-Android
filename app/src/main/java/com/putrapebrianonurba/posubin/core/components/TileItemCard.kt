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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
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
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.CachePolicy
import coil.request.ImageRequest
import com.putrapebrianonurba.posubin.R
import com.putrapebrianonurba.posubin.domain.model.product.response.Tile

@Composable
fun TileItemCard(
    index: Int,
    tile: Tile,
    onCardClicked: (Int) -> Unit,
    showAddButton: Boolean = true,
    addToCart: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val context = LocalContext.current
    val isLeft = index % 2 == 0

    val imageRequest = remember(tile.thumbnail) {
        ImageRequest.Builder(context)
            .data(tile.thumbnail)
            .placeholder(R.drawable.ic_demand_thumbnail)
            .error(R.drawable.ic_demand_thumbnail)
            .diskCachePolicy(CachePolicy.ENABLED)
            .memoryCachePolicy(CachePolicy.ENABLED)
            .size(300)
            .build()
    }

    Surface(
        modifier = Modifier
            .padding(
                start = if (isLeft) 14.dp else 0.dp,
                end = if (isLeft) 0.dp else 14.dp
            )
            .clickable(
                indication = null,
                interactionSource = interactionSource,
                onClick = {onCardClicked(tile.id)}
            ),
        shape = RoundedCornerShape(10.dp),
        color = MaterialTheme.colorScheme.onBackground,
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // THUMBNAIL
            AsyncImage(
                model = imageRequest,
                contentDescription = tile.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .clip(RoundedCornerShape(10.dp))
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                // PRODUCT NAME
                Text(
                    text = tile.name,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.secondary,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 18.sp,
                    maxLines = 2,
                    modifier = Modifier.height(32.dp)
                )

                // PRICE  & ADD TO CART
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // PRICE
                    Text(
                        text = "Rp. ${tile.priceMin}",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.primary,
                        maxLines = 1,
                        textAlign = TextAlign.Start
                    )

                    // ADD TO CART BUTTON
                    if(showAddButton) {
                        IconButton(
                            icon = Icons.Outlined.Add,
                            tint = Color.White,
                            modifier = Modifier
                                .clip(RoundedCornerShape(4.dp))
                                .background(MaterialTheme.colorScheme.primary),
                            size = 22.dp,
                            onClick = { addToCart() },
                        )
                    }
                }
            }
        }
    }
}