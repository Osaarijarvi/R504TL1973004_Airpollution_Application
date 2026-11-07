package com.example.r504tl1973004_airpollution_application

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.r504tl1973004_airpollution_application.presentation.LocationsScreenRoot
import com.example.r504tl1973004_airpollution_application.presentation.MeasurementsScreenRoot
import com.example.r504tl1973004_airpollution_application.presentation.SensorsScreenRoot
import com.example.r504tl1973004_airpollution_application.ui.theme.R504TL1973004_Airpollution_ApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            R504TL1973004_Airpollution_ApplicationTheme {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = "locationsScreen"
                ) {

                    composable(route = "locationsScreen") {
                        LocationsScreenRoot(
                            onNavigate =
                                { locationId ->
                                    navController.navigate("sensorsScreen")
                                })
                    }
                    composable(route = "sensorsScreen") {
                        SensorsScreenRoot(
                            onNavigate = { sensorId ->
                                navController.navigate("measurementsScreen/${sensorId}")
                            },
                            onNavigateBack = {
                                navController.popBackStack()
                            }
                        )
                    }
                    composable(route = "measurementsScreen/{sensorId}") {
                        MeasurementsScreenRoot(
                            onNavigateBack = {
                                navController.popBackStack()
                            }
                        )
                    }
                }
            }
        }
    }


    @Composable
    fun Greeting(name: String, modifier: Modifier = Modifier) {
        Text(
            text = "Hello $name!",
            modifier = modifier
        )
    }

    @Preview(showBackground = true)
    @Composable
    fun GreetingPreview() {
        R504TL1973004_Airpollution_ApplicationTheme {
            Greeting("Android")
        }
    }
}