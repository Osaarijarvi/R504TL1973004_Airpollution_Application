package com.example.r504tl1973004_airpollution_application.data

import com.example.r504tl1973004_airpollution_application.domain.AirpollutionAPI
import com.example.r504tl1973004_airpollution_application.domain.Location



class AirpollutionAPIImpl : AirpollutionAPI {
    override suspend fun getLocations(): List<Location> {
        return listOf(Location(4593, "Kallio 2-4593", "Sijainti"))
    }
}