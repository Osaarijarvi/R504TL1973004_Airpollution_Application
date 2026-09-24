package com.example.r504tl1973004_airpollution_application

import android.app.Application
import com.example.r504tl1973004_airpollution_application.data.AirpollutionAPIImpl
import com.example.r504tl1973004_airpollution_application.domain.AirpollutionAPI

class AirpollutionApp: Application() {
    val api: AirpollutionAPI by lazy {
        AirpollutionAPIImpl()
    }
}

/*
class AirpollutionApp: Application() {

    val api: AirpollutionAPI by lazy {

        val retro = Retrofit.Builder().baseUrl("http://10.0.2.2:5000/api/v1/").addConverterFactory(
            GsonConverterFactory.create()
        ).build()

        retro.create<AirpollutionAPI>()
    }
}
 */