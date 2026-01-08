package com.example.newsapp.Screens

import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil3.compose.AsyncImage

@Composable
fun NewsDetailScreen(
    navController: NavHostController,
    title: String,
    imgUrl: String?,
    description: String?
    ,
    authors:String?,
    publishedAt:String?
) {
        val title = title
    Box(

    ){
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())

        ) {


            Spacer(modifier = Modifier.height(32.dp))

            AsyncImage(
                model = imgUrl,
                contentDescription = "News Image",
                modifier = Modifier.fillMaxWidth().height(250.dp)
            )
            Spacer(modifier = Modifier.height(32.dp))

            Text(text = title.toString(), fontSize = 24.sp
                )

            Spacer(modifier = Modifier.height(32.dp))


            Text(text=description.toString(), fontSize = 20.sp)






            Spacer(modifier = Modifier.height(20.dp))
            Text(text=authors.toString(), fontSize = 20.sp)



            Spacer(modifier = Modifier.height(20.dp))
            Text(text=publishedAt.toString(), fontSize = 20.sp)

        }
    }

}