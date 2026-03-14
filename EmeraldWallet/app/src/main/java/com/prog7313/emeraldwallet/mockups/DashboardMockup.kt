package com.prog7313.emeraldwallet.mockups

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.prog7313.emeraldwallet.R
import com.prog7313.emeraldwallet.ui.theme.Background
import com.prog7313.emeraldwallet.ui.theme.Emerald

@Composable
fun DashboardMockup() {
    Scaffold(
        topBar = { TopNavBar("Dashboard") }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Background)
                .padding(innerPadding)
                .padding(16.dp)
        ) {

            Row(verticalAlignment = Alignment.CenterVertically) {

                Image(
                    painter = painterResource(id = R.drawable.emerald_wallet_logo),
                    contentDescription = "Logo",
                    modifier = Modifier.size(40.dp)
                )

                Spacer(modifier = Modifier.width(10.dp))

                Text(
                    "Overview",
                    style = MaterialTheme.typography.headlineMedium
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Card(
                colors = CardDefaults.cardColors(containerColor = Emerald),
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(Modifier.padding(20.dp)) {

                    Text("Current Balance", color = Color.White)

                    Text(
                        "R 4,250.75",
                        style = MaterialTheme.typography.headlineLarge,
                        color = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(15.dp))

            Card {

                Column(Modifier.padding(16.dp)) {

                    Text("Monthly Budget")

                    Spacer(modifier = Modifier.height(8.dp))

                    LinearProgressIndicator(
                        progress = { 0.75f },
                        color = Emerald,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text("R3000 of R4000 used")
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                "Recent Transactions",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(10.dp))

            TransactionItem("Groceries", "-R45")
            TransactionItem("Coffee Shop", "-R20")
            TransactionItem("Fuel", "-R350")

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier.fillMaxWidth()
            ) {

                Button(colors = ButtonDefaults.buttonColors(Emerald), onClick = {}) {
                    Text("Add Expense")
                }

                OutlinedButton(onClick = {}) {
                    Text("Reports")
                }

                OutlinedButton(onClick = {}) {
                    Text("Goals")
                }
            }
        }
    }
}

@Composable
fun TransactionItem(name: String, amount: String) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Text(name)

            Text(amount, color = Color.Red)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardPreview() {
    DashboardMockup()
}
