package fi.oamk.viewmodel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Spacer
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import fi.oamk.viewmodel.ui.theme.ViewModelTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            ViewModelTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BmiScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun BmiScreen(modifier: Modifier = Modifier) {
    // Gets the ViewModel that stores the user's input
    val bmiViewModel: BmiViewModel = viewModel()

    // Sets the blue color used in the application
    val blue = Color(0xFF2468C5)

    // Arranges the content vertically
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {

        // Application title
        Text(
            text = "BMI Calculator",
            style = MaterialTheme.typography.headlineMedium,
            color = blue
        )

        // Adds space between the title and the input field
        Spacer(modifier = Modifier.height(24.dp))

        // Input field for the user's height
        OutlinedTextField(
            value = bmiViewModel.height,
            onValueChange = { bmiViewModel.height = it },
            label = { Text("Height") },
            modifier = Modifier.fillMaxWidth(),

            // Sets the text and border colors of the input field
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = blue,
                focusedBorderColor = blue,
                focusedLabelColor = blue,
                unfocusedTextColor = Color.Black,
                unfocusedBorderColor = Color.Black,
                unfocusedLabelColor = Color.Black
            )
        )

        // Input field for the user's weight
        OutlinedTextField(
            value = bmiViewModel.weight,
            onValueChange = { bmiViewModel.weight = it },
            label = { Text("Weight") },
            modifier = Modifier.fillMaxWidth(),

            // Sets the text and border colors of the input field
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = blue,
                focusedBorderColor = blue,
                focusedLabelColor = blue,
                unfocusedTextColor = Color.Black,
                unfocusedBorderColor = Color.Black,
                unfocusedLabelColor = Color.Black
            )
        )

        // Adds space between the input fields and the result
        Spacer(modifier = Modifier.height(24.dp))

        // Displays the BMI result with one decimal place
        Text(
            text = "Your bmi is ${"%.1f".format(java.util.Locale.US, bmiViewModel.bmi)}",
            modifier = Modifier.fillMaxSize(),
            textAlign = TextAlign.Start
        )
    }
}