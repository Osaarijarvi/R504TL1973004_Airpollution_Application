package com.example.r504tl1973004_airpollution_application.domain

import com.google.gson.annotations.SerializedName

data class Location(
    @SerializedName("location_id")
    val id: Int,

    @SerializedName("location")
    val locationName: String
)



