package com.example.pruebas.ui.theme.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun BotonesScreen(modifier: Modifier = Modifier) {
    var lastClicked by remember { mutableStateOf("Ninguno") }
    var isChecked by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Botones",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "Último click: $lastClicked",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Botón Relleno
        Button(onClick = { lastClicked = "Botón Relleno" }) {
            Text("Botón Relleno")
        }

        // Botón Elevado
        ElevatedButton(onClick = { lastClicked = "Botón Elevado" }) {
            Text("Botón Elevado")
        }

        // Botón Tonal
        FilledTonalButton(onClick = { lastClicked = "Botón Tonal" }) {
            Text("Botón Tonal")
        }

        // Botón Delineado
        OutlinedButton(onClick = { lastClicked = "Botón Delineado" }) {
            Text("Botón Delineado")
        }

        // Botón de Texto

        TextButton(onClick = { lastClicked = "Botón de Texto" }) {
            Text("Botón de Texto")
        }

        // Botón de Icono
        IconButton(onClick = { lastClicked = "Botón de Icono" }) {
            Icon(
                imageVector = Icons.Default.Refresh,
                contentDescription = "Favorito",
                tint = MaterialTheme.colorScheme.primary
            )
        }

        // Floating Action Button
        FloatingActionButton(
            onClick = { lastClicked = "FAB" },
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.secondary
        ) {
            Icon(Icons.Default.Add, contentDescription = "Agregar")
        }

        // Toggle button
        IconToggleButton(
            checked = isChecked,
            onCheckedChange = {
                isChecked = it
                lastClicked = "Toggle button"
            }
        ) {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = "Toggle favorite",
                tint = if (isChecked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BotonesScreenPreview() {
    MaterialTheme {
        BotonesScreen()
    }
}
