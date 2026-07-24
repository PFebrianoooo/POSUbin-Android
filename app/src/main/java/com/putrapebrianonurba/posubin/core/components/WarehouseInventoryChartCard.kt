package com.putrapebrianonurba.posubin.core.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.putrapebrianonurba.posubin.domain.model.inventory.response.WarehouseInventory

@Composable
fun WarehouseInventoryChartCard(
    index: Int,
    inventory: WarehouseInventory
) {
    val maxValue = if (inventory.highestSkuStock > 0) inventory.highestSkuStock else 100

    var isAnimationPlayed by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { isAnimationPlayed = true }

    // GRID Y CONFIGURATION
    val yAxisSteps = 3
    val gapWidth = 10.dp

    // DIMENSIONS VERTICAL CALCULATION
    val totalChartHeight = 160.dp
    val rowLineHeight = 16.dp
    val effectiveChartHeight = totalChartHeight - rowLineHeight
    val gridTopOffset = rowLineHeight / 2

    // GRAPHIC PLOT MAIN AREA
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp),
        color = MaterialTheme.colorScheme.onBackground,
        shape = RoundedCornerShape(10.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            // PRODUCT NAME
            Text(
                text = "${index + 1}. ${inventory.name}",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary,
            )

            Spacer(modifier = Modifier.height(10.dp))

            // GRAPHIC CHART
            Box(
                modifier = Modifier.height(totalChartHeight)
            ) {
                // GRID LINE AND Y AXIS VALUE
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    for (i in yAxisSteps downTo 0) {
                        val stepValue = (maxValue * (i.toFloat() / yAxisSteps)).toInt()

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(rowLineHeight),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // NUMBER VALUE
                            Text(
                                text = stepValue.toString(),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.5f),
                                textAlign = TextAlign.End

                            )

                            Spacer(modifier = Modifier.width(gapWidth))

                            // GRID LINE
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(0.3.dp)
                                    .background(MaterialTheme.colorScheme.secondary.copy(alpha = 0.2f))
                            )
                        }
                    }
                }

                // GRAPHIC BAR LINE
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = gridTopOffset)
                        .height(effectiveChartHeight),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.Bottom
                ) {
                    inventory.skus.forEach { sku ->
                        val targetHeightRatio = if (maxValue > 0) sku.warehouseStock.toFloat() / maxValue.toFloat() else 0f

                        val animatedHeightRatio by animateFloatAsState(
                            targetValue = if (isAnimationPlayed) targetHeightRatio else 0f,
                            animationSpec = tween(durationMillis = 850, easing = FastOutSlowInEasing),
                            label = "pure_bar_animation"
                        )

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight(),
                            contentAlignment = Alignment.BottomCenter,
                        ) {
                            Box(
                                modifier = Modifier
                                    .width(26.dp)
                                    .fillMaxHeight(animatedHeightRatio)
                                    .clip(RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))
                                    .background(MaterialTheme.colorScheme.primary)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // LABEL NAME SKU
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                inventory.skus.forEach { sku ->
                    Text(
                        text = sku.skuCode,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.5f),
                        modifier = Modifier.weight(1f),
                        textAlign = TextAlign.Center,
                        maxLines = 1

                    )
                }
            }
        }
    }
}