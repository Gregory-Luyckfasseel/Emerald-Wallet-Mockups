package com.prog7313.emeraldwallet.mockups

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.prog7313.emeraldwallet.ui.theme.Background
import com.prog7313.emeraldwallet.ui.theme.Emerald

@Composable
fun AddGoalMockup(onBack: () -> Unit = {}) {
    var name by remember { mutableStateOf("") }
    var targetAmount by remember { mutableStateOf("") }
    var initialAmount by remember { mutableStateOf("") }

    Scaffold(
        topBar = { TopNavBar("Add Goal") }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Background)
                .padding(innerPadding)
                .padding(16.dp)
        ) {

            Text(
                "Add New Goal",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Goal Name") },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("e.g. New Car") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = targetAmount,
                onValueChange = { targetAmount = it },
                label = { Text("Target Amount (R)") },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("0.00") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = initialAmount,
                onValueChange = { initialAmount = it },
                label = { Text("Initial Amount Saved (R)") },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("0.00") }
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = onBack,
                colors = ButtonDefaults.buttonColors(containerColor = Emerald),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save Goal")
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Cancel")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AddGoalPreview() {
    AddGoalMockup()
}
