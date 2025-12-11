package com.example.eventmanagement

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.eventmanagement.api.RetrofitClient
import com.example.eventmanagement.navigation.AppNavigation
import com.example.eventmanagement.ui.theme.EventManagementTheme
import com.example.eventmanagement.viewmodel.EventViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        testApiConnection()

        setContent {
            EventManagementTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    val viewModel: EventViewModel = viewModel()

                    AppNavigation(
                        navController = navController,
                        viewModel = viewModel
                    )
                }
            }
        }
    }


    private fun testApiConnection() {
        lifecycleScope.launch {
            try {
                Log.d("API_TEST", "═══════════════════════════════════════════")
                Log.d("API_TEST", "🔵 Testing API Connection...")
                Log.d("API_TEST", "📡 URL: http://10.0.2.2/event_api/")

                val response = RetrofitClient.apiService.getAllEvents()

                if (response.isSuccessful) {
                    val apiResponse = response.body()
                    val eventCount = apiResponse?.data?.size ?: 0

                    Log.d("API_TEST", "✅ SUCCESS! Connected to API")
                    Log.d("API_TEST", "📊 Total Events: $eventCount")
                    Log.d("API_TEST", "═══════════════════════════════════════════")

                    runOnUiThread {
                        Toast.makeText(
                            this@MainActivity,
                            "✅ API Connected! Events: $eventCount",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                } else {
                    Log.e("API_TEST", "❌ HTTP Error: ${response.code()}")
                    Log.e("API_TEST", "═══════════════════════════════════════════")

                    runOnUiThread {
                        Toast.makeText(
                            this@MainActivity,
                            "❌ API Error: ${response.code()}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

            } catch (e: Exception) {
                Log.e("API_TEST", "❌ Connection Failed: ${e.message}")
                Log.e("API_TEST", "═══════════════════════════════════════════")
                e.printStackTrace()

                runOnUiThread {
                    Toast.makeText(
                        this@MainActivity,
                        "❌ Cannot connect to server",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
}