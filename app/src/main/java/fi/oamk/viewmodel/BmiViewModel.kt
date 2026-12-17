package fi.oamk.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

// ViewModel handles the BMI calculation and user input
class BmiViewModel : ViewModel() {

    // Stores the user's weight
    var weight by mutableStateOf("")

    // Stores the user's height
    var height by mutableStateOf("")

    // Calculates the BMI value
    val bmi: Float get() {

        // Converts the input values into numbers
        val weightValue = weight.toFloatOrNull() ?: 0f
        val heightValue = height.toFloatOrNull() ?: 0f

        // Checks that the height is greater than zero
        if (heightValue <= 0f) {
            return 0f
        }

        // Calculates BMI using weight and height
        val bmi = weightValue / (heightValue * heightValue)

        // Returns the calculated BMI
        return bmi
    }
}