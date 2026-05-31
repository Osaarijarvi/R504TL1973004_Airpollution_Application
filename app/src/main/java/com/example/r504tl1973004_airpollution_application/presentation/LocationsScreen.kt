package com.example.r504tl1973004_airpollution_application.presentation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel


@Composable
fun LocationsScreenRoot(modifier: Modifier = Modifier) {
    val vm: LocationsViewModel = viewModel<LocationsViewModel>(factory = LocationsViewModel.createFactory())
}

