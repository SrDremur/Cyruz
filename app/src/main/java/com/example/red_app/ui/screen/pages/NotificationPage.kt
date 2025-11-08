package com.example.red_app.ui.screen.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.red_app.R

@Composable
@Preview
fun NotificationPage(modifier: Modifier = Modifier) {
    Box {

    }
    LazyColumn (
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 10.dp),
        verticalArrangement = Arrangement.spacedBy(0.dp)
    ) {
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 16.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .shadow(20.dp,RoundedCornerShape(16.dp)),
                color = Color(0xFFE0F7FA)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp), // Padding interno para el contenido
                    verticalAlignment = Alignment.CenterVertically // Centra verticalmente
                ) {

                    // --- MODIFICADORES DE IMAGEN CORREGIDOS ---
                    Image(
                        painter = painterResource(id = R.drawable.calendario),
                        contentDescription = "Imagen de perfil",
                        modifier = Modifier
                            .size(50.dp) // 1. Define el tamaño (50x50)
                            .clip(CircleShape) // 2. Recorta ese tamaño 50x50
                            .border(3.dp, Color.White, CircleShape), // 3. Borde a ese recorte
                        contentScale = ContentScale.Crop
                    )

                    // Espaciador
                    Spacer(modifier = Modifier.width(16.dp))

                    // Columna para los textos
                    Column(
                        modifier = Modifier.weight(1.0f) // Ocupa el espacio restante
                    ) {
                        Text(
                            text = "Tenemos una cita pendiente",
                            fontSize = 18.sp, // Ajuste de tamaño
                            fontWeight = FontWeight.SemiBold,
                            color = Color.Black
                        )
                        Text(
                            text = "La cita para el doctor Mendoza esta programada para el 10 de agosto del 2026 a las 4:00 pm.",
                            fontSize = 12.sp, // Ajuste de tamaño
                            fontWeight = FontWeight.Normal, // Ajuste de peso
                            color = Color.Gray // Ajuste de color
                        )
                    }
                }
            }
        }
        item{
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 16.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .shadow(20.dp,RoundedCornerShape(16.dp)),
                color = Color(0xFFE0F7FA)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp), // Padding interno para el contenido
                    verticalAlignment = Alignment.CenterVertically // Centra verticalmente
                ) {

                    // --- MODIFICADORES DE IMAGEN CORREGIDOS ---
                    Image(
                        painter = painterResource(id = R.drawable.pastillas),
                        contentDescription = "Imagen de perfil",
                        modifier = Modifier
                            .size(50.dp) // 1. Define el tamaño (50x50)
                            .clip(CircleShape) // 2. Recorta ese tamaño 50x50
                            .border(3.dp, Color.White, CircleShape), // 3. Borde a ese recorte
                        contentScale = ContentScale.Crop
                    )

                    // Espaciador
                    Spacer(modifier = Modifier.width(16.dp))

                    // Columna para los textos
                    Column(
                        modifier = Modifier.weight(1.0f) // Ocupa el espacio restante
                    ) {
                        Text(
                            text = "Tu medicamento te espera",
                            fontSize = 18.sp, // Ajuste de tamaño
                            fontWeight = FontWeight.SemiBold,
                            color = Color.Black
                        )
                        Text(
                            text = "Tomar medicamento programado para las 10:30 am.",
                            fontSize = 12.sp, // Ajuste de tamaño
                            fontWeight = FontWeight.Normal, // Ajuste de peso
                            color = Color.Gray // Ajuste de color
                        )
                    }
                }
            }
        }
    }
}