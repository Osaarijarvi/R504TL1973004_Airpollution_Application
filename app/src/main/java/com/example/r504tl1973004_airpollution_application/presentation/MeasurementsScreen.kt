package com.example.r504tl1973004_airpollution_application.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun MeasurementsScreenRoot(modifier: Modifier = Modifier) {
    val vm = viewModel<MeasurementsViewModel>(factory = MeasurementsViewModel.createFactory())
    val state by vm.state.collectAsStateWithLifecycle()
    val locationId by vm.locationId.collectAsStateWithLifecycle()

   MeasurementsScreen(state = state)
}

@Composable
fun MeasurementsScreen(modifier: Modifier = Modifier, state: MeasurementsState) {
    Scaffold() {paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            when {
                state.loading -> CircularProgressIndicator()
                state.err != null -> Text(state.err)
                else -> MeasurementsGraph()

            }
        }
    }
}

@Composable
fun MeasurementsGraph(modifier: Modifier = Modifier) {
    Text("Vico Chart tähän")

}
