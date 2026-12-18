package com.example.atlantik.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.atlantik.modele.Reservation
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.engine.cio.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json

class ReservationViewModel() : ViewModel() {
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

    private val _reservationStateFlow: MutableStateFlow<List<Reservation>> = MutableStateFlow(emptyList())
    val reservationStateFlow: StateFlow<List<Reservation>> = _reservationStateFlow.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _erreurChargement = MutableStateFlow<String?>(null)
    val erreurChargement: StateFlow<String?> = _erreurChargement.asStateFlow()

    fun chargerMesReservations(token: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _erreurChargement.value = null
            try {
                val reponse: List<Reservation> = client.get("http://10.0.2.2:8080/mes-reservations") {
                    bearerAuth(token)
                }.body()
                _reservationStateFlow.value = reponse
            } catch(e: Exception) {
                Log.e("ReservationViewModel", "Échec du chargement des réservations", e)
                _erreurChargement.value = e.message ?: "Erreur inconnue pendant le chargement"
            } finally {
                _isLoading.value = false
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        client.close()
    }
}