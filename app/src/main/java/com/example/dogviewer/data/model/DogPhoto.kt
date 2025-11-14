package com.example.dogviewer.data.model

import com.google.gson.annotations.SerializedName


data class DogApiResponse(
    @SerializedName("message") val photoUrls: List<String>,
    @SerializedName("status") val status: String
)
