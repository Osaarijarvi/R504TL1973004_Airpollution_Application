package com.example.r504tl1973004_airpollution_application.presentation

import com.example.r504tl1973004_airpollution_application.domain.MeasurementDataPoint

data class MeasurementsState(
    val loading: Boolean = false,
    val err: String? = null,
    val dataPoints: List<MeasurementDataPoint> = emptyList(),
    val datePickerDate: Long? = System.currentTimeMillis(),
    val showDatePicker: Boolean = false
)
