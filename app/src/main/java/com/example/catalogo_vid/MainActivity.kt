package com.example.catalogo_vid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.catalogo_vid.ui.theme.Catalogo_VidTheme

val listaJuegos = listOf(
    Juego("Call of duty", "Xbox", R.drawable.minecraft_img),
    Juego("Super Mario Bros", "Nintendo Switch", R.drawable.mario_bros_img),
    Juego("Minecraft", "Multiplataforma", R.drawable.minecraft_img),
    Juego("Dishonred", "Multiplataforma", R.drawable.minecraft_img),
    Juego("Left 4 Dead 2", "PC / Consolas", R.drawable.minecraft_img),
    Juego("Halo", "Xbox", R.drawable.minecraft_img),
    Juego("Pay Day 2", "Multiplataforma", R.drawable.minecraft_img),
    Juego("Forza Horizon 5", "PC / Xbox", R.drawable.mario_bros_img),
    Juego("Tetris", "Multiplataforma", R.drawable.minecraft_img),
    Juego("Grand Thief Auto", "PC / Consolas", R.drawable.minecraft_img),
)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Catalogo_VidTheme {
                Scaffold(
                    topBar = {
                        topbar()
                    }

                ) { paddingValues ->
                    CatalogoJuegos(
                        modifier = Modifier.padding(paddingValues)
                    )
                }
            }
        }
    }
}


data class Juego(
    val titulo: String,
    val plataforma: String,
    val imagen: Int
)

@Composable
fun cajasJuegos(juegos: Juego) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),

        shape = RoundedCornerShape(20.dp),

        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        )
    ) {

        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Image(
                painter = painterResource(id = juegos.imagen),
                contentDescription = juegos.titulo,
                modifier = Modifier
                    .size(80.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column {

                Text(
                    text = juegos.titulo,
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = juegos.plataforma,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

@Composable
fun CatalogoJuegos(modifier: Modifier = Modifier) {

    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {

        items(listaJuegos) { game ->
            cajasJuegos(juegos = game)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun topbar(){
    val topBarColor = Color(0xFF6A0032)
    TopAppBar(
        title = { Text(text = "IPN Catalogo de Videojuegos")},
        navigationIcon = {
            IconButton(onClick = { /* acción */ }) {
                Image(
                    painter = painterResource(id = R.drawable.ic_launcher_foreground),
                    contentDescription = "Logo",
                    modifier = Modifier.size(50.dp)
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = topBarColor,
            titleContentColor = Color.White
        )

    )
}

