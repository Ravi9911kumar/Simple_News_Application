package com.example.newsapp.Screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.example.newsapp.models.Article
import com.example.newsapp.models.MyViewModel
import okhttp3.Response



@Composable
fun detailspage(navController: NavController, title: String, imageUrl: String, description: String) {
        Box(
            modifier = Modifier.fillMaxSize().padding(20.dp)
        ){
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
            ) {
                Text(text = title, modifier = Modifier.size(40.dp))

                Spacer(modifier = Modifier.height(160.dp))

                AsyncImage(
                    model = imageUrl,
                    contentDescription = "News Image",
                    modifier = Modifier.fillMaxWidth().height(250.dp)
                )

                Text(text = description)
                Spacer(modifier = Modifier.height(160.dp))


            }
        }



}


