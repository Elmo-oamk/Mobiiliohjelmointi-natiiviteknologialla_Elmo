package com.example.electricityprice

import android.R.attr.text
import android.R.attr.value
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.electricityprice.ui.theme.ElectricityPriceTheme
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.material3.OutlinedTextField
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.material3.Slider
import kotlin.math.roundToInt
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Checkbox
import androidx.compose.ui.Alignment
import androidx.compose.material3.Surface
import androidx.compose.material3.MaterialTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ElectricityPriceTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CostOfElectricity(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun CostOfElectricity(modifier: Modifier = Modifier) {
    var consumption by remember { mutableStateOf("") }
    var price by remember { mutableStateOf(0f) }
    var lowVat by remember { mutableStateOf(false) }
    val vatPercent = if (lowVat) 10 else 24
    val roundedPrice = (price * 100).roundToInt() / 100.0
    val consumptionNumber = consumption.toDoubleOrNull() ?: 0.0
    val cost = consumptionNumber * roundedPrice
    val payment = cost + cost * vatPercent / 100
    Column(modifier = modifier.padding(8.dp)) {
        Text(text = "Cost of electricity")
        OutlinedTextField(
            value = consumption,
            onValueChange = { consumption = it },
            label = { Text("Consumption in kWh") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Text(text = "Price/kWh $roundedPrice")
        Slider(
            value = price,
            onValueChange = { price = it },
            valueRange = 0f..1f,
            steps = 99
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = lowVat,
                onCheckedChange = { lowVat = it }
            )
            Text(text = "VAT 10%")
        }
        Surface(
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text(
                text = "${payment.roundToInt()}€",
                color = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ElectricityPriceTheme {
        CostOfElectricity()
    }
}