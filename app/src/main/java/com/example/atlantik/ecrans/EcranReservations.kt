package com.example.atlantik.ecrans

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.atlantik.modele.Reservation
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun EcranReservations(
    reservations: List<Reservation>,
    retourAccueil: () -> Unit,
    isLoading: Boolean,
    erreur: String? = null
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.primaryContainer
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 8.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = retourAccueil) {
                    Text(
                        text = "←",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                Column(modifier = Modifier.padding(start = 4.dp)) {
                    Text(
                        text = "Mes réservations",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Text(
                        text = if (reservations.size == 1) {
                            "1 réservation"
                        } else {
                            "${reservations.size} réservations"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 18.dp)
                .padding(top = 8.dp)
        ) {
            items(reservations) { resa ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 2.dp, vertical = 6.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .border(
                            width = 1.dp,
                            color = MaterialTheme.colorScheme.outlineVariant,
                            shape = RoundedCornerShape(18.dp)
                        ),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row() {
                            Text(text = "#"+(resa.id).toString(), style = MaterialTheme.typography.titleMedium)
                            Text(text = " ${resa.nomPortDepart} -> ${resa.nomPortArive}")
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Row() {
                            val dateHeureDepart = SimpleDateFormat(
                                "yyyy-MM-dd HH:mm",
                                Locale.getDefault()
                            ).parse(resa.dateHeureDepart)
                            val dateDepart = dateHeureDepart?.let {
                                SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(it)
                            }
                            val heureDepart = dateHeureDepart?.let {
                                SimpleDateFormat("HH:mm", Locale.getDefault()).format(it)
                            }

                            val dateHeureArrivee = SimpleDateFormat(
                                "yyyy-MM-dd HH:mm",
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