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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.putrapebrianonurba.posubin.core.utils.common.dateFormatter
import com.putrapebrianonurba.posubin.core.utils.common.statusFormatter
import com.putrapebrianonurba.posubin.core.utils.common.toRupiahFormat
import com.putrapebrianonurba.posubin.domain.model.order.response.Order

@Composable
fun OrderHistoryItemCard(
    order: Order,
    onClick: (Int) -> Unit,
    onPaymentProofClicked: (String?) -> Unit,
    isVisible: Boolean = false,
    onDownloadReceipt: (Int) -> Unit = { }
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp)
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() },
                onClick = { onClick(order.id) }
            ),
        color = MaterialTheme.colorScheme.onBackground,
        shape = RoundedCornerShape(10.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(7.dp)
        ) {
            // DATE CREATED
            Text(
                text = dateFormatter(order.createdAt),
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

            // MAIN CONTENT
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(4.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = "Penjualan Keramik",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.secondary,
                )

                InfoLabel("Nama Pelanggan", order.customerName)

                InfoLabel("Metode Pembayaran", statusFormatter(order.paymentMethod))

                InfoLabel("Total", "Rp." + order.total.toRupiahFormat())

                // SEE PAYMENT PROOF
                TextButton(
                    label = "Lihat Bukti Pembayaran",
                    handleClick = { onPaymentProofClicked(order.paymentProofUrl) }
                )

                if (isVisible) {
                    TextButton(
                        label = "Unduh Nota",
                        handleClick = { onDownloadReceipt(order.id) }
                    )
                }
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
                    text = statusFormatter(order.status),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.secondary,
                )

                Text(
                    text = order.latestNote,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.secondary,
                    textAlign = TextAlign.Start
                )
            }
        }
    }
}