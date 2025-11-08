package com.example.red_app.ui.screen.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.red_app.R
import com.example.red_app.ui.components.Input
import com.example.red_app.ui.components.PrimaryButton

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    onOpenMainClicked: () -> Unit,
    onOpenRegisterClicked: () -> Unit
){
    var correo by remember { mutableStateOf("") }
    var contraseña by remember { mutableStateOf("") }

    var correoError by remember { mutableStateOf(false) }
    var contraseñaError by remember { mutableStateOf(false) }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ){
        Image(
            painter = painterResource(R.drawable.cyruzicon),
            contentDescription = "Icono de cyruz",
            modifier = Modifier
                .padding(horizontal = 90.dp, vertical = 20.dp)
                .size(200.dp),
            contentScale = ContentScale.Crop
        )
    }
    LazyColumn (
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 250.dp)
            .background(Color.White)
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Login",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier
                    .padding(horizontal = 135.dp)
                    .padding(top = 16.dp)
                    .fillMaxWidth()
            )
        }
        item {
            Input(correo,
                {
                    correo = it
                    if (correoError) correoError = false
                },
                errorMessage = "Ingrese un correo",
                label = "E-mail:",
                isError = correoError)
        }
        item {
            Input(contraseña,
                {
                contraseña = it
                if (contraseñaError) contraseñaError = false
            },
                errorMessage = "Ingrese la contraseña",
                isError = contraseñaError,
                label = "Contraseña:")
        }
        item {
            Row (
                modifier = Modifier
            ) {
                Image(
                    painter = painterResource(R.drawable.facebook),
                    contentDescription = "Icono de facebook",
                    modifier = Modifier
                        .padding(vertical = 20.dp, horizontal = 5.dp)
                        .size(110.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
                Image(
                    painter = painterResource(R.drawable.google),
                    contentDescription = "Icono de Google",
                    modifier = Modifier
                        .padding(vertical = 20.dp, horizontal = 5.dp)
                        .size(110.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
                Image(
                    painter = painterResource(R.drawable.apple),
                    contentDescription = "Icono de Apple",
                    modifier = Modifier
                        .padding(vertical = 20.dp, horizontal = 5.dp)
                        .size(110.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
            }
        }
        item {
            PrimaryButton(
                onClick = onOpenMainClicked,
                text = "Siguiente",
                isNavigationArrowVisible = true,
                modifier=Modifier
                    .padding(horizontal = 24.dp)
                    .fillMaxWidth(),
                colors= ButtonDefaults.buttonColors(
                    contentColor = Color.White,
                    containerColor = Color.DarkGray
                ),
                cornerRadius = 8.dp
            )
        }
        item {
            PrimaryButton(
                onClick = onOpenRegisterClicked,
                text = "No tienes una cuenta?",
                isNavigationArrowVisible = true,
                modifier=Modifier
                    .padding(horizontal = 24.dp)
                    .fillMaxWidth(),
                colors= ButtonDefaults.buttonColors(
                    contentColor = Color.White,
                    containerColor = Color.DarkGray
                ),
                cornerRadius = 8.dp
            )
        }
    }
}
@Composable
fun Sig (
    modifier: Modifier = Modifier,
    onClick: () -> Unit
){
    Button (
        onClick = onClick,
        modifier = Modifier
            .size(height = 60.dp, width = 355.dp)
            .padding(horizontal = 20.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFFE0E0E0))
    ){
        Text(
            text = "Siguiente",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            modifier = Modifier
                .padding(horizontal = 85.dp)
                .padding(top = 5.dp)
                .fillMaxWidth()
        )
    }
}