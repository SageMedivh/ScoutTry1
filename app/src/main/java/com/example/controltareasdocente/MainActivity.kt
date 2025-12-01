package com.example.controltareasdocente

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import dagger.hilt.android.AndroidEntryPoint
import com.example.controltareasdocente.presentation.navigation.AppNavHost
import com.example.controltareasdocente.presentation.navigation.AppNavigator
import com.example.controltareasdocente.presentation.common.theme.ControlTareasDocenteTheme
import com.example.controltareasdocente.presentation.auth.AuthViewModel

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val authViewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ControlTareasDocenteTheme {
                val currentUser by authViewModel.currentUser.collectAsState(initial = null)
                Surface {
                    AppNavHost(
                        appNavigator = AppNavigator,
                        authViewModel = authViewModel,
                        currentUser = currentUser
                    )
                }
            }
        }
    }
}
