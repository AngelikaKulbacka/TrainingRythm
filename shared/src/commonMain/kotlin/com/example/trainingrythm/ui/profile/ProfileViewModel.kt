package com.example.trainingrythm.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.trainingrythm.data.ProfileRepository
import com.example.trainingrythm.model.Sex
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProfileViewModel(
    private val repository: ProfileRepository
) : ViewModel() {
    private val _form = MutableStateFlow(ProfileForm())
    val form: StateFlow<ProfileForm> = _form.asStateFlow()

    init {
        viewModelScope.launch {
            repository.profile.first()?.let { _form.value = ProfileForm.from(it) }
        }
    }

    fun onAgeChange(value: String) = _form.update { it.copy(age = value, error = null) }
    fun onSexChange(value: Sex) = _form.update { it.copy(sex = value, error = null) }
    fun onHeightChange(value: String) = _form.update { it.copy(heightCm = value, error = null) }
    fun onWeightChange(value: String) = _form.update { it.copy(weightKg = value, error = null) }
    fun onTargetWeightChange(value: String) = _form.update { it.copy(targetWeightKg = value, error = null) }

    fun save(onSaved: () -> Unit) {
        val profile = _form.value.toProfileOrNull()
        if (profile == null) {
            _form.update { it.copy(error = "Please check age, height and weight") }
            return
        }
        viewModelScope.launch {
            repository.save(profile)
            onSaved()
        }
    }
}