package com.example.trainingrythm

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.trainingrythm.data.ProfileRepository
import com.example.trainingrythm.data.remote.HevyApi
import com.example.trainingrythm.ui.importdata.ImportScreen
import com.example.trainingrythm.ui.importdata.ImportViewModel
import com.example.trainingrythm.ui.navigation.BottomBar
import com.example.trainingrythm.ui.navigation.Tab
import com.example.trainingrythm.ui.profile.ProfileViewModel
import com.example.trainingrythm.ui.profile.YouScreen
import com.example.trainingrythm.ui.screens.PlaceholderScreen
import com.example.trainingrythm.ui.theme.TrainingRythmTheme
import kotlinx.coroutines.flow.first

@Composable
fun App(
    hevyApi: HevyApi,
    profileRepository: ProfileRepository
    ) {
    TrainingRythmTheme {
        var selectedTab by rememberSaveable { mutableStateOf(Tab.TODAY) }

        LaunchedEffect(Unit) {
            if (profileRepository.profile.first() == null) {
                selectedTab = Tab.YOU
            }
        }

        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            bottomBar = {
                BottomBar(
                    selectedTab = selectedTab,
                    onTabSelected = { selectedTab = it }
                )
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp)
            ) {
                when (selectedTab) {
                    Tab.TODAY -> PlaceholderScreen("Today")
                    Tab.PROGRESS -> PlaceholderScreen("Progress")
                    Tab.IMPORT -> ImportScreen(
                        viewModel = viewModel { ImportViewModel(hevyApi) }
                    )
                    Tab.YOU -> YouScreen(
                        viewModel = viewModel { ProfileViewModel(profileRepository) },
                        onSaved = {
                            selectedTab = Tab.TODAY
                        }
                    )
                }
            }
        }
    }
}