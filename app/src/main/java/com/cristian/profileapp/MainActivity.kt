package com.cristian.profileapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import com.cristian.profileapp.ui.ProfileScreen
//import com.cristian.profileapp.ui.theme.CRISTIAN
import com.cristian.profileapp.ui.theme.CRISTIANTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CRISTIANTheme() {
                ProfileScreen()
            }
        }
    }
}