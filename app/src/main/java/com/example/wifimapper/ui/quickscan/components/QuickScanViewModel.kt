package com.example.wifimapper.ui.quickscan.components

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wifimapper.data.service.WifiService.SignalQuality
import com.example.wifimapper.data.service.WifiService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class QuickScanViewModel @Inject constructor(
    private val wifiService: WifiService
): ViewModel(){

    private val _uiState = MutableStateFlow(QuickScanUiState())
    val uiState: StateFlow<QuickScanUiState> = _uiState.asStateFlow()

    //Funcion al presionar el boton
    fun scanWifi(){
        _uiState.value = _uiState.value.copy(isScanning = true)
        viewModelScope.launch {
            //Obtener la señal actual
            val signal = wifiService.getCurrentSignal()
            val quality = wifiService.getSignalQuality(signal)
            val percentage = wifiService.signalToPercentage(signal)

            //Actualizar el estado

            _uiState.value = QuickScanUiState(
                signalStrength = signal,
                signalQuality = quality,
                percentage = percentage,
                isScanning = false
            )
        }
    }

    override fun onCleared() {
        super.onCleared()
        wifiService.stopMonitoring()
    }


}

// Estado de la pantalla
data class QuickScanUiState(
    val signalStrength: Int = -100,
    val signalQuality: SignalQuality = SignalQuality.WEAK,
    val percentage: Int = 0,
    val isScanning: Boolean = false
)