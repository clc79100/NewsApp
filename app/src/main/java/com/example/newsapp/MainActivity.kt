package com.example.newsapp

import android.icu.text.CaseMap
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.newsapp.ui.theme.NewsAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewsAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    HomeScreen()
                }
            }
        }
    }
}

@Composable
fun HomeScreen(){
    val newsList = listOf(
        "Tecnología: Nueva actualización de Android trae mejoras en seguridad",
        "Deportes: La selección mexicana gana su partido de clasificación",
        "Economía: El peso se fortalece frente al dólar en la última jornada",
        "Ciencia: Descubren un exoplaneta con condiciones similares a la Tierra",
        "Salud: Expertos recomiendan dormir al menos 7 horas para mejorar la memoria",
        "Internacional: Aumenta la cooperación entre países para combatir el cambio climático",
        "Entretenimiento: Estrenan la película más esperada del año en cines"
    )

    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(all = 32.dp)
    ){
        TopBar()
        Row (
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 10.dp),

        ){
            Text(
                text = "Noticias",
                fontSize = 26.sp,
                fontWeight = FontWeight.ExtraBold,
                color = if(true) Color.Black else Color.Gray
            )
            Text(
                text = "Eventos",
                fontSize = 26.sp,
                fontWeight = FontWeight.ExtraBold,
                color = if(false) Color.Black else Color.Gray

            )
            Text(
                text = "Clima",
                fontSize = 26.sp,
                fontWeight = FontWeight.ExtraBold,
                color = if(false) Color.Black else Color.Gray
            )
        }
        Text(
            text = "Ultimas noticias",
            fontSize = 22.sp,
            fontWeight = FontWeight.ExtraBold,
            modifier = Modifier
                .padding(vertical = 10.dp)
        )
        LazyRow (

        ){
            items((1..3).toList()){ news ->
                LastNewsCard(
                    title = "El presidente de EUU no muestra signos de arrepentim....",
                    date = "febrero 08 -2024")
            }
        }

        Text(
            text = "Alrededor del mundo",
            fontSize = 22.sp,
            fontWeight = FontWeight.ExtraBold,
            modifier = Modifier
                .padding(vertical = 10.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
        ) {
            items(items = newsList){news ->
                NewsCard(news = news)
            }
        }


    }

}


@Composable
fun TopBar(){
    OutlinedTextField(
        value = "",
        singleLine = true,
        colors = OutlinedTextFieldDefaults.colors(disabledBorderColor = Color.Magenta),
        onValueChange = {

        },
        placeholder = {
            Text(
                text = "Buscar",
                fontWeight = FontWeight.Bold,
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "search",
            )
        },
        modifier = Modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(24.dp)
    )
}

@Composable
fun LastNewsCard(title: String, date: String){
    Card (
        modifier = Modifier
            .width(220.dp)
            .height(160.dp)
            .padding(start = 20.dp),
        shape = RoundedCornerShape(20.dp),

        elevation = CardDefaults.cardElevation(4.dp)
    ){
        Column (
            modifier = Modifier
                .padding(all = 8.dp)
        ){
            Text(
                text = title,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .weight(1f)
            )
            Text(
                text = date,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun NewsCard(news: String){

    Card (
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .padding(all = 10.dp),
        shape = RoundedCornerShape(25.dp),
        elevation = CardDefaults.cardElevation(4.dp)

    ){
        Text(
            text = news,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(all = 8.dp)

        )
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    NewsAppTheme {
        HomeScreen()
    }
}