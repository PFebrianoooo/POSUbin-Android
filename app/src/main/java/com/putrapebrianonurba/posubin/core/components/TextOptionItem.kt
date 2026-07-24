package com.putrapebrianonurba.posubin.core.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.unit.dp
import com.putrapebrianonurba.posubin.core.utils.common.orEmpty

@Composable
fun TextOptionItem(
    label: String,
    modifier: Modifier = Modifier,
    selected: Boolean,
    value: String,
    onSelected: () -> Unit,
    onValueChange: (String) -> Unit,
    isVisible: Boolean = false,
    stock: Int? = null,
    stockLabel: String = "Stok: "
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp)
            .height(40.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(30.dp)
    ) {
        Row(
            modifier = Modifier
                .weight(1f)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = { onSelected() }
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // RADIO
            RadioButton(
                selected = selected,
                onClick = null,
                modifier = Modifier.scale(0.75f)
            )

            Column(horizontalAlignment = Alignment.Start) {
                // TEXT
                Text(
                    text = label,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.secondary,
                )

                if (isVisible) {
                    Text(
                        text = stockLabel + stock.toString().orEmpty() + " pcs",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.secondary,
                    )
                }
            }
        }

        // Text Field
        if (selected) {
            BasicTextField(
                value = value,
                onValueChange = { onValueChange(it) },
                placeholder = "",
                modifier = modifier.width(70.dp),
                onKeyboardDone = { }
            )
        }

    }
}