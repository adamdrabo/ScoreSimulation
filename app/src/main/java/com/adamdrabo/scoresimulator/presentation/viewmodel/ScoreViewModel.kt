package com.adamdrabo.scoresimulator.presentation.viewmodel

import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class ScoreViewModel: ViewModel() {
    var score = mutableIntStateOf(0)
        private set

    var status = mutableStateOf("Initialisation...")
        private set

    fun incrementScore() {
        score.intValue++
    }

    fun loadData() {
        viewModelScope.launch {
            delay(5000)
            status.value = "Données prêtes"
        }
    }
}