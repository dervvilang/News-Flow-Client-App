package com.example.newsflowclientapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.newsflowclientapp.app.NewsApp
import com.example.newsflowclientapp.ui.theme.NewsFlowClientAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewsFlowClientAppTheme {
                NewsApp()
            }
        }
    }
}
