package com.example.atlantik

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.atlantik.ui.theme.AtlantikTheme
import com.example.atlantik.viewmodel.ReservationViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.atlantik.ecrans.*
import com.example.atlantik.navigation.Destination
import androidx.compose.runtime.getValue
import com.example.atlantik.viewmodel.AuthViewModel

class MainActivity : ComponentActivity() {
    private val resaViewModel : ReservationViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AtlantikTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    val jwt = AuthViewModel.tokenPartage

                    NavHost(
                        navController = navController,
                        startDestination = Destination.Accueil.route
                    ) {
                        composable(Destination.Accueil.route) {
                            EcranAccueil(
                                versListe = { navController.navigate(Destination.Reservations.route) },
                                versAjout = { }
                            )
                        }

                        composable(Destination.Reservations.route) {
                            val reservations by resaViewModel.reservationStateFlow.collectAsStateWithLifecycle()
                            val chargement by resaViewModel.isLoading.collectAsStateWithLifecycle()
                            EcranReservations(
                                reservations = reservations,
                                surClicProduit = { },
                                retourAccueil = { navController.popBackStack() },
                                isLoading = { chargement }
                            )
                        }

                        if (jwt === null) {
                            composable(Destination.Connexion.route) {

                            }
                        }
                    }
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
    AtlantikTheme {
        Greeting("Android")
    }
}