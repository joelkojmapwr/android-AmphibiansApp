package com.joelkojma.amphibians.ui.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import com.joelkojma.amphibians.model.Amphibian
import com.joelkojma.amphibians.ui.composables.AmphibianCard

@Composable
fun HomeScreen(
    amphibiansUiState: AmphibianUiState,
    modifier: Modifier = Modifier
) {
    when (amphibiansUiState) {
        is AmphibianUiState.Loading -> Text(text = "loading")
        is AmphibianUiState.Success -> AmphibiansLazyColumn(
            amphibians = amphibiansUiState.amphibians,
            modifier = modifier.fillMaxSize()
        )

        is AmphibianUiState.Error -> Text(text = "error")
    }
}

@Composable
fun AmphibiansLazyColumn(amphibians: List<Amphibian>, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier) {
        items(items = amphibians, key = { amphibian -> amphibian.name }) { amphibian ->
            AmphibianCard(amphibian = amphibian,
                modifier = Modifier.padding(16.dp))
        }
    }

}