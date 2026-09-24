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

    val locationId = savedStateHandle.getStateFlow("locationId", "")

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
        toggleDatePicker()

    }

    fun updateChart(dataPoints: List<MeasurementDataPoint>) {
        viewModelScope.launch {
            modelProducer.runTransaction {
                columnSeries {
                    val months = FloatArray(12)
                    dataPoints.forEachIndexed { index, dp ->
                        months[index] = dp.value
                    }

                    series(months.toList())
                }
            }
        }
    }


    fun getPollutionMeasurements() {
        viewModelScope.launch {
            try {
                _state.update { currentState -> currentState.copy(loading = true, err = null) }
                delay(1500)

                val dataPoints = api.getMeasurements(locationId.value.toInt())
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