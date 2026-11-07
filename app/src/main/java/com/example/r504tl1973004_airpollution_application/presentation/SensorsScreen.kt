package com.example.r504tl1973004_airpollution_application.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.r504tl1973004_airpollution_application.domain.Sensor
import kotlin.Int
import kotlin.Unit


@Composable
fun SensorsScreenRoot(modifier: Modifier = Modifier,
                      onNavigate: (Int) -> Unit,
                      onNavigateBack: () -> Unit) {
    val vm: SensorsViewModel = viewModel<SensorsViewModel>(factory = SensorsViewModel.createFactory())
    val sensorsState by vm.sensorsState.collectAsStateWithLifecycle()

    SensorsScreen(state = sensorsState, onNavigate = onNavigate, onNavigateBack = onNavigateBack )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SensorsScreen(
    modifier: Modifier = Modifier,
    state: SensorsState,
    onNavigate: (Int) -> Unit,
    onNavigateBack: () -> Unit
) {

    Scaffold(topBar = {
        TopAppBar(title = {
            Text(stringResource(com.example.r504tl1973004_airpollution_application.R.string.sensor))
        })
    }, bottomBar = {
        BottomAppBar() {
            TextButton(onClick = {
                onNavigateBack()
            }) {
                Icon(Icons.Default.ArrowBackIosNew, contentDescription = "Back")
                Spacer(Modifier.width(8.dp))
            }
        }
    }) { innerPadding ->

        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding),

            contentAlignment = Alignment.Center
        ) {
            when {

                state.loading -> CircularProgressIndicator()

                state.err != null -> Text(state.err)

                else -> SensorsList(sensors = state.items, onNavigate = onNavigate)
            }

        }
    }
}



@Composable
fun SensorsList(
    modifier: Modifier = Modifier,
    sensors: List<Sensor>,
    onNavigate: (Int) -> Unit) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 16.dp)
    ) {
        items(items = sensors) {airpollutionSensor ->
            SensorsListItem(sensor = airpollutionSensor, onNavigate = onNavigate)
        }
    }
}


@Composable
fun SensorsListItem(
    modifier: Modifier = Modifier,
    sensor: Sensor,
    onNavigate: (Int) -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable {
                onNavigate(sensor.sensors_id)
            },
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.size(40.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Cloud,
                    contentDescription = null,
                    modifier = Modifier.padding(8.dp),
                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = stringResource(com.example.r504tl1973004_airpollution_application.R.string.sensor),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary
                )
                Text(
                    text = "${sensor.name}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}


