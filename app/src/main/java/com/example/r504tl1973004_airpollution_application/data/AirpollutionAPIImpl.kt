package com.example.r504tl1973004_airpollution_application.data

import com.example.r504tl1973004_airpollution_application.domain.AirpollutionAPI
import com.example.r504tl1973004_airpollution_application.domain.Location
import com.example.r504tl1973004_airpollution_application.domain.MeasurementDataPoint
import com.example.r504tl1973004_airpollution_application.domain.Sensor


class AirpollutionAPIImpl : AirpollutionAPI {
    override suspend fun getLocations(): List<Location> {
        return listOf(
            Location(4593, "Kallio 2-4593"))
    }

    override suspend fun getSensors(): List<Sensor> {
        return listOf(
            Sensor(26979, "o3"))
    }

    override suspend fun getMeasurements(
        sensorId: Int,
        dt: Long?
        //step: String
    ): List<MeasurementDataPoint> {
        TODO("Not yet implemented")
    }

    suspend fun getMeasurements(sensorId: Int): List<MeasurementDataPoint> {
        return listOf(
            MeasurementDataPoint(
                dt = "2026-01-01",
                value = 1f
        ), MeasurementDataPoint(
                dt = "2026-01-02",
                value = 2f
        ), MeasurementDataPoint(
                dt = "2026-01-03",
                value = 3f
        ), MeasurementDataPoint(
                dt = "2026-01-04",
                value = 4f
        ),MeasurementDataPoint(
                dt = "2026-01-05",
                value = 5f
        ), MeasurementDataPoint(
                dt = "2026-01-06",
                value = 6f
        ), MeasurementDataPoint(
                dt = "2026-01-07",
                value = 7f
        ), MeasurementDataPoint(
                dt = "2026-01-08",
                value = 8f
        ), MeasurementDataPoint(
                dt = "2026-01-09",
                value = 9f
        ),MeasurementDataPoint(
                dt = "2026-01-10",
                value = 10f
        ), MeasurementDataPoint(
                dt = "2026-01-11",
                value = 11f
        ), MeasurementDataPoint(
                dt = "2026-01-12",
                value = 12f
        ),)
    }
}