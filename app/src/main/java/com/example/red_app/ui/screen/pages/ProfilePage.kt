package com.example.red_app.ui.screen.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.red_app.R
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.rememberCameraPositionState

@Composable
@Preview
fun Languages(language : String){
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = Color.Blue.copy(alpha = 0.15f),
        //shadowElevation = 4.dp
    ){
        Text(
            text = language,
            fontSize = 20.sp,
            color = Color.Black,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )
    }
}
@Composable

fun ProfilePage(modifier: Modifier = Modifier) {

    val ubicacion = LatLng(41.890337946095876, 12.492241612097244)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(ubicacion, 13f) // Zoom de 10f
    }

    val languages = listOf(
        "C++", "Java", "c##", "JavaScript",
        "SQL", "NoSQL",  "C#"
    )
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFffffff))
    ) {
        Text(
            text = "Moreno Lopez Juan Jose",
            fontSize = 25.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color.Blue,
            modifier = Modifier.padding(top = 350.dp).padding(horizontal = 30.dp)
        )
        Text(
            text = "morenolopezjuan@micorreo.upp.edu.mx",
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.Gray,
            modifier = Modifier.padding(top = 375.dp).padding(horizontal = 30.dp)
        )
        Image(
            painter = painterResource(id = R.drawable.baner_ado),
            contentDescription = "Banner",
            modifier = Modifier
                .fillMaxWidth(),
            contentScale = ContentScale.Crop
        )
        Image(
            painter = painterResource(id = R.drawable.perfil),
            contentDescription = "Imagen de perfil",
            modifier = Modifier
                .padding(top = 130.dp)
                .padding(horizontal = 30.dp)
                .size(200.dp)
                .clip(CircleShape)
                .border(5.dp,Color.White,CircleShape),
            contentScale = ContentScale.Crop
        )
        Text(
            text = "Mi Ubicación favorita",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Blue,
            modifier = Modifier
                .padding(horizontal = 30.dp)
                .padding(top = 700.dp)
                .fillMaxWidth()
        )
        GoogleMap(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 30.dp)
                .padding(top = 750.dp)
                // --- AQUÍ CONTROLAS EL TAMAÑO ---
                .height(300.dp) // <-- Elige la altura que quieras
                .clip(RoundedCornerShape(12.dp)), // Para que tenga bordes redondeados

            cameraPositionState = cameraPositionState
        )
        Surface (
            shape = RoundedCornerShape(16.dp),
            color = Color.Blue.copy(alpha = 0.15f),
            modifier = Modifier.padding(top = 525.dp).padding(horizontal = 30.dp)
        ){
            Text(
                text = "Soy estudiante de la upp estudio la carrera en Ingienieria de la en TIID , Uno de mis sueños mas garndes es visitar el coliseo romano en mis tiempos libres disfruto de escuchar musica y )",
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black,
                modifier = Modifier.padding(horizontal = 30.dp, vertical = 20.dp)
            )
        }
        Surface (
            shape = RoundedCornerShape(16.dp),
            color = Color.Blue.copy(alpha = 0.15f),
            modifier = Modifier.padding(top = 300.dp).padding(start = 550.dp)
        ){
            Text(
                text = "Editar✏️",
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black,
                modifier = Modifier.padding(horizontal = 30.dp, vertical = 20.dp)
            )
        }
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 450.dp),

            // Espacio entre cada "chip"
            horizontalArrangement = Arrangement.spacedBy(20.dp),

            // Márgenes para que el primer y último elemento no se peguen
            contentPadding = PaddingValues(horizontal = 30.dp)
        ) {
            // 4. Creamos un item por cada lenguaje en la lista
            items(languages) { language ->
                Languages(language = language)
            }
        }
    }
}