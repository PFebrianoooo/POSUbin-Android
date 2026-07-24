package com.putrapebrianonurba.posubin.core.components.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.putrapebrianonurba.posubin.core.components.IconButton
import com.putrapebrianonurba.posubin.core.components.OutlinedTextFieldIcon

@Composable
fun SearchTopNavigationBar(
    isScrolled: Boolean = true,
    modifier: Modifier = Modifier,
    searchTerm: String = "Cari model keramik",
    onSearchClick: () -> Unit,
    onNavigateCart: () -> Unit,
) {
    val outline = MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f)

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .drawBehind {
                drawLine(
                    color = if (isScrolled) outline else Color.Transparent,
                    start = Offset(0f, size.height),
                    end = Offset(size.width, size.height),
                    strokeWidth = 0.5.dp.toPx()
                )
            },
        color = if (isScrolled) MaterialTheme.colorScheme.background else Color.Transparent,
        shadowElevation = if (isScrolled) 1.dp else 0.dp
    ) {
        Column(
            modifier = Modifier
                .statusBarsPadding()
                .padding(horizontal = 14.dp, vertical = 10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // SEARCH FIELD
                Box(modifier = Modifier.weight(1f)) {
                    OutlinedTextFieldIcon(
                        placeholder = searchTerm,
                        onSearchClick = onSearchClick
                    )
                }

                // CART
                IconButton(
                    icon = Icons.Default.ShoppingCart,
                    size = 22.dp,
                    onClick = onNavigateCart
                )
            }
        }
    }
}