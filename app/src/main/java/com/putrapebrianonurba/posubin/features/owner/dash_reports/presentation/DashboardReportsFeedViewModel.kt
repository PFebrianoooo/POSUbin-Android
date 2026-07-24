package com.putrapebrianonurba.posubin.features.owner.dash_reports.presentation

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.putrapebrianonurba.posubin.core.constants.CommonError
import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.core.utils.common.openPdfFile
import com.putrapebrianonurba.posubin.core.utils.common.toDateDisplay
import com.putrapebrianonurba.posubin.domain.repository.AnalyticsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class DashboardReportsFeedViewModel @Inject constructor(
    private val analyticsRepository: AnalyticsRepository
): ViewModel() {
    // UI STATE
    private val _uiState = MutableStateFlow(DashboardReportsFeedUiState())
    val uiState = _uiState.asStateFlow()

    // MAIN FUNCTIONALITY
    fun downloadSalesReport(context: Context, onDownloadSuccess: () -> Unit) {
        val state = _uiState.value
        if (state.startDate == null || state.endDate == null) {
            _uiState.update { it.copy(errorMessage = CommonError.CHOOSE_STARTDATE_ENDDATE.message) }
            return
        }

        val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val formattedStart = formatter.format(Date(state.startDate))
        val formattedEnd = formatter.format(Date(state.endDate))

        viewModelScope.launch {
            analyticsRepository.downloadSalesReport(formattedStart, formattedEnd, context).collect { result ->
                _uiState.update { current ->
                    when(result) {
                        is Resource.NoInternet -> {
                            current.copy(isNoInternet = result.noInternet)
                        }
                        is Resource.Error -> {
                            current.copy(errorMessage = result.message)
                        }
                        is Resource.Loading -> {
                            current.copy(isLoading = result.isLoading)
                        }
                        is Resource.Success -> {
                            result.data?.let { file ->
                                context.openPdfFile(
                                    file = file,
                                    exceptionFallback = { onDownloadSuccess() }
                                )
                            }
                            current.copy(
                                isLoading = false,
                                errorMessage = CommonError.SUCCESS_DOWNLOAD_DOCUMENT.message
                            )
                        }
                    }
                }
            }
        }
    }

    // OTHER FUNCTIONALITY
    fun resetErrorMessage() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    fun toggleDatePicker() {
        _uiState.update { it.copy(showDatePicker = !it.showDatePicker) }
    }

    fun onDateRangeSelected(start: Long?, end: Long?) {
        if (start == null || end == null) {
            _uiState.update { it.copy(errorMessage = CommonError.CHOOSE_STARTDATE_ENDDATE.message) }
        } else {
            _uiState.update { it.copy(startDate = start, endDate = end) }
            toggleDatePicker()
        }
    }

    fun showToast() {
        _uiState.update { it.copy(errorMessage = CommonError.OPENING_RECEIPT.message) }
    }

    fun narrationText(startDate: Long?, endDate: Long?): String {
        val value = _uiState.value
        if (value.startDate != null && value.endDate != null) {
            return "Unduh berkas laporan untuk periode tanggal ${startDate.toDateDisplay()} sampai ${endDate.toDateDisplay()}."
        } else {
            return "Pilih periode tanggal terlebih dahulu untuk mengunduh laporan penjualan toko Anda."
        }
    }
}