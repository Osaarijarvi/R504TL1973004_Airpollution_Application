package com.example.r504tl1973004_airpollution_application.domain

import retrofit2.http.GET
import retrofit2.http.Path


interface AirpollutionAPI {

    @GET("locations")
    suspend fun getLocations() : List<Location>

    @GET("sensors")
    suspend fun getSensors() : List<Sensor>

    @GET("readings/{date}/sensor/{sensorId}")
    suspend fun getMeasurements(
        @Path("sensorId") sensorId: Int,
        @Path("date") date: String
        ): List<MeasurementDataPoint>
}