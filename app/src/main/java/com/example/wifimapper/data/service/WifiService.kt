package com.example.wifimapper.data.service

import android.content.Context
import android.net.ConnectivityManager
import android.net.wifi.WifiManager
import androidx.compose.ui.graphics.Color
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

import com.example.wifimapper.util.Constants.SIGNAL_GOOD
import com.example.wifimapper.util.Constants.SIGNAL_EXCELLENT
import com.example.wifimapper.util.Constants.SIGNAL_WEAK
import com.example.wifimapper.util.Constants.WIFI_SCAN_INTERVAL_MS

@Singleton
class WifiService @Inject constructor(
    @ApplicationContext private val context: Context
){
    private val wifiManager = context.getSystemService(WifiManager::class.java)

    // StateFlow que emite la señal actual en dBm
    private val _signalStrength = MutableStateFlow(-100)
    val signalStrength: StateFlow<Int> = _signalStrength.asStateFlow()

    // StateFlow para el nombre de la red conectada
    private val _connectedNetwork = MutableStateFlow<String?>(null)
    val connectedNetwork: StateFlow<String?> = _connectedNetwork.asStateFlow()

    //Job para el escaneo continuo
    private var scanJob: Job? = null

    fun startMonitoring(intervalMs: Long = WIFI_SCAN_INTERVAL_MS){
        scanJob?.cancel()

        scanJob = CoroutineScope(Dispatchers.IO).launch {
            while (scanJob?.isActive == true){
                updateSignalStrength()
                delay(intervalMs)
            }
        }
    }

    fun stopMonitoring(){
        scanJob?.cancel()
        scanJob = null
    }

    suspend fun getCurrentSignal(): Int {
        return withContext(Dispatchers.IO) {
            updateSignalStrength()
            _signalStrength.value
        }
    }

    private fun updateSignalStrength(){
        if(!wifiManager.isWifiEnabled){
            _signalStrength.value = -100
            _connectedNetwork.value = null
            return
        }

        //Aqui se obtiene la info de la conexion actual
        val wifiInfo = wifiManager.connectionInfo

        // la intensidad de la señal en dBm es el RSSI (valores tipicos son de: -30 a -100, siendo -100 sin señal)
        val rssi = wifiInfo.rssi
        _signalStrength.value = rssi

        // Obtener nombre de la red (SSID)
        val ssid = wifiInfo.ssid
        _connectedNetwork.value = ssid.ifEmpty { null }
    }

    fun signalToPercentage(dBm: Int): Int{
        return  when {
            dBm >= SIGNAL_EXCELLENT -> 100
            dBm <= SIGNAL_WEAK -> 0
            else -> 2*(dBm + 100)
        }
    }

    fun getSignalQuality(dBm: Int): SignalQuality {
        return when {
            dBm >= SIGNAL_EXCELLENT -> SignalQuality.EXCELLENT
            dBm >= SIGNAL_GOOD -> SignalQuality.GOOD
            dBm >= SIGNAL_WEAK -> SignalQuality.FAIR
            else -> SignalQuality.WEAK
        }
    }

    enum class SignalQuality(val color: Color, val label: String) {
        EXCELLENT(Color(0xFF4CAF50), "Excelente"),  // Verde
        GOOD(Color(0xFFFFC107), "Buena"),          // Amarillo
        FAIR(Color(0xFFFF9800), "Regular"),        // Naranja
        WEAK(Color(0xFFF44336), "Débil")           // Rojo
    }
}