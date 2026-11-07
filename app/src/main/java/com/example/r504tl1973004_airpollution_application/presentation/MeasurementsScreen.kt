package com.example.r504tl1973004_airpollution_application.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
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
fun MeasurementsScreenRoot(modifier: Modifier = Modifier, onNavigateBack: () -> Unit) {
    val vm = viewModel<MeasurementsViewModel>(factory = MeasurementsViewModel.createFactory())
    val modelProducer = vm.modelProducer

    val state by vm.state.collectAsStateWithLifecycle()
    //val locationId by vm.locationId.collectAsStateWithLifecycle()

   MeasurementsScreen(state = state, modelProducer = modelProducer, onNavigateBack = onNavigateBack,
       onToggleDatePicker = {
           vm.toggleDatePicker()
   }, onSelectedDay = {
       vm.setDatePickerDate(it)
   }, onGetPollutionMeasurements = {
       vm.getPollutionMeasurements()
       vm.toggleDatePicker()
   })
}

@Composable
fun MeasurementsScreen(modifier: Modifier = Modifier,
                       state: MeasurementsState,
                       onNavigateBack: () -> Unit,
                       modelProducer: CartesianChartModelProducer,
                       onToggleDatePicker: () -> Unit,
                       onSelectedDay: (Long?) -> Unit,
                       onGetPollutionMeasurements: () -> Unit
) {
    val dateLabel = remember(state.datePickerDate) {
        val date = java.time.Instant.ofEpochMilli(state.datePickerDate ?: System.currentTimeMillis())
            .atZone(java.time.ZoneOffset.UTC)
            .toLocalDate()

        val locale = java.util.Locale.getDefault()
        val monthName = date.month.getDisplayName(java.time.format.TextStyle.FULL, locale)

        "${date.dayOfMonth} $monthName ${date.year}"
        }

    Scaffold(bottomBar = {
        BottomAppBar() {
            TextButton(onClick = {
                onToggleDatePicker()
            }) {
                Icon(Icons.Default.DateRange, contentDescription = "datelabel")
                Spacer(Modifier.width(8.dp))
                Text(text = dateLabel)
            }

            TextButton(onClick = {
                onNavigateBack()
            }) {
                Icon(Icons.Default.ArrowBackIosNew, contentDescription = "Back")
                Spacer(Modifier.width(8.dp))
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
        if(state.showDatePicker) {
            CalendarView(initialDate = state.datePickerDate,
                onSetSelectedDay = onSelectedDay,
                onToggleDatePicker= onToggleDatePicker,
                onGetPollutionMeasurements = onGetPollutionMeasurements)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalendarView(initialDate: Long?,
                 onSetSelectedDay: (Long?) -> Unit,
                 onToggleDatePicker: () -> Unit,
                 onGetPollutionMeasurements : () -> Unit
) {
    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = initialDate
    )
    LaunchedEffect(datePickerState.selectedDateMillis) {
        if(datePickerState.selectedDateMillis != null) {
            onSetSelectedDay(datePickerState.selectedDateMillis)
        }
    }

    DatePickerDialog(onDismissRequest = {
        onToggleDatePicker()
    }, confirmButton = {
        TextButton(onClick = {
            onGetPollutionMeasurements()
        }) {
            Text("OK")
        }
    }) {
        DatePicker(state = datePickerState, showModeToggle = false)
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