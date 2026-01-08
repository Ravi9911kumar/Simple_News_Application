package com.example.newsapp.models

import android.util.Log
import android.view.View
import androidx.compose.runtime.mutableStateOf

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.newsapp.Repo.repo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.math.log

class MyViewModel : ViewModel() {
    val result = mutableStateOf<NewsModels?>(null)
    val repo = repo()

    init {
        fetchNews()
    }

    fun fetchNews() {

            viewModelScope.launch(Dispatchers.IO) {
                try {
                    val response = repo.newsprovider(country = "us", category = "sports")

                    Log.d("API_RESPONSE", "Response: $response")

                    if (response.isSuccessful) {
                        withContext(Dispatchers.Main) {
                            result.value = response.body()  // ✅ Update LiveData safely
                        }
                    } else {
                        Log.e("API_ERROR", "Error: ${response.code()} ${response.message()}")
                    }
                } catch (e: Exception) {
                    Log.e("NETWORK_ERROR", "Exception: ${e.message}")
                }

        }
    }
}


class MyviewModel2: ViewModel(){

    val result = mutableStateOf<NewsModels?>(null)
    val repo = repo()

    init {
        fetchNews()
    }

    fun fetchNews() {

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val response = repo.newsprovider(country = "us", category = "business")

                Log.d("API_RESPONSE", "Response: $response")

                if (response.isSuccessful) {
                    withContext(Dispatchers.Main) {
                        result.value = response.body()  // ✅ Update LiveData safely
                    }
                } else {
                    Log.e("API_ERROR", "Error: ${response.code()} ${response.message()}")
                }
            } catch (e: Exception) {
                Log.e("NETWORK_ERROR", "Exception: ${e.message}")
            }

        }
    }

}
