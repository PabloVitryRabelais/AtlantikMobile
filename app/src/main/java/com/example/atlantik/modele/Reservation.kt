package com.example.atlantik.modele

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class Reservation(
    @SerialName("no_reservation") val id: Int,
    @SerialName("montant_total") val montantTotal: Double,
    @SerialName("dateheure_depart") val dateHeureDepart: String,
    @SerialName("dateheure_arrivee") val dateHeureArrivee: String,
    @SerialName("nom_port_depart") val nomPortDepart: String,
    @SerialName("nom_port_arrive") val nomPortArive: String,
)
