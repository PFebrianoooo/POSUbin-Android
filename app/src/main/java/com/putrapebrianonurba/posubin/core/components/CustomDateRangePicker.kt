package com.putrapebrianonurba.posubin.core.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.DatePickerColors
import androidx.compose.material3.DateRangePicker
import androidx.compose.material3.DateRangePickerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.putrapebrianonurba.posubin.core.theme.Background
import com.putrapebrianonurba.posubin.core.theme.OnBackground
import com.putrapebrianonurba.posubin.core.theme.Primary
import com.putrapebrianonurba.posubin.core.theme.Secondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomDateRangePicker(
    state: DateRangePickerState,
    modifier: Modifier = Modifier
) {
    val customTextFieldColors = TextFieldColors(
        focusedTextColor = Secondary,
        unfocusedTextColor = Secondary,
        disabledTextColor = Secondary.copy(alpha = 0.3f),
        errorTextColor = Primary,
        focusedContainerColor = Background,
        unfocusedContainerColor = Background,
        disabledContainerColor = Background,
        errorContainerColor = Background,
        cursorColor = Primary,
        errorCursorColor = Primary,
        textSelectionColors = TextSelectionColors(
            handleColor = Primary,
            backgroundColor = Primary.copy(alpha = 0.2f)
        ),
        focusedIndicatorColor = Primary,
        unfocusedIndicatorColor = Secondary.copy(alpha = 0.5f),
        disabledIndicatorColor = Secondary.copy(alpha = 0.1f),
        errorIndicatorColor = Primary,
        focusedLeadingIconColor = Secondary,
        unfocusedLeadingIconColor = Secondary,
        disabledLeadingIconColor = Secondary.copy(alpha = 0.3f),
        errorLeadingIconColor = Primary,
        focusedTrailingIconColor = Secondary,
        unfocusedTrailingIconColor = Secondary,
        disabledTrailingIconColor = Secondary.copy(alpha = 0.3f),
        errorTrailingIconColor = Primary,
        focusedLabelColor = Primary,
        unfocusedLabelColor = Secondary,
        disabledLabelColor = Secondary.copy(alpha = 0.3f),
        errorLabelColor = Primary,
        focusedPlaceholderColor = Secondary.copy(alpha = 0.5f),
        unfocusedPlaceholderColor = Secondary.copy(alpha = 0.5f),
        disabledPlaceholderColor = Secondary.copy(alpha = 0.3f),
        errorPlaceholderColor = Secondary.copy(alpha = 0.5f),
        focusedSupportingTextColor = Secondary.copy(alpha = 0.7f),
        unfocusedSupportingTextColor = Secondary.copy(alpha = 0.7f),
        disabledSupportingTextColor = Secondary.copy(alpha = 0.3f),
        errorSupportingTextColor = Primary,
        focusedPrefixColor = Secondary,
        unfocusedPrefixColor = Secondary,
        disabledPrefixColor = Secondary.copy(alpha = 0.3f),
        errorPrefixColor = Secondary,
        focusedSuffixColor = Secondary,
        unfocusedSuffixColor = Secondary,
        disabledSuffixColor = Secondary.copy(alpha = 0.3f),
        errorSuffixColor = Secondary
    )

    val customDatePickerColors = DatePickerColors(
        containerColor = Background,
        titleContentColor = Secondary,
        headlineContentColor = Secondary,
        weekdayContentColor = Secondary.copy(alpha = 0.6f),
        subheadContentColor = Secondary.copy(alpha = 0.6f),
        navigationContentColor = Secondary,
        yearContentColor = Secondary,
        disabledYearContentColor = Secondary.copy(alpha = 0.3f),
        currentYearContentColor = Primary,
        selectedYearContentColor = Background,
        disabledSelectedYearContentColor = Secondary.copy(alpha = 0.3f),
        selectedYearContainerColor = Primary,
        disabledSelectedYearContainerColor = Primary.copy(alpha = 0.3f),
        dayContentColor = Secondary,
        disabledDayContentColor = Secondary.copy(alpha = 0.3f),
        selectedDayContentColor = Background,
        disabledSelectedDayContentColor = Secondary.copy(alpha = 0.3f),
        selectedDayContainerColor = Primary,
        disabledSelectedDayContainerColor = Primary.copy(alpha = 0.3f),
        todayContentColor = Primary,
        todayDateBorderColor = Primary,
        dayInSelectionRangeContainerColor = OnBackground,
        dayInSelectionRangeContentColor = Secondary,
        dividerColor = Secondary.copy(alpha = 0.1f),
        dateTextFieldColors = customTextFieldColors
    )

    DateRangePicker(
        state = state,
        modifier = modifier
            .fillMaxWidth()
            .height(300.dp),
        title = null,
        headline = {
            Text(
                text = "Pilih rentang waktu",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.padding(bottom = 10.dp)
            )
        },
        colors = customDatePickerColors,
        showModeToggle = false,
    )
}