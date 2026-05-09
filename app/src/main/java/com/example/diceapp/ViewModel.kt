package com.example.diceapp

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class DiceViewModel : ViewModel() {
    private val _diceNumber = MutableStateFlow(1)
    val diceNumber: StateFlow<Int> = _diceNumber.asStateFlow()

    // Business Logic ngacak angka ada di sini
    fun rollDice() {
        _diceNumber.value = (1..6).random()
    }
}