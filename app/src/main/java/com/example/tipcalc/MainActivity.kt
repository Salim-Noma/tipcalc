package com.example.tipcalc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TipCalcLayout()
        }
    }
}

@Composable
fun TipCalcLayout() {
    var billInput by remember { mutableStateOf("") }
    var customTipInput by remember { mutableStateOf("") }

    val tipAmount = customTipInput.toDoubleOrNull() ?: 0.0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(40.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(text = "Calculate Tip")

        Spacer(modifier = Modifier.height(16.dp))

        EditNumberField(
            value = billInput,
            onValueChange = { billInput = it },
            label = "Bill Amount",
            imeAction = ImeAction.Next
        )

        EditNumberField(
            value = customTipInput,
            onValueChange = { customTipInput = it },
            label = "Custom Tip Amount",
            imeAction = ImeAction.Done
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(text = "Tip Amount: $${tipAmount}")
    }
}

@Composable
fun EditNumberField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    imeAction: ImeAction
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Number,
            imeAction = imeAction
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp)
    )
}
