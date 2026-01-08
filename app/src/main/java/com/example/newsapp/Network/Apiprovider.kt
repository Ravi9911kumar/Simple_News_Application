package com.example.newsapp.Network

import com.example.newsapp.utils.BASE_URL
import okhttp3.OkHttpClient

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiProvider {


//    val okHttpClient= OkHttpClient.Builder()

    fun providerapi()= Retrofit.Builder().baseUrl(BASE_URL)
//        .client(okHttpClient.build())
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(ApiService::class.java)


}