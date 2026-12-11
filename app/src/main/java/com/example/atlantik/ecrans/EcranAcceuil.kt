package com.example.atlantik.ecrans

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun EcranAccueil(versListe: () -> Unit, versAjout: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Bienvenue dans Atlantik", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = versListe, modifier = Modifier.fillMaxWidth()) {
            Text(text = "Voir la liste des reservations")
        }
        Spacer(modifier = Modifier.height(12.dp))
        Button(onClick = versAjout, modifier = Modifier.fillMaxWidth()) {
            Text(text = "Ajouter un produit")
        }
    }
}