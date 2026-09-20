package com.example.r504tl1973004_airpollution_application.domain


interface AirpollutionAPI {
    suspend fun getLocations() : List<Location>

    suspend fun getMeasurements(locationId: Int) : List<MeasurementDataPoint>
}