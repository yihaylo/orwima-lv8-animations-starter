package com.example.animations

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.example.animations.ui.theme.AnimationsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // TODO 7a: Spremiti darkTheme kao stanje (start from isSystemInDarkTheme()) i iskoristiti ga ispod.
            val bool = isSystemInDarkTheme()
            val darkTheme = remember { mutableStateOf(bool) }//themeViewModel.darkTheme.observeAsState(initial = true)
            AnimationsTheme (darkTheme = darkTheme.value){
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation(darkTheme = darkTheme,onToggleTheme = {})
                }
            }
        }
    }
}