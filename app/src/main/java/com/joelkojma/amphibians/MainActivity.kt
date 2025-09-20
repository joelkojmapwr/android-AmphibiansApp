package com.joelkojma.amphibians

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import com.joelkojma.amphibians.ui.screens.AmphibianViewModel
import com.joelkojma.amphibians.ui.screens.HomeScreen
import com.joelkojma.amphibians.ui.theme.AmphibiansTheme


import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.joelkojma.amphibians.ui.AmphibiaApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AmphibiansTheme {

                val viewModel: AmphibianViewModel = viewModel(factory = AmphibianViewModel.Factory)
                AmphibiaApp(
                    amphibiansUiState = viewModel.amphibiansUiState,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}
