package com.devakisatya0003.mobproasesmen3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.devakisatya0003.mobproasesmen3.ui.AppNavigation
import com.devakisatya0003.mobproasesmen3.ui.theme.MobproAsesmen3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MobproAsesmen3Theme {
                AppNavigation()
            }
        }
    }
}