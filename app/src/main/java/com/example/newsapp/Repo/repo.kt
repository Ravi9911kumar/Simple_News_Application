package com.example.newsapp.Repo

import com.example.newsapp.Network.ApiProvider
import com.example.newsapp.models.NewsModels
import retrofit2.Response

class repo {
    suspend fun newsprovider(
        country: String,
        category: String,

    ):Response<NewsModels>{
        return ApiProvider.providerapi().getTopHeadLines(country=country,category=category)


    }
}