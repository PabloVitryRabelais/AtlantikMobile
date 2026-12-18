package com.example.atlantik.modele

import kotlinx.serialization.Serializable

@Serializable
data class LoginResponse(
    val success: Boolean = false,
    val message: String,
    val token: String? = null,
    val client: Client? = null,
)
