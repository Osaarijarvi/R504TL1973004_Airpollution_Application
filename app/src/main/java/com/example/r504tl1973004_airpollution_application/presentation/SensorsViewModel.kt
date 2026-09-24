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
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SensorsViewModel(private val api: AirpollutionAPI,
                       savedStateHandle: SavedStateHandle) : ViewModel() {

    companion object {
        fun createFactory() : ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AirpollutionApp

                val savedStateHandle = createSavedStateHandle()

                SensorsViewModel(app.api, savedStateHandle)
            }
        }
    }

    val locationId = savedStateHandle.getStateFlow("locationId", "")

    private val _sensorsState = MutableStateFlow(SensorsState())
    val sensorsState = _sensorsState.asStateFlow()

    init {
        getSensors()
    }

    private fun getSensors() {
        viewModelScope.launch {
            try {
                _sensorsState.update { currentState ->
                    currentState.copy(loading = true, err = null)
                }
                val sensors = api.getSensors(locationId.value.toInt())
                _sensorsState.update { currentState -> currentState.copy(items = sensors) }
            } catch (e: Exception) {
                _sensorsState.update { currentState -> currentState.copy(err = e.message) }
            } finally {
                _sensorsState.update { currentState -> currentState.copy(loading = false) }
            }
        }
    }
}