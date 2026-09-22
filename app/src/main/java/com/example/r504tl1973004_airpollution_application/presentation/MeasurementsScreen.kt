package com.example.r504tl1973004_airpollution_application.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.patrykandpatrick.vico.compose.cartesian.CartesianChartHost
import com.patrykandpatrick.vico.compose.cartesian.axis.HorizontalAxis
import com.patrykandpatrick.vico.compose.cartesian.axis.VerticalAxis
import com.patrykandpatrick.vico.compose.cartesian.data.CartesianChartModelProducer
import com.patrykandpatrick.vico.compose.cartesian.data.CartesianValueFormatter
import com.patrykandpatrick.vico.compose.cartesian.layer.rememberColumnCartesianLayer
import com.patrykandpatrick.vico.compose.cartesian.rememberCartesianChart

@Composable
fun MeasurementsScreenRoot(modifier: Modifier = Modifier) {
    val vm = viewModel<MeasurementsViewModel>(factory = MeasurementsViewModel.createFactory())
    val modelProducer = vm.modelProducer

    val state by vm.state.collectAsStateWithLifecycle()
    //val locationId by vm.locationId.collectAsStateWithLifecycle()

   MeasurementsScreen(state = state, modelProducer = modelProducer)
}

@Composable
fun MeasurementsScreen(modifier: Modifier = Modifier,
                       state: MeasurementsState,
                       modelProducer: CartesianChartModelProducer
) {
    Scaffold(bottomBar = {
        BottomAppBar() {
            TextButton(onClick = {}) {

            }
        }
    }) {paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            when {
                state.loading -> CircularProgressIndicator()
                state.err != null -> Text(state.err)
                else -> MeasurementsGraph(modelProducer = modelProducer)

            }
        }
    }
}

@Composable
fun MeasurementsGraph(modifier: Modifier = Modifier,
                      modelProducer: CartesianChartModelProducer
) {
    CartesianChartHost(
        chart = rememberCartesianChart(
            rememberColumnCartesianLayer(),
            // left y axel
            startAxis = VerticalAxis.rememberStart(),
            // x axel
            bottomAxis = HorizontalAxis.rememberBottom(
                valueFormatter = CartesianValueFormatter { _, value, _ ->
                    val index = value.toInt()
                    "${index + 1}"
                }
            ),
        ),
        modelProducer = modelProducer,
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    )

}
