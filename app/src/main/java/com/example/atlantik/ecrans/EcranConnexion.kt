package com.example.atlantik.ecrans

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun EcranConnexion(
    seConnecter: (String, String) -> Unit,
    estEnChargement: Boolean,
    messageErreur: String?,
    estConnecte: Boolean,
    connexionReussie: () -> Unit
) {
    var mel by remember { mutableStateOf("") }
    var motDePasse by remember { mutableStateOf("") }

    LaunchedEffect(estConnecte) {
        if (estConnecte) connexionReussie()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Connexion",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Connectez-vous avant d'acceder a l'application.",
            style = MaterialTheme.typography.bodyLarge
        )
        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = mel,
            onValueChange = { mel = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Adresse e-mail") },
            singleLine = true,
            enabled = !estEnChargement,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
        )
        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = motDePasse,
            onValueChange = { motDePasse = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Mot de passe") },
            singleLine = true,
            enabled = !estEnChargement,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
        )

        if (messageErreur != null) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = messageErreur,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium
            )
        }

        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = { seConnecter(mel.trim(), motDePasse) },
            modifier = Modifier.fillMaxWidth(),
            enabled = mel.isNotBlank() && motDePasse.isNotBlank() && !estEnChargement
        ) {
            if (estEnChargement) {
                CircularProgressIndicator()
            } else {
                Text("Se connecter")
            }
        }
    }
}
