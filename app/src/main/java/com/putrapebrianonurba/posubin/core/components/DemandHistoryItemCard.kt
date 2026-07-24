package com.putrapebrianonurba.posubin.core.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.putrapebrianonurba.posubin.core.utils.common.dateFormatter
import com.putrapebrianonurba.posubin.core.utils.common.statusFormatter
import com.putrapebrianonurba.posubin.domain.model.purchase_order.response.PurchaseOrder

@Composable
fun DemandHistoryItemCard(
    type: String = "Permintaan",
    history: PurchaseOrder,
    onClick: (Int) -> Unit,
    onDownloadClick: (Int) -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp)
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() },
                onClick = { onClick(history.id) }
            ),
        color = MaterialTheme.colorScheme.onBackground,
        shape = RoundedCornerShape(10.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(7.dp)
        ){
            // DATE CREATED
            Text(
                text = dateFormatter(history.createdAt),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.End
            )

            // DIVIDER
            HorizontalDivider(
                color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f),
                thickness = 0.5.dp
            )

            // TITLE
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "${type} Restock Keramik",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.secondary,
                    textAlign = TextAlign.Start
                )

                Text(
                    text = "Dibuat oleh : Manajer Administrasi",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.secondary,
                    textAlign = TextAlign.Start
                )

                // DOWNLOAD E-RECEIPT
                TextButton(
                    label = "Unduh Surat ${type}",
                    handleClick = { onDownloadClick(history.id) }
                )
            }

            // DIVIDER
            HorizontalDivider(
                color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f),
                thickness = 0.5.dp
            )

            // LATEST PROGRESS
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = statusFormatter(history.status),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.secondary,
                )

                Text(
                    text = history.latestNote,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.secondary,
                    textAlign = TextAlign.Start
                )
            }
        }
    }
}