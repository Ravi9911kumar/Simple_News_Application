package com.example.newsapp.Network


import com.example.newsapp.models.NewsModels
import com.example.newsapp.utils.APT_KEY
import retrofit2.Response

import retrofit2.http.GET
import retrofit2.http.Query


interface ApiService {

    @GET("top-headlines")
    suspend fun getTopHeadLines(

        @Query("country")  country: String,
        @Query("category")  category: String,
        @Query("apiKey")  apiKey: String= APT_KEY

    ): Response<NewsModels>
}