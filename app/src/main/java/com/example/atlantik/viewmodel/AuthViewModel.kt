package com.example.atlantik.viewmodel

import android.util.Log

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.ktor.client.*
import io.ktor.client.engine.cio.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import io.ktor.http.ContentType
import com.example.atlantik.modele.Client
import com.example.atlantik.modele.LoginResponse
import io.ktor.http.contentType
import io.ktor.client.call.body
import com.example.atlantik.modele.LoginRequest

class AuthViewModel() : ViewModel() {
    private val client by lazy {
        HttpClient(CIO) {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    isLenient = true
                })
            }
        }
    }

    var estConnecte by mutableStateOf(false)
        private set

    var estEnChargement by mutableStateOf(false)
        private set

    var messageErreur by mutableStateOf<String?>(null)
        private set

    var tokenJwt by mutableStateOf<String?>(null)
        private set

    var utilisateurConnecte by mutableStateOf<Client?>(null)
        private set

    fun seConnecter(mel: String, mdp: String) {
        viewModelScope.launch {
            estEnChargement = true
            messageErreur = null
            try {
                val reponse: LoginResponse = client.post("http://10.0.2.2:8080/connexion") {
                    contentType(ContentType.Application.Json)
                    setBody(LoginRequest(mel, mdp))
                }.body()

                if (reponse.success) {
                    estConnecte = true
                    utilisateurConnecte = reponse.client
                    tokenJwt = reponse.token
                    tokenPartage = reponse.token
                    messageErreur = null
                } else {
                    estConnecte = false
                    messageErreur = reponse.message
                }
            } catch(e: Exception) {
                Log.e("AuthViewModel", "Échec de la requête de connexion", e)
                estConnecte = false
                messageErreur = e.toString()
            } finally {
                estEnChargement = false
            }
        }
    }

    fun seDeconnecter() {
        estConnecte = false
        utilisateurConnecte = null
        tokenJwt = null
        tokenPartage = null
    }

    companion object {
        var tokenPartage: String? = null
            private set
    }
}