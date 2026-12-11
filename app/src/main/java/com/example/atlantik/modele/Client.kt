package com.example.atlantik.modele

import kotlinx.serialization.Serializable

@Serializable
data class Client(
    val noclient: Int,
    val nom: String,
    val prenom: String,
    val mel: String,
    val ville: String,
    val codepostal: String,
    val telephonefixe: String,
    val telephonemobile: String,
)
