package com.example.trivialapp_base

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.trivialapp_base.ui.theme.TrivialAPP_BaseTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TrivialAPP_BaseTheme {
                // Controlador de navegación
                Box(modifier = Modifier
                    .fillMaxSize()) {
                    Text(text = "Question Statement", modifier = Modifier.align(Alignment.Center))
                    Text(text = "Round /10")
                }
                Box(modifier = Modifier
                    .fillMaxSize()
                    ){
                    Button(onClick = {}) {
                        Text(text = "Answer 1")
                    }
                    Button(onClick = {}) {
                        Text(text = "Answer 2")
                    }
                    Button(onClick = {}) {
                        Text(text = "Answer 1")
                    }
                    Button(onClick = {}) {
                        Text(text = "Answer 1")
                    }
                }

                // Instanciamos el ViewModel una vez



                // Definición de rutas y navegación



            }
        }
    }
}
