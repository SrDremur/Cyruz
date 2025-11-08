package com.example.red_app.ui.screen.Formularios

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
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
import com.example.red_app.ui.screen.login.Sig

@Composable
fun EditScreen(
    onGuardarClick: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var contraseña by remember { mutableStateOf("") }
    var confirm by remember { mutableStateOf("") }
    var estatura by remember { mutableStateOf("") }

    var correoError by remember { mutableStateOf(false) }
    var nameError by remember { mutableStateOf(false) }
    var lastNameError by remember { mutableStateOf(false) }
    var contraseñaError by remember { mutableStateOf(false) }
    var confirmError by remember { mutableStateOf(false) }
    var estaturaError by remember { mutableStateOf(false) }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ){
        Image(
            painter = painterResource(R.drawable.perfil),
            contentDescription = "Icono de cyruz",
            modifier = Modifier
                .padding(start = 120.dp)
                .padding(top=16.dp)
                .size(150.dp),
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
                text = "Editar perfil",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier
                    .padding(horizontal = 110.dp)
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
                errorMessage = "Ingrese un nombre de usuario valido",
                label = "Nombre de usuario nuevo:",
                isError = nameError)
        }
        item {
            Input(lastName,{
                lastName = it
                if (lastNameError) lastNameError = false
            },
                errorMessage = "Ingrese su descripción",
                isError = lastNameError,
                label = "Descripción:")
        }
        item {
            Input(correo,{
                correo = it
                if (correoError) correoError = false
            },
                errorMessage = "Ingrese un No.Telefonico",
                isError = correoError,
                label = "No.Telefono:")
        }
        item {
            Input(contraseña,{
                contraseña = it
                if (contraseñaError) contraseñaError = false
            },
                errorMessage = "Ingrese su fecha de nacimiento",
                isError = contraseñaError,
                label = "Fecha de nacimiento:")
        }
        item {
            Input(confirm,{
                confirm = it
                if (confirmError) confirmError = false
            },
                errorMessage = "Ingrese su peso",
                isError = contraseñaError,
                label = "Peso:")
        }
        item {
            Input(estatura,{
                estatura = it
                if (estaturaError) estaturaError = false
            },
                errorMessage = "Ingrese su estatura en metros",
                isError = estaturaError,
                label = "Estatura:")
        }
        item {
            Sig(onClick = {
                contraseñaError = contraseña.isBlank()
                correoError = correo.isBlank()
                nameError = name.isBlank()
                lastNameError = lastName.isBlank()
                confirmError = confirm.isBlank()
                estaturaError = estatura.isBlank()

                val Errores = contraseñaError || correoError || nameError || lastNameError ||confirmError||estaturaError

                if(!Errores){
                    onGuardarClick()
                }
            }
            )
        }
    }
}