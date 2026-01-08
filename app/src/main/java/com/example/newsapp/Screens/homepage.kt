package com.example.newsapp.Screens

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import coil3.compose.AsyncImage
import com.example.newsapp.models.MyViewModel


@Composable
fun homepage(viewModel: MyViewModel) {

    val response=viewModel.result.value?.articles ?: emptyList()


    Log.d("ui","${viewModel.result.value}")

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {


        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(16.dp)
        ) {



                items(response){
                    article->

                    Card(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        shape = CardDefaults.elevatedShape,


                        colors = CardColors(

                            containerColor = Color(0xFF1976D2), // Blue
                            contentColor = Color.White,
                            disabledContainerColor = Color(0xFFE0E0E0),
                            disabledContentColor = Color(0xFF9E9E9E)
                        )

                    ) {
                        val imageUrl = article.urlToImage ?: ""

//

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(text = article.title ?: "No Title", color = Color.White)

                        if (imageUrl.isNotEmpty()) {
                            AsyncImage(
                                model = imageUrl,
                                contentDescription = "User Profile",
                                modifier = Modifier
                                    .size(10.dp),
                                imageLoader = TODO()
                            )
                        }

                        }}



            }
        }

    }

