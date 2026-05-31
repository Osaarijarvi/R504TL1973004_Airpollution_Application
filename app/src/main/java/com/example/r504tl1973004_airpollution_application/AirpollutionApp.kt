package com.example.r504tl1973004_airpollution_application

import android.app.Application
import com.example.r504tl1973004_airpollution_application.data.AirpollutionAPIImpl
import com.example.r504tl1973004_airpollution_application.domain.AirpollutionAPI

class AirpollutionApp: Application() {
    val api: AirpollutionAPI by lazy {
        AirpollutionAPIImpl()
    }
}