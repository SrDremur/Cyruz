package com.example.red_app.ui.screen.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.red_app.R
import com.example.red_app.ui.components.PrimaryButton

@Composable

fun SettingsPage(
    modifier: Modifier = Modifier,
    onOpenEditarClicked: () -> Unit
) {
    var estaEditando by remember { mutableStateOf(false) }
    LazyColumn (
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 16.dp)
            .padding(top = 16.dp),
        verticalArrangement = Arrangement.spacedBy(0.dp)
    ) {
        item {
            Text(
                text = "Configuración de perfil",
                fontSize = 25.sp, // Ajuste de tamaño
                fontWeight = FontWeight.SemiBold,
                color = Color.Black
            )
        }
        item {

                Row(
                    modifier = Modifier.padding(16.dp), // Padding interno para el contenido
                    verticalAlignment = Alignment.CenterVertically // Centra verticalmente
                ) {

                    // --- MODIFICADORES DE IMAGEN CORREGIDOS ---
                    Image(
                        painter = painterResource(id = R.drawable.perfil),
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
                            text = "Sr Dremur",
                            fontSize = 20.sp, // Ajuste de tamaño
                            fontWeight = FontWeight.SemiBold,
                            color = Color.Black
                        )
                        Text(
                            text = "Tengo alergias a 107 tipos de acaros tales como al polvo, epitelio del gato, el pelaje de los perros, ademas de que tengo asma",
                            fontSize = 12.sp, // Ajuste de tamaño
                            fontWeight = FontWeight.Normal, // Ajuste de peso
                            color = Color.Gray // Ajuste de color
                        )
                    }
                }
        }
        item {
            Row(
                modifier = Modifier.padding(16.dp), // Padding interno para el contenido
                verticalAlignment = Alignment.CenterVertically // Centra verticalmente
            ) {

                // Columna para los textos
                Column(
                    modifier = Modifier.weight(1.0f) // Ocupa el espacio restante
                ) {
                    Text(
                        text = "Fecha de nacimiento",
                        fontSize = 18.sp, // Ajuste de tamaño
                        fontWeight = FontWeight.SemiBold,
                        color = Color.Black
                    )
                    Text(
                        text = "24 de agosto del 2006",
                        fontSize = 12.sp, // Ajuste de tamaño
                        fontWeight = FontWeight.Normal, // Ajuste de peso
                        color = Color.Gray // Ajuste de color
                    )
                }
            }

        }
        item{

                Row(
                    modifier = Modifier.padding(16.dp), // Padding interno para el contenido
                    verticalAlignment = Alignment.CenterVertically // Centra verticalmente
                ) {

                    // Columna para los textos
                    Column(
                        modifier = Modifier.weight(1.0f) // Ocupa el espacio restante
                    ) {
                        Text(
                            text = "Numero de telefono",
                            fontSize = 18.sp, // Ajuste de tamaño
                            fontWeight = FontWeight.SemiBold,
                            color = Color.Black
                        )
                        Text(
                            text = "24 de agosto del 2006",
                            fontSize = 12.sp, // Ajuste de tamaño
                            fontWeight = FontWeight.Normal, // Ajuste de peso
                            color = Color.Gray // Ajuste de color
                        )
                    }
                }

        }
        item {
            Row(
                modifier = Modifier.padding(16.dp), // Padding interno para el contenido
                verticalAlignment = Alignment.CenterVertically // Centra verticalmente
            ) {

                // Columna para los textos
                Column(
                    modifier = Modifier.weight(1.0f) // Ocupa el espacio restante
                ) {
                    Text(
                        text = "Peso",
                        fontSize = 18.sp, // Ajuste de tamaño
                        fontWeight = FontWeight.SemiBold,
                        color = Color.Black
                    )
                    Text(
                        text = "54 Kg.",
                        fontSize = 12.sp, // Ajuste de tamaño
                        fontWeight = FontWeight.Normal, // Ajuste de peso
                        color = Color.Gray // Ajuste de color
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(
                    modifier = Modifier.weight(1.0f) // Ocupa el espacio restante
                ) {
                    Text(
                        text = "Estatura",
                        fontSize = 18.sp, // Ajuste de tamaño
                        fontWeight = FontWeight.SemiBold,
                        color = Color.Black
                    )
                    Text(
                        text = "1.75 m.",
                        fontSize = 12.sp, // Ajuste de tamaño
                        fontWeight = FontWeight.Normal, // Ajuste de peso
                        color = Color.Gray // Ajuste de color
                    )
                }
            }
        }
        item {
            PrimaryButton(
                onClick = onOpenEditarClicked,
                text = "Editar",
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
            SettingsScreen()
        }
    }
}
@Composable
fun Editar (
    modifier: Modifier = Modifier,
    onEditarClick: () -> Unit
){
    Button (
        onClick = {
            onEditarClick
        },
        modifier = Modifier
            .size(height = 50.dp, width = 400.dp)
            .padding(horizontal = 0.dp)
            .clip(RoundedCornerShape(25.dp))
            .background(Color(0xFFE0E0E0))
    ){
        Text(
            text = "Editar",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            modifier = Modifier
                .padding(start = 120.dp)
                .padding(top = 5.dp)
                .fillMaxWidth()
        )
    }
}
@Composable
fun SettingsScreen() {
    // Estados para guardar si los interruptores están encendidos o apagados
    // Se inician en 'true' para coincidir con tu imagen
    var emailNotifications by remember { mutableStateOf(true) }
    var smsNotifications by remember { mutableStateOf(true) }
    var weeklyNewsletter by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Configuracion de notificaciones",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // 1. Fila de Push Notification (sin interruptor, como en la imagen)
        SettingsRow(
            icon = Icons.Default.Phone,
            text = "Push Notification"
        )

        Divider(modifier = Modifier.padding(vertical = 8.dp))

        // 2. Fila de Email Notification
        SettingsToggleRow(
            icon = Icons.Default.Email,
            text = "Email Notification",
            checked = emailNotifications,
            onCheckedChange = { emailNotifications = it }
        )

        Divider(modifier = Modifier.padding(vertical = 8.dp))

        // 3. Fila de SMS Notification
        SettingsToggleRow(
            icon = Icons.Default.Notifications,
            text = "SMS Notification",
            checked = smsNotifications,
            onCheckedChange = { smsNotifications = it }
        )

        Divider(modifier = Modifier.padding(vertical = 8.dp))

        // 4. Fila de Weekly Newsletter
        SettingsToggleRow(
            icon = Icons.Default.Info,
            text = "Weekly Newsletter",
            checked = weeklyNewsletter,
            onCheckedChange = { weeklyNewsletter = it }
        )
    }
}

// --- Composable reutilizable para filas CON interruptor ---

@Composable
fun SettingsToggleRow(
    icon: ImageVector,
    text: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically // Centra verticalmente los elementos
    ) {
        // Icono
        Icon(
            imageVector = icon,
            contentDescription = null, // Descriptivo si es importante para accesibilidad
            modifier = Modifier.size(24.dp)
        )

        Spacer(modifier = Modifier.width(16.dp))

        // Texto
        Text(
            text = text,
            modifier = Modifier.weight(1f) // <-- ¡Esta es la clave!
        )

        // Interruptor (Switch)
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
    }
}

// --- Composable reutilizable para filas SIN interruptor ---

@Composable
fun SettingsRow(
    icon: ImageVector,
    text: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp), // Un poco más de padding vertical
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(text = text)
    }
}

// --- Preview para ver el resultado en Android Studio ---

@Preview(showBackground = true)
@Composable
fun SettingsScreenPreview() {
    // Puedes envolverlo en tu tema de Material Design si tienes uno
    SettingsScreen()
}