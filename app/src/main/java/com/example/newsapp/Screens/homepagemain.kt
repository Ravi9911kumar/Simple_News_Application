package com.example.newsapp.Screens

import android.net.Uri
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import coil3.compose.AsyncImage

import com.example.newsapp.models.MyViewModel

import com.example.newsapp.models.Article
import java.net.URLEncoder
import java.nio.charset.StandardCharsets


@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.KITKAT)
@Composable
fun homepage(viewModel: MyViewModel, navController: NavHostController) {
    val response = viewModel.result.value?.articles ?: emptyList()


    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("News App", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF1976D2))
            )
        }
    ) {innerPadding->


        LazyColumn(
            modifier = Modifier
                .fillMaxSize().padding(innerPadding)
                .padding(16.dp)
        ) {
            items(response) { article ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp).clickable(onClick = {
                            val title = article.title?: "No Title"
                            val imgUrl = URLEncoder.encode(article.urlToImage, StandardCharsets.UTF_8.toString())
                            val description = article.description ?: "No description"
                            val authors=article.author?:"NO AUTHOR"
                            val publishedat=article.publishedAt?:"NO DATE"

                            navController.navigate("newsDetail/${title.toString()}/$imgUrl/$description/$authors/$publishedat")

                        }),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1976D2), contentColor = Color.White)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Image on the left (40% width)
                        AsyncImage(
                            model = article.urlToImage ?: "",
                            contentDescription = "News Image",
                            modifier = Modifier
                                .weight(0.4f)
                                .height(100.dp)
                        )

                        Spacer(modifier = Modifier.width(8.dp)) // Space between image and text

                        // Text and Button in a Column (right side)
                        Column(
                            modifier = Modifier.weight(0.6f)
                        ) {
                            Text(
                                text = article.title ?: "No Title",
                                color = Color.White
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            IconButton(onClick = {
                                val title = article.title?: "No Title"
                                val imgUrl = URLEncoder.encode(article.urlToImage, StandardCharsets.UTF_8.toString())
                                val description = article.description ?: "No description"
                                val authors=article.author?:"NO AUTHOR"
                                val publishedat=article.publishedAt?:"NO DATE"

                                navController.navigate("newsDetail/${title.toString()}/$imgUrl/$description/$authors/$publishedat")

                            }) {
                                Icon(imageVector = Icons.Default.ArrowForward, contentDescription = "View Details", tint = Color.White)
                            }
                        }
                    }
                }
            }
        }
    }


}



