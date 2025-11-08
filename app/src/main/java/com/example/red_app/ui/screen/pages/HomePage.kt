package com.example.red_app.ui.screen.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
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

@Composable
@Preview
fun HomePage(modifier: Modifier = Modifier) {
    Box (
        modifier = modifier
            .fillMaxWidth()
            .height(70.dp)
            .background(Color(0xFFffffff))
    ) {
        Text(
            text = "Hello, SrDremur",
            fontSize = 15.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color.Black,
            modifier = Modifier.padding(horizontal = 75.dp)
                .padding(top = 27.dp)
        )
        Image(
            painter = painterResource(R.drawable.perfil),
            contentDescription = "Imagen de perfil",
            modifier = Modifier
                .padding(vertical = 10.dp)
                .padding(horizontal = 10.dp)
                .size(50.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )
    }
    LazyColumn (
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 100.dp)
            .background(Color.White)
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ){
        item {
            ResumeCard()
        }
        item {
            Row (
                modifier = Modifier
            ){
                Horarios(modifier = Modifier.weight(1f))
                Citas(modifier = Modifier.weight(1f))
            }
        }
        item {
            Calendar()
        }
        item {
            Image(
                painter = painterResource(R.drawable.cyruz),
                contentDescription = "Imagen de Cyruz",
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
            )
        }
    }
}

@Composable
fun ResumeCard(modifier: Modifier = Modifier){
    Surface (
        modifier = Modifier
            .size(width = 400.dp, height = 200.dp)
            .padding(16.dp),
        shape = RoundedCornerShape(16.dp),
        color = Color(0xFF005187),
        shadowElevation = 4.dp
    ){
        Column (
            modifier = Modifier.fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ){
            Row (
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ){
                Text(
                    text = "Resume",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Black
                )
                Icon(
                    imageVector = Icons.Default.Face,
                    contentDescription = "Salud",
                    tint = Color.Black,
                    modifier = Modifier.size(30.dp)
                        .clip(CircleShape)
                        .background(Color( 0xFFffffdd))

                )
            }
        }
    }
}
@Composable
fun Horarios (modifier: Modifier = Modifier){
    Surface (
        modifier = Modifier
            .size(width = 180.dp, height = 400.dp)
            .padding(16.dp),
        shape = RoundedCornerShape(16.dp),
        color = Color(0xFF84b6f4),
        shadowElevation = 4.dp
    ){
        Column (
            modifier = Modifier.fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ){
            Row (
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ){
                Text(
                    text = "Horarios:",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Black
                )
                Icon(
                    imageVector = Icons.Default.MoreVert,
                    contentDescription = "Salud",
                    tint = Color.Black,
                    modifier = Modifier.size(30.dp)
                        .clip(CircleShape)
                        .background(Color( 0xFFffffdd))

                )
            }
        }
    }
}
@Composable
fun Citas (modifier: Modifier = Modifier){
    Surface (
        modifier = Modifier
            .size(width = 200.dp, height = 400.dp)
            .padding(16.dp),
        shape = RoundedCornerShape(16.dp),
        color = Color(0xFFc4dafa),
        shadowElevation = 4.dp
    ){
        Column (
            modifier = Modifier.fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ){
            Row (
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ){
                Text(
                    text = "Citas",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Black
                )
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Salud",
                    tint = Color.Black,
                    modifier = Modifier.size(30.dp)
                        .clip(CircleShape)
                        .background(Color( 0xFFffffdd))

                )
            }
        }
    }
}
@Composable
fun Calendar(modifier: Modifier = Modifier){
    Surface (
        modifier = Modifier
            .size(width = 800.dp, height = 400.dp)
            .padding(16.dp),
        shape = RoundedCornerShape(16.dp),
        color = Color(0xFFc4dafa),
        shadowElevation = 4.dp
    ){
        Column (
            modifier = Modifier.fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ){
            Row (
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ){
                Text(
                    text = "Calendario",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Black
                )
                Icon(
                    imageVector = Icons.Default.DateRange,
                    contentDescription = "Calendario",
                    tint = Color.Black,
                    modifier = Modifier.size(30.dp)
                        .clip(CircleShape)
                        .background(Color( 0xFFffffdd))

                )
            }
        }
    }
}