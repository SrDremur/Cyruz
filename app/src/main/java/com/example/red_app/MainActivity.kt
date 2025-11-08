package com.example.red_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.red_app.ui.screen.container.ScreenContainer
import com.example.red_app.ui.theme.Red_appTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Red_appTheme {
                ScreenContainer()
            }
        }
    }
}
