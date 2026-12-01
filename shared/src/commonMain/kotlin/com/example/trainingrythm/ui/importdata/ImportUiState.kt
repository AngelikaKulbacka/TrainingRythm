package com.example.trainingrythm.ui.importdata

import com.example.trainingrythm.model.Workout

sealed interface ImportUiState {
    data object Idle : ImportUiState
    data object Loading : ImportUiState
    data class Success(val workouts: List<Workout>) : ImportUiState
    data class Error(val message: String) : ImportUiState
}