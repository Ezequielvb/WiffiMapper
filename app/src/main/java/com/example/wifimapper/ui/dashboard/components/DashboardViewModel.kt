package com.example.wifimapper.ui.dashboard.components

import androidx.lifecycle.ViewModel
import com.example.wifimapper.data.service.WifiService
import com.example.wifimapper.domain.model.Project
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val wifiService: WifiService
): ViewModel(){
    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()
}

data class DashboardUiState(
    val projects: List<Project> = emptyList(),
    val isLoading: Boolean = false
)