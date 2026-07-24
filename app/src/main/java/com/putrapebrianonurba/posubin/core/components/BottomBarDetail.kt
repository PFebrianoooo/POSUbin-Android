package com.putrapebrianonurba.posubin.core.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.unit.dp

@Composable
fun BottomBarDetail(
    modifier: Modifier = Modifier,
    onHandleClick: () -> Unit
) {
    val lineColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f)

    Surface(
        modifier = modifier
            .height(WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding() + 50.dp)
            .drawBehind {
                drawLine(
                    color = lineColor,
                    start = Offset(0f, 0f),
                    end = Offset(size.width, 0f),
                    strokeWidth = 0.5.dp.toPx()
                )
            }
            .navigationBarsPadding(),
        color = MaterialTheme.colorScheme.background,
        tonalElevation = 1.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 14.dp, vertical = 7.dp)
        ) {
            TextButton(
                label = "Tambah ke Keranjang",
                handleClick = { onHandleClick() }
            )
        }
    }
}