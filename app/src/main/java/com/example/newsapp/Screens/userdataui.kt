package com.example.newsapp.Screens

import android.graphics.drawable.Icon
import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil3.compose.AsyncImage
import com.example.newsapp.models.MyViewModel

import java.nio.file.WatchEvent

@Composable
fun userdataUi(viewModel: MyViewModel, navHostController: NavHostController) {
    val categoryvalue = remember { mutableStateOf("") }
    val response = viewModel.result.value?.articles ?: emptyList()

    LaunchedEffect(Unit) {
        viewModel.fetchNews() // Load default news on start
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
//

            if (response?.isNotEmpty() == true) {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    items(response) { article ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                                .clickable {
                                    val title = Uri.encode(article.title ?: "No Title")
                                    val imgUrl = Uri.encode(article.urlToImage ?: "")
                                    val description = Uri.encode(article.description ?: "No description")
                                    navHostController.navigate("newsDetail/$title/$imgUrl/$description")
                                },
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFF1976D2), contentColor = Color.White)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                AsyncImage(
                                    model = article.urlToImage ?: "",
                                    contentDescription = "News Image",
                                    modifier = Modifier
                                        .weight(0.4f)
                                        .height(100.dp)
                                )

                                Spacer(modifier = Modifier.width(8.dp))

                                Column(modifier = Modifier.weight(0.6f)) {
                                    Text(text = article.title ?: "No Title", color = Color.White)

                                    Spacer(modifier = Modifier.height(8.dp))

                                    IconButton(onClick = {
                                        val title = Uri.encode(article.title ?: "No Title")
                                        val imgUrl = Uri.encode(article.urlToImage ?: "")
                                        val description = Uri.encode(article.description ?: "No description")
                                        val category = if (categoryvalue.value.isNotEmpty()) categoryvalue.value else "general"
                                        val authors = article.author ?: "No Author"
                                        val publishedAt = article.publishedAt ?: "No Published Date"
                                        navHostController.navigate("newsDetail/$title/$imgUrl/$description/$category/$authors/$publishedAt")
                                    }) {
                                        Icon(imageVector = Icons.Default.ArrowForward, contentDescription = "View Details", tint = Color.White)
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                Text("No news found", modifier = Modifier.padding(16.dp))
            }
        }
    }
}