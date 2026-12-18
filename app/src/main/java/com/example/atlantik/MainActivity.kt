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
import androidx.compose.runtime.LaunchedEffect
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
    private val resaViewModel: ReservationViewModel by viewModels()
    private val authViewModel: AuthViewModel by viewModels()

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

                    NavHost(
                        navController = navController,
                        startDestination = Destination.Connexion.route
                    ) {
                        composable(Destination.Accueil.route) {
                            EcranAccueil(
                                versListe = { navController.navigate(Destination.Reservations.route) },
                            )
                        }

                        composable(Destination.Reservations.route) {
                            val token = authViewModel.tokenJwt
                            val reservations by resaViewModel.reservationStateFlow.collectAsStateWithLifecycle()
                            val chargement by resaViewModel.isLoading.collectAsStateWithLifecycle()
                            val erreur by resaViewModel.erreurChargement.collectAsStateWithLifecycle()

                            LaunchedEffect(token) {
                                if (token != null) {
                                    resaViewModel.chargerMesReservations(token)
                                }
                            }

                            if (token != null) {
                                EcranReservations(
                                    reservations = reservations,
                                    retourAccueil = { navController.popBackStack() },
                                    isLoading = chargement,
                                    erreur = erreur
                                )
                            } else {
                                androidx.compose.material3.TextButton(
                                    onClick = { navController.navigate(Destination.Connexion.route) }
                                ) {
                                    Text("Connectez-vous pour voir vos réservations")
                                }
                            }
                        }

                        composable(Destination.Connexion.route) {
                            EcranConnexion(
                                seConnecter = authViewModel::seConnecter,
                                estEnChargement = authViewModel.estEnChargement,
                                messageErreur = authViewModel.messageErreur,
                                estConnecte = authViewModel.estConnecte,
                                connexionReussie = {
                                    navController.navigate(Destination.Accueil.route) {
                                        popUpTo(Destination.Connexion.route) {
                                            inclusive = true
                                        }
                                    }
                                }
                            )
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