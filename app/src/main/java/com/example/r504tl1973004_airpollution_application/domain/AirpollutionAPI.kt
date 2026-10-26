package com.example.r504tl1973004_airpollution_application.domain

import retrofit2.http.GET
import retrofit2.http.Path


interface AirpollutionAPI {

    @GET("locations")
    suspend fun getLocations() : List<Location>

    @GET("sensors")
    suspend fun getSensors() : List<Sensor>

    // Step? Long?
    // api/readings/<date_day>/sensor/<sensors_id>/
    @GET("readings/{dt}/sensor/{sensorId}")
    suspend fun getMeasurements(
        @Path("sensorId") sensorId: Int,
        @Path("dt") dt: Long?
        //@Path("step") step: String
        ): List<MeasurementDataPoint>
}