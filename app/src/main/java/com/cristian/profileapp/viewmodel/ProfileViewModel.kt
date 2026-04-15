package com.cristian.profileapp.viewmodel

import androidx.lifecycle.ViewModel
import com.cristian.profileapp.model.StudentProfile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ProfileViewModel : ViewModel() {

    private val _profile = MutableStateFlow(
        StudentProfile(
            fullName = "Cristian Galeano",
            academicProgram = "Ingeniería de Software",
            semester = "5° Semestre",
            description = "Estudiante de 5° semestre que aspira a progresar en nuevas tecnologías, apasionado por la programación y siempre buscando aprender algo nuevo.",
            age = 26,
            city = "Cajicá",
            email = "Cristianagaleanop@ucundinamarca.edu.co",
            hobbies = listOf("Ver Stand-up Comedy", "Hacer Stand-up Comedy", "Programar", "Leer"),
            pastimes = listOf("Ver series de comedia", "Explorar nuevas tecnologías", "Escuchar podcasts de tech"),
            sports = listOf("Fútbol"),
            interests = listOf("Programación", "Bases de Datos", "Nuevas Tecnologías", "Desarrollo Móvil")
        )
    )
    val profile: StateFlow<StudentProfile> = _profile.asStateFlow()

    // UI state for expandable sections
    private val _showPersonalInfo = MutableStateFlow(true)
    val showPersonalInfo: StateFlow<Boolean> = _showPersonalInfo.asStateFlow()

    private val _showHobbies = MutableStateFlow(false)
    val showHobbies: StateFlow<Boolean> = _showHobbies.asStateFlow()

    private val _showPastimes = MutableStateFlow(false)
    val showPastimes: StateFlow<Boolean> = _showPastimes.asStateFlow()

    private val _showSports = MutableStateFlow(false)
    val showSports: StateFlow<Boolean> = _showSports.asStateFlow()

    private val _showInterests = MutableStateFlow(false)
    val showInterests: StateFlow<Boolean> = _showInterests.asStateFlow()

    fun togglePersonalInfo() {
        _showPersonalInfo.value = !_showPersonalInfo.value
    }

    fun toggleHobbies() {
        _showHobbies.value = !_showHobbies.value
    }

    fun togglePastimes() {
        _showPastimes.value = !_showPastimes.value
    }

    fun toggleSports() {
        _showSports.value = !_showSports.value
    }

    fun toggleInterests() {
        _showInterests.value = !_showInterests.value
    }
}