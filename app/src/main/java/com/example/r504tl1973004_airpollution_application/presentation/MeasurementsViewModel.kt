package com.example.r504tl1973004_airpollution_application.presentation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.r504tl1973004_airpollution_application.AirpollutionApp
import com.example.r504tl1973004_airpollution_application.domain.AirpollutionAPI
import com.example.r504tl1973004_airpollution_application.domain.MeasurementDataPoint
import com.patrykandpatrick.vico.compose.cartesian.data.CartesianChartModelProducer
import com.patrykandpatrick.vico.compose.cartesian.data.columnSeries
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.ZoneOffset

class MeasurementsViewModel(
    private val api: AirpollutionAPI,
    savedStateHandle: SavedStateHandle) : ViewModel() {

    companion object {
        fun createFactory() : ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AirpollutionApp
                val savedStateHandle = createSavedStateHandle()
                MeasurementsViewModel(app.api, savedStateHandle)
            }
        }
    }

    val sensorId = savedStateHandle.getStateFlow("sensorId", "")

    private val _state = MutableStateFlow(MeasurementsState())
    val state = _state.asStateFlow()

    val modelProducer = CartesianChartModelProducer()

    init {
        getPollutionMeasurements()
    }

    fun toggleDatePicker() {
        val newValue = !state.value.showDatePicker
        _state.update { currentState -> currentState.copy(showDatePicker = newValue) }
    }

    fun setDatePickerDate(newDate: Long?) {
        _state.update { currentState -> currentState.copy(datePickerDate = newDate) }
        //toggleDatePicker()
        getPollutionMeasurements()

    }

    fun updateChart(dataPoints: List<MeasurementDataPoint>) {
        viewModelScope.launch {
            modelProducer.runTransaction {
                columnSeries {
                    val hours = FloatArray(24)
                    dataPoints.forEachIndexed { index, dp ->
                        hours[index] = dp.value
                    }

                    series(hours.toList())
                }
            }
        }
    }


    fun getPollutionMeasurements() {
        viewModelScope.launch {
            try {
                _state.update { currentState -> currentState.copy(loading = true, err = null) }
                delay(1500)

                val selectedDate =
                    Instant.ofEpochMilli(state.value.datePickerDate!!)
                        .atZone(ZoneOffset.UTC)
                        .toLocalDate()

                val dateString = selectedDate.toString()

                val dataPoints = api.getMeasurements(
                    sensorId = sensorId.value.toInt(),
                    date = dateString
                )
                _state.update { currentState -> currentState.copy(dataPoints = dataPoints) }

                updateChart(dataPoints)
                _state.update { currentState ->
                    currentState.copy(dataPoints = dataPoints) }


            } catch(e: Exception) {
                _state.update { currentState -> currentState.copy(err = e.message) }

            } finally {
                _state.update { currentState -> currentState.copy(loading = false) }
            }
        }
    }

}