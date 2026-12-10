package utez.edu.mx.practica_regalo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import utez.edu.mx.practica_regalo.screens.GiftAppScreen
import utez.edu.mx.practica_regalo.ui.theme.Practica_RegaloTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Practica_RegaloTheme {
                GiftAppScreen()
            }
        }
    }
}