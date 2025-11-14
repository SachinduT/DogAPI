package com.example.dogviewer.data.network

import com.example.dogviewer.data.model.DogApiResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    @GET("random/{count}")
    suspend fun getRandomPhotos(@Path("count") count: Int): DogApiResponse
}

object DogApi {
    private const val BASE_URL = "https://dog.ceo/api/breeds/image/"
    private val retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val retrofitService: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }
}
