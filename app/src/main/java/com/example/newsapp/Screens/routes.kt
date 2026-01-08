package com.example.newsapp.Screens

import kotlinx.serialization.Serializable
import java.io.Serial

sealed class routes {

     @Serializable
     object homepage:routes()
    @Serializable
    object detailspage:routes()

}