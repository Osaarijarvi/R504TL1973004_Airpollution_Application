package com.example.r504tl1973004_airpollution_application.presentation

import com.example.r504tl1973004_airpollution_application.domain.Location

data class LocationsState(
    val loading: Boolean = false,
    val err: String? = null,
    val items: List<Location> = emptyList()
)
