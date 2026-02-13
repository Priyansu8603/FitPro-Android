package com.example.fitpro.ui.cart

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.fitpro.ui.components.TopBar

@Composable
fun CheckoutScreen(
    onConfirmOrder: () -> Unit = {},
    onBackClick: () -> Unit
) {
    var selectedDeliveryType by remember { mutableStateOf("delivery") }
    var address by remember { mutableStateOf("") }
    var pharmacyName by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopBar("Checkout") {
                onBackClick()
            }
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {

        Text(
            "Delivery Type",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .selectable(
                    selected = selectedDeliveryType == "delivery",
                    onClick = { selectedDeliveryType = "delivery" }
                )
                .padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = selectedDeliveryType == "delivery",
                onClick = { selectedDeliveryType = "delivery" }
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Home Delivery")
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .selectable(
                    selected = selectedDeliveryType == "pickup",
                    onClick = { selectedDeliveryType = "pickup" }
                )
                .padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = selectedDeliveryType == "pickup",
                onClick = { selectedDeliveryType = "pickup" }
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Store Pickup")
        }

            Spacer(modifier = Modifier.height(24.dp))

        // Address or Pharmacy Selection
        if (selectedDeliveryType == "delivery") {
            Text(
                "Delivery Address",
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = address,
                onValueChange = { address = it },
                label = { Text("Enter delivery address") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )
        } else {
            Text(
                "Pickup Pharmacy",
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = pharmacyName,
                onValueChange = { pharmacyName = it },
                label = { Text("Select pharmacy") },
                modifier = Modifier.fillMaxWidth()
            )
        }

            Spacer(modifier = Modifier.height(24.dp))

        // Order Summary
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text("Order Summary", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Items Total:")
                    Text("₹150.00")
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Delivery:")
                    Text("₹40.00")
                }

                    Divider(modifier = Modifier.padding(vertical = 8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Total:", style = MaterialTheme.typography.titleMedium)
                    Text("₹190.00", style = MaterialTheme.typography.titleMedium)
                }
            }
        }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    val addressOrPharmacy =
                        if (selectedDeliveryType == "delivery") address else pharmacyName
                    onConfirmOrder()
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = if (selectedDeliveryType == "delivery")
                    address.isNotBlank()
                else
                    pharmacyName.isNotBlank()
            ) {
                Text("Confirm Order")
            }
        }
    }
}