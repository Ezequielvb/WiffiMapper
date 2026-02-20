package com.example.wifimapper.domain.model

data class SignalPoint(
    val x: Float,           // Coordenada X donde tocaste en el canvas
    val y: Float,           // Coordenada Y donde tocaste en el canvas
    val signalDbm: Int,     // Intensidad de señal en ese punto (ej: -65)
    val timestamp: Long,    // Cuándo se tomó la medición
    val ssid: String?       // Nombre de la red WiFi
)