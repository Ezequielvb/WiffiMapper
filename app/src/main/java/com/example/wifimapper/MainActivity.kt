package com.example.wifimapper

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wifimapper.ui.quickscan.components.QuickScanScreen
import com.example.wifimapper.ui.theme.WifiMapperTheme
import com.example.wifimapper.util.PermissionManager
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val permissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ){ permissions ->
    if (permissions.any { !it.value }) {  // Si ALGUNO es false
        Toast.makeText(this, "Se necesitan todos los permisos", Toast.LENGTH_SHORT).show()
    }
}

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Pedir permisos si no los tiene
        if (!PermissionManager.hasPermissions(this)) {
            permissionLauncher.launch(PermissionManager.REQUIRED_PERMISSIONS)
        }

        enableEdgeToEdge()
        setContent {
            WifiMapperTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    QuickScanScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}