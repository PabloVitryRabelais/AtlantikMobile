package com.example.atlantik.ecrans

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.atlantik.modele.Reservation
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun EcranReservations(
    reservations: List<Reservation>,
    surClicProduit: (Reservation) -> Unit,
    retourAccueil: () -> Unit,
    isLoading: () -> Boolean
) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Button(onClick = retourAccueil) {
            Text(text = "Retour à l'accueil")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Liste des reservations", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(reservations) { resa ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    onClick = { surClicProduit(resa) }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row() {
                            Text(text = "#"+(resa.id).toString(), style = MaterialTheme.typography.titleMedium)
                            Text(text = " ${resa.nomPortDepart} -> ${resa.nomPortArive}")
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Row() {
                            val dateHeureDepart = SimpleDateFormat(
                                "yyyy-MM-dd HH:mm:ss",
                                Locale.getDefault()
                            ).parse(resa.dateHeureDepart)
                            val dateDepart = dateHeureDepart?.let {
                                SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(it)
                            }
                            val heureDepart = dateHeureDepart?.let {
                                SimpleDateFormat("HH:mm", Locale.getDefault()).format(it)
                            }

                            val dateHeureArrivee = SimpleDateFormat(
                                "yyyy-MM-dd HH:mm:ss",
                                Locale.getDefault()
                            ).parse(resa.dateHeureArrivee)
                            val dateArrivee = dateHeureArrivee?.let {
                                SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(it)
                            }
                            val heureArrivee = dateHeureArrivee?.let {
                                SimpleDateFormat("HH:mm", Locale.getDefault()).format(it)
                            }

                            if (dateDepart == dateArrivee) Text(text = "$dateDepart | $heureDepart -> $heureArrivee")
                        }
                    }
                }
            }
        }
    }
}