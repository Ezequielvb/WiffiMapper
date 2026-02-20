package com.example.wifimapper.ui.quickscan.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel


@Composable
fun QuickScanScreen(
    viewModel: QuickScanViewModel = hiltViewModel(),
    modifier: Modifier
){

    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        //Titulo
        Text(
            text = "Escaneo Wifi",
            fontWeight = FontWeight.Bold,
        )
        //Señal
        Text(
            text = "${uiState.signalStrength} dBm",
            fontWeight = FontWeight.Bold
        )
        //Calidad
        Text(
            text = "${uiState.signalQuality}",
            fontWeight = FontWeight.Bold,
            color = uiState.signalQuality.color
        )
        //Porcentaje de señal
        Text(
            text = "${uiState.percentage}%" ,
            fontWeight = FontWeight.Bold
        )

        //Boton de Escanear
        Button(
            onClick = { viewModel.scanWifi() },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text(
                text = "Escanear"
            )
        }
    }

}