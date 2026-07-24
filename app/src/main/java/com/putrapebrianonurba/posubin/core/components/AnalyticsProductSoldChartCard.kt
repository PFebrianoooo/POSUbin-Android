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
import com.putrapebrianonurba.posubin.core.utils.common.toRupiahFormat
import com.putrapebrianonurba.posubin.domain.model.analytics.ProductSoldAnalytic

@Composable
fun AnalyticsProductSoldChartCard(
    productSold: List<ProductSoldAnalytic>
) {
    val maxSold = productSold.maxOfOrNull { it.itemsSold.toString().toLongOrNull() ?: 0L } ?: 0L
    val maxValue = if (maxSold > 0L) maxSold else 100L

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
                text = "Keramik Terjual",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary,
            )

            Spacer(modifier = Modifier.height(10.dp))

            // GRAPHIC CHART
            Box(
                modifier = Modifier.height(totalChartHeight + 14.dp)
            ) {
                // GRID LINE AND Y AXIS VALUE
                Column(
                    modifier = Modifier.fillMaxSize().padding(bottom = 14.dp),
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
                                text = stepValue.toDouble().toRupiahFormat(),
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
                LazyRow(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = 20.dp, top = gridTopOffset, end = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.Bottom
                ) {
                    items(productSold) { sold ->
                        val targetHeightRatio = if (maxValue > 0) sold.itemsSold.toFloat() / maxValue.toFloat() else 0f

                        val animatedHeightRatio by animateFloatAsState(
                            targetValue = if (isAnimationPlayed) targetHeightRatio else 0f,
                            animationSpec = tween(durationMillis = 850, easing = FastOutSlowInEasing),
                            label = "pure_bar_animation"
                        )

                        Column(
                            modifier = Modifier.width(45.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Top
                        ) {
                            // BATANG GRAFIK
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

                            Text(
                                text = sold.date,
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