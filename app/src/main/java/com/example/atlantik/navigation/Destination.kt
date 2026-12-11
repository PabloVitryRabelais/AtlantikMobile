package com.example.atlantik.navigation

sealed class Destination(val route: String) {
    object Accueil : Destination("acceuil")
    object Reservations : Destination("reservations")
    object Connexion : Destination("connexion")
}