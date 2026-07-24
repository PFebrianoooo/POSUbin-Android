package com.putrapebrianonurba.posubin.core.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.putrapebrianonurba.posubin.core.utils.common.dateFormatter
import com.putrapebrianonurba.posubin.core.utils.common.orEmpty
import com.putrapebrianonurba.posubin.core.utils.common.statusFormatter
import com.putrapebrianonurba.posubin.core.utils.common.toRupiahFormat
import com.putrapebrianonurba.posubin.domain.model.order.response.OrderDetail

@Composable
fun OrderHistoryDetailItemCard(
    historyDetail: OrderDetail?,
    handleNewPayment:() -> Unit,
    isVisible: Boolean = false
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // HEADER
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp),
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
                    text = dateFormatter(historyDetail?.createdAt.orEmpty()),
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

                    InfoLabel("Nama Pelanggan", historyDetail?.customerName.orEmpty())
                    InfoLabel("No Telp", historyDetail?.customerPhone.orEmpty())
                    InfoLabel("Alamat", historyDetail?.customerAddress.orEmpty())
                    InfoLabel("Metode Pembayaran", statusFormatter(historyDetail?.paymentMethod.orEmpty()))
                    InfoLabel("Total", "Rp.${historyDetail?.total.toRupiahFormat()}")
                }

                HorizontalDivider(
                    color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f),
                    thickness = 0.5.dp
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "No",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.weight(0.1f)
                    )
                    Text(
                        text = "Nama Produk & Ukuran",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.weight(0.40f)
                    )
                    Text(
                        text = "Harga",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.weight(0.15f),
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "Qty (Pcs)",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.weight(0.15f),
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "Total",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.weight(0.20f),
                        textAlign = TextAlign.End
                    )
                }


                historyDetail?.items?.forEachIndexed { index, sku ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        // NUMBER
                        Text(
                            text = "${index + 1}",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.weight(0.1f)
                        )

                        // PRODUCT NAME & SKU CODE
                        Column(modifier = Modifier.weight(0.40f)) {
                            Text(
                                text = sku.productName,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.secondary,
                            )
                            Text(
                                text = "Ukuran: ${sku.skuCode}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.secondary,
                            )
                        }

                        Text(
                            text = sku.price.toRupiahFormat(),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.weight(0.15f),
                            textAlign = TextAlign.Center
                        )

                        Text(
                            text = sku.qty.toString(),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.weight(0.15f),
                            textAlign = TextAlign.Center
                        )

                        Text(
                            text = sku.totalPrice.toRupiahFormat(),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.weight(0.20f),
                            textAlign = TextAlign.End
                        )
                    }
                }

                HorizontalDivider(
                    color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f),
                    thickness = 0.5.dp
                )

                Text(
                    text = "Total Pembayaran: Rp.${historyDetail?.total.toRupiahFormat()}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.End
                )
            }
        }

        // PROGRESS HISTORIES
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp),
            color = MaterialTheme.colorScheme.onBackground,
            shape = RoundedCornerShape(10.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(7.dp)
            ) {
                // TITLE
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Progress Pembayaran",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.secondary,
                        lineHeight = 18.sp
                    )

                    if (isVisible) {
                        IconButton(
                            icon = Icons.Outlined.Add,
                            tint = Color.White,
                            modifier = Modifier
                                .clip(RoundedCornerShape(4.dp))
                                .background(MaterialTheme.colorScheme.primary),
                            size = 22.dp,
                            onClick = { handleNewPayment() },
                        )
                    }
                }

                HorizontalDivider(
                    color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f),
                    thickness = 0.5.dp
                )

                historyDetail?.history?.forEachIndexed { index, history ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "${index + 1}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.secondary,
                        )

                        Column(modifier = Modifier.fillMaxWidth()) {
                            Text(
                                text = statusFormatter(history.status),
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.secondary,
                            )

                            // NOTE
                            Text(
                                text = history.note,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.secondary,
                            )
                        }
                    }
                }
            }
        }
    }
}