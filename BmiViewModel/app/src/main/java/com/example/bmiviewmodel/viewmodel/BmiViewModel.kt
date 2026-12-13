package com.example.bmiviewmodel.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {

    // Jäsenmuuttujat (tilat) käyttäjän syötteille
    var heightInput by mutableStateOf("")
        private set
    var weightInput by mutableStateOf("")
        private set

    // Syötteet numeroiksi
    private val height: Float
        get() = heightInput.toFloatOrNull() ?: 0f
    private val weight: Float
        get() = weightInput.toFloatOrNull() ?: 0f

    // Tulos: get-property laskee bmi:n aina, kun sitä kysytään
    val bmi: Float
        get() = if (height > 0 && weight > 0) weight / (height * height) else 0f

    // Metodit, joilla UI päivittää syötteitä
    fun updateHeight(newValue: String) {
        heightInput = newValue.replace(',', '.')
    }

    fun updateWeight(newValue: String) {
        weightInput = newValue.replace(',', '.')
    }
}