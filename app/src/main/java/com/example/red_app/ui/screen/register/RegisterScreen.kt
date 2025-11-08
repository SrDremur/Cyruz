package com.example.red_app.ui.screen.register

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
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
fun RegisterScreen(
    modifier: Modifier = Modifier,
    onOpenMainClicked: () -> Unit,
    onOpenLoginClicked: () -> Unit
){
    var name by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var contraseña by remember { mutableStateOf("") }
    var confirm by remember { mutableStateOf("") }

    var correoError by remember { mutableStateOf(false) }
    var nameError by remember { mutableStateOf(false) }
    var lastNameError by remember { mutableStateOf(false) }
    var contraseñaError by remember { mutableStateOf(false) }
    var confirmError by remember { mutableStateOf(false) }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ){
        Image(
            painter = painterResource(R.drawable.logocyruz),
            contentDescription = "Icono de cyruz",
            modifier = Modifier
                .padding(horizontal = 100.dp)
                .size(200.dp),
            contentScale = ContentScale.Crop
        )
    }
    LazyColumn (
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 170.dp)
            .background(Color.White)
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Sign-up",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier
                    .padding(horizontal = 125.dp)
                    .padding(top = 16.dp)
                    .fillMaxWidth()
            )
        }
        item {
            Input(name,
                {
                    name = it
                    if (nameError) nameError = false
                },
                errorMessage = "Ingrese su nombre(s)",
                label = "Nombre(s):",
                isError = nameError)
        }
        item {
            Input(lastName,{
                lastName = it
                if (lastNameError) lastNameError = false
            },
                errorMessage = "Ingrese sus apellidos",
                isError = lastNameError,
                label = "Apellidos:")
        }
        item {
            Input(correo,{
                correo = it
                if (correoError) correoError = false
            },
                errorMessage = "Ingrese un correo valido",
                isError = correoError,
                label = "E-mail:")
        }
        item {
            Input(contraseña,{
                contraseña = it
                if (contraseñaError) contraseñaError = false
            },
                errorMessage = "Ingrese un correo valido",
                isError = contraseñaError,
                label = "Contraseña:")
        }
        item {
            Input(confirm,{
                confirm = it
                if (confirmError) confirmError = false
            },
                errorMessage = "La contraseña no coincide",
                isError = contraseñaError,
                label = "Confirmar contraseña:")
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
    }
}
