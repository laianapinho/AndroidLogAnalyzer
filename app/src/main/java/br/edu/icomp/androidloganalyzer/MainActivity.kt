package br.edu.icomp.androidloganalyzer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import br.edu.icomp.androidloganalyzer.presentation.screen.MainScreen
import br.edu.icomp.androidloganalyzer.ui.theme.AndroidLogAnalyzerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AndroidLogAnalyzerTheme {
                MainScreen()
            }
        }
    }
}