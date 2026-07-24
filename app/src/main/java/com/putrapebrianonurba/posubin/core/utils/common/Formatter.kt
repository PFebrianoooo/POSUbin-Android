package com.putrapebrianonurba.posubin.core.utils.common

import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.text.SimpleDateFormat
import java.time.OffsetDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Date
import java.util.Locale

fun statusFormatter(status: String): String {
    val cleanStatus = status.replace("_", " ").lowercase()

    return cleanStatus.replaceFirstChar {
        if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString()
    }
}

fun dateFormatter(isoString: String): String {
    val locale = Locale.forLanguageTag("id-ID")

    return OffsetDateTime.parse(isoString)
        .atZoneSameInstant(ZoneId.of("Asia/Jakarta"))
        .format(
            DateTimeFormatter.ofPattern(
                "dd MMM yyyy",
                locale
            )
        )
}

fun Double?.toRupiahFormat(): String {
    val value = this ?: return "0"
    val localeID = Locale.forLanguageTag("id-ID")
    val symbols = DecimalFormatSymbols(localeID).apply {
        groupingSeparator = '.'
    }

    return DecimalFormat("#,###", symbols).format(value)
}

fun Int?.toRupiahFormat(): String {
    val value = this ?: return "0"
    val localeID = Locale.forLanguageTag("id-ID")
    val symbols = DecimalFormatSymbols(localeID).apply {
        groupingSeparator = '.'
    }

    return DecimalFormat("#,###", symbols).format(value)
}

fun Int?.toSoldFormat(): String {
    val count = this ?: return "0 Terjual"
    return when {
        count >= 1_000_000 -> {
            val formatted = String.format(Locale.US, "%.1f", count / 1_000_000.0).replace(".0", "")
            "${formatted}Jt Terjual"
        }
        count >= 1_000 -> {
            val formatted = String.format(Locale.US, "%.1f", count / 1_000.0).replace(".0", "")
            "${formatted}rb Terjual"
        }
        count == 0 -> {
            ""
        }
        else -> "$count Terjual"
    }
}

fun Int?.toShortFormat(): String {
    val count = this ?: return "0"
    return when {
        count >= 1_000_000_000 -> {
            val formatted = String.format(Locale.US, "%.1f", count / 1_000_000_000.0).replace(".0", "")
            "${formatted}M"
        }
        count >= 1_000_000 -> {
            val formatted = String.format(Locale.US, "%.1f", count / 1_000_000.0).replace(".0", "")
            "${formatted}Jt"
        }
        count >= 1_000 -> {
            val formatted = String.format(Locale.US, "%.1f", count / 1_000.0).replace(".0", "")
            "${formatted}rb"
        }
        else -> count.toString()
    }
}

fun Long?.toDateDisplay(): String {
    val timestamp = this ?: return ""
    val formatter = SimpleDateFormat("dd MMM yyyy", Locale.forLanguageTag("id-ID"))
    return formatter.format(Date(timestamp))
}