package com.putrapebrianonurba.posubin.core.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AddTileItemCard(
    index: Int,
    isEnabled: Boolean = true,
    onCardClicked: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isLeft = index % 2 == 0

    Surface(
        modifier = Modifier
            .padding(
                start = if (isLeft) 14.dp else 0.dp,
                end = if (isLeft) 0.dp else 14.dp
            )
            .height(220.dp)
            .clickable(
                enabled = isEnabled,
                indication = null,
                interactionSource = interactionSource,
                onClick = { onCardClicked() }
            ),
        shape = RoundedCornerShape(10.dp),
        color = MaterialTheme.colorScheme.onBackground,
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Tambah Keramik Baru",
                tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.6f),
                modifier = Modifier.run { size(30.dp) }
            )
        }
    }
}