package com.example.atlantik.modele

import kotlinx.serialization.Serializable

@Serializable
data class LoginRequest(
    val mel: String,
    val mdp: String
)
