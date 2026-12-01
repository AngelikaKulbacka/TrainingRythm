package com.example.trainingrythm.ui.importdata

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.trainingrythm.data.remote.HevyApi
import com.example.trainingrythm.data.remote.toWorkout
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ImportViewModel(
    private val hevyApi: HevyApi
) : ViewModel() {
    private val _state = MutableStateFlow<ImportUiState>(ImportUiState.Idle)
    val state: StateFlow<ImportUiState> = _state.asStateFlow()

    fun syncHevy() {
        if (_state.value is ImportUiState.Loading) return
        _state.value = ImportUiState.Loading

        viewModelScope.launch {
            _state.value = try {
                val workouts = hevyApi.getAllWorkouts()
                    .map { it.toWorkout() }
                    .sortedByDescending { it.startTime }
                ImportUiState.Success(workouts)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                ImportUiState.Error(e.message ?: "Unknown error")
            }
        }
    }
}