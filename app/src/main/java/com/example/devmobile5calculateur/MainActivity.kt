package com.example.devmobile5calculateur

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.devmobile5calculateur.ui.theme.DevMobile5CalculateurTheme
import java.util.Calendar

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DevMobile5CalculateurTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AgeCalculatorScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

fun calculateAge(birthYear: Int, currentYear: Int): Int {
    return currentYear - birthYear
}

@Composable
fun YearInputField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange, // Utilisation de 'it' à l'appel
        label = { Text(label) },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = modifier.fillMaxWidth(),
        singleLine = true
    )
}

@Composable
fun ActionButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier.fillMaxWidth()
    ) {
        Text(text = text)
    }
}

@Composable
fun DisplayArea(
    message: String,
    isError: Boolean,
    modifier: Modifier = Modifier
) {
    if (message.isNotEmpty()) {
        Text(
            text = message,
            color = if (isError) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = modifier.padding(vertical = 16.dp)
        )
    }
}


@Composable
fun AgeCalculatorScreen(modifier: Modifier = Modifier) {
    // États "hissés" pour être gérés par ce parent
    var birthYearInput by remember { mutableStateOf("") }
    var resultMessage by remember { mutableStateOf("") }
    var isError by remember { mutableStateOf(false) }

    val currentYear = Calendar.getInstance().get(Calendar.YEAR)

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Calculateur d'Âge Exact",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 32.dp)
        )


        YearInputField(
            label = "Votre année de naissance",
            value = birthYearInput,
            onValueChange = { birthYearInput = it }
        )

        Spacer(modifier = Modifier.height(16.dp))

        ActionButton(
            text = "Calculer l'âge",
            onClick = {
                val year = birthYearInput.toIntOrNull()


                when {
                    year == null -> {
                        resultMessage = "Veuillez entrer une année valide."
                        isError = true
                    }
                    year > currentYear -> {
                        resultMessage = "Erreur : Veuillez entrer une année valide $year, est dans le futur !"
                        isError = true
                    }
                    else -> {
                        val age = calculateAge(year, currentYear)
                        resultMessage = "Vous avez $age ans. L'age pour se marier "
                        isError = false
                    }
                }
            }
        )

        DisplayArea(
            message = resultMessage,
            isError = isError
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AgeCalculatorPreview() {
    DevMobile5CalculateurTheme {
        AgeCalculatorScreen()
    }
}
