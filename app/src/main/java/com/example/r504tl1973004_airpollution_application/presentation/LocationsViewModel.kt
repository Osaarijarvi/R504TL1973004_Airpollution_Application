package com.example.r504tl1973004_airpollution_application.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.r504tl1973004_airpollution_application.AirpollutionApp
import com.example.r504tl1973004_airpollution_application.domain.AirpollutionAPI
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LocationsViewModel(private val api: AirpollutionAPI) : ViewModel() {

    companion object {

        fun createFactory(): ViewModelProvider.Factory = viewModelFactory {

            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AirpollutionApp

                val api = app.api

                LocationsViewModel(api)
            }
        }
    }

    private val _locationsState = MutableStateFlow(LocationsState())
    val locationsState = _locationsState.asStateFlow()

    init {
        getLocations()
    }

    private fun getLocations() {
        viewModelScope.launch {
            try {
                _locationsState.update { currentState ->
                    currentState.copy(loading = true, err = null)
                }
                val accounts = api.getLocations()
                _locationsState.update { currentState -> currentState.copy(items = accounts) }
            } catch (e: Exception) {
                _locationsState.update { currentState -> currentState.copy(err = e.message) }
            } finally {
                _locationsState.update { currentState -> currentState.copy(loading = false) }
            }
        }
    }
}