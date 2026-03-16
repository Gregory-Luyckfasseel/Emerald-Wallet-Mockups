package com.prog7313.emeraldwallet.mockups

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.prog7313.emeraldwallet.ui.theme.Background
import com.prog7313.emeraldwallet.ui.theme.Emerald

@Composable
fun GoalsMockup() {
    var editingGoal by remember { mutableStateOf<String?>(null) }
    var isAddingNewGoal by remember { mutableStateOf(false) }

    if (editingGoal != null) {
        EditGoalMockup(
            goalName = editingGoal!!,
            onBack = { editingGoal = null }
        )
    } else if (isAddingNewGoal) {
        // Reuse EditGoalMockup as a "New Goal" screen for now
        EditGoalMockup(
            goalName = "",
            onBack = { isAddingNewGoal = false }
        )
    } else {
        Scaffold(
            topBar = {
                TopNavBar(
                    title = "Savings Goals",
                    actions = {
                        IconButton(onClick = { isAddingNewGoal = true }) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = "Add Goal",
                                tint = Color.White
                            )
                        }
                    }
                )
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Background)
                    .padding(innerPadding)
                    .padding(16.dp)
            ) {

                Text(
                    "Savings Goals",
                    style = MaterialTheme.typography.headlineMedium
                )

                Spacer(modifier = Modifier.height(20.dp))

                GoalCard("New Laptop", 0.66f) {
                    editingGoal = "New Laptop"
                }
                GoalCard("Vacation Fund", 0.60f) {
                    editingGoal = "Vacation Fund"
                }
                GoalCard("Emergency Fund", 0.40f) {
                    editingGoal = "Emergency Fund"
                }
            }
        }
    }
}

@Composable
fun GoalCard(name: String, progress: Float, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(name, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { progress },
                color = Emerald,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text("${(progress * 100).toInt()}% saved")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GoalsPreview() {
    GoalsMockup()
}
