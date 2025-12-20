package com.example.uas_mobile_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.uas_mobile_app.ui.theme.EventScreen
import com.example.uas_mobile_app.ui.theme.UASMobileAppTheme
import com.example.uas_mobile_app.viewmodel.EventViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: EventViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge() // ✅ opsional tapi bagus

        setContent {
            UASMobileAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    EventScreen(viewModel = viewModel)
                }
            }
        }
    }
}
