package com.example.r504tl1973004_airpollution_application.domain


interface AirpollutionAPI {

    //@GET("locations")
    suspend fun getLocations() : List<Location>

    /*
    @GET("/locations/{locationId}/events/{dt}/{step}")
    suspend fun getMeasurements(
        @Path("locationId") locationId: Int,
        @Path("dt") dt: Long,
        @Path("step") step : String
        ) : List<MeasurementDataPoint>
     */

    suspend fun getSensors(locationId: Int) : List<Sensor>

    suspend fun getMeasurements(sensorId: Int) : List<MeasurementDataPoint>
}