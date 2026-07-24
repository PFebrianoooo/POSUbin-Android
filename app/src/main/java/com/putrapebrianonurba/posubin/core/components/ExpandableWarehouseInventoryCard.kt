package com.putrapebrianonurba.posubin.core.components


import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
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
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Remove
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.putrapebrianonurba.posubin.domain.model.inventory.response.WarehouseInventory

@Composable
fun ExpandableWarehouseInventoryCard(
    index: Int,
    inventory: WarehouseInventory,
    isEdited: Boolean = false,
    skuQtyMap: Map<Int, String> = emptyMap(),
    onIncreaseQty: (skuId: Int) -> Unit = {},
    onDecreaseQty: (skuId: Int) -> Unit = {},
    onQtyValueChange: (skuId: Int, newValue: String) -> Unit = { _, _ -> },
    onKeyboardDone: (skuId: Int) -> Unit = {}
) {
    var expanded by remember { mutableStateOf(false) }

    val rotation by animateFloatAsState(
        targetValue = if (expanded) 90f else -90f,
        animationSpec = tween(
            durationMillis = 300,
            easing = FastOutSlowInEasing
        ),
        label = "arrow_rotation"
    )

    LaunchedEffect(isEdited) {
        if (isEdited) {
            expanded = true
        }
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() },
                onClick =  { expanded = !expanded }
            )
            .padding(horizontal = 14.dp),
        color = MaterialTheme.colorScheme.onBackground,
        shape = RoundedCornerShape(10.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // HEADER
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${index + 1}. ${inventory.name}",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.weight(1f)
                )

                Icon(
                    imageVector = Icons.Default.ArrowBackIosNew,
                    contentDescription = Icons.Default.ArrowBackIosNew.toString(),
                    modifier = Modifier
                        .size(13.dp)
                        .rotate(rotation),
                    tint = MaterialTheme.colorScheme.secondary
                )
            }

            // EXPANDED CONTENT
            AnimatedVisibility(
                visible = expanded,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.onBackground),
                    horizontalAlignment = Alignment.Start
                ) {
                    inventory.skus.forEachIndexed { index, sku ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(
                                    start = 24.dp, end = 14.dp,
                                    top = 8.dp, bottom = 8.dp
                                ),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // SKU NAME
                            Text(
                                text = "${index+1}. ${sku.skuCode}",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.weight(1f),
                                maxLines = 1
                            )

                            // SKU STOCK
                            when(isEdited) {
                                true -> {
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
                                        val textFieldValue = skuQtyMap[sku.skuId] ?: sku.warehouseStock.toString()

                                        BasicTextField(
                                            value = textFieldValue,
                                            placeholder = sku.warehouseStock.toString(),
                                            onValueChange = { onQtyValueChange(sku.skuId, it) },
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
                                false -> {
                                    Text(
                                        text = sku.warehouseStock.toString(),
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = MaterialTheme.colorScheme.secondary,
                                        maxLines = 1
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}