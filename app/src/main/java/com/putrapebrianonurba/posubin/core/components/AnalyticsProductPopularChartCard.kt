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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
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
import com.putrapebrianonurba.posubin.domain.model.analytics.ProductPopularAnalytic

@Composable
fun AnalyticsProductPopularChartCard(
    popularItems: List<ProductPopularAnalytic>
) {
    val maxItemsSold = popularItems.maxOfOrNull { dateGroup ->
        dateGroup.products.maxOfOrNull { productGroup ->
            productGroup.items.maxOfOrNull { it.itemsSold } ?: 0
        } ?: 0
    } ?: 0
    val maxValue = if (maxItemsSold > 0L) maxItemsSold.toLong() else 100L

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
            // GRAPH NAME
            Text(
                text = "Keramik Terlaris",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary,
            )

            Spacer(modifier = Modifier.height(10.dp))

            // GRAPHIC CHART
            Box(
                modifier = Modifier.height(totalChartHeight + 46.dp)
            ) {
                // GRID LINE AND Y AXIS VALUE
                Column(
                    modifier = Modifier.fillMaxSize().padding(bottom = 46.dp),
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
                                textAlign = TextAlign.End,
                                maxLines = 1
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
                LazyRow(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = 20.dp, top = gridTopOffset, end = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.Bottom
                ) {
                    items(popularItems) { dateGroup ->
                        dateGroup.products.forEach { productGroup ->
                            productGroup.items.forEach { skuItem ->

                                val targetHeightRatio = if (maxValue > 0) skuItem.itemsSold.toFloat() / maxValue.toFloat() else 0f

                                val animatedHeightRatio by animateFloatAsState(
                                    targetValue = if (isAnimationPlayed) targetHeightRatio else 0f,
                                    animationSpec = tween(durationMillis = 850, easing = FastOutSlowInEasing),
                                    label = "pure_bar_animation"
                                )

                                Column(
                                    modifier = Modifier.width(55.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Top
                                ) {
                                    // GRAPH BAR
                                    Box(
                                        modifier = Modifier
                                            .height(effectiveChartHeight)
                                            .fillMaxWidth(),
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

                                    Spacer(modifier = Modifier.height(8.dp))

                                    // SKU
                                    Text(
                                        text = skuItem.skuCode,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.8f),
                                        maxLines = 1,
                                        textAlign = TextAlign.Center
                                    )

                                    Spacer(modifier = Modifier.height(2.dp))

                                    // PRODUCT NAME
                                    Text(
                                        text = productGroup.productName,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.secondary,
                                        maxLines = 1,
                                        textAlign = TextAlign.Center
                                    )

                                    Spacer(modifier = Modifier.height(2.dp))

                                    // DATE
                                    Text(
                                        text = dateGroup.date,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.5f),
                                        maxLines = 1,
                                        textAlign = TextAlign.Center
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