package com.example.mobilebankingapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Error
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mobilebankingapp.ui.theme.ErrorRed
import com.example.mobilebankingapp.ui.theme.SuccessGreen

@Composable
fun ResultScreen(
    isSuccess: Boolean,
    recipientName: String,
    amount: String,
    onBackToDashboard: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Icon
        Icon(
            imageVector = if (isSuccess) Icons.Default.CheckCircle else Icons.Default.Error,
            contentDescription = if (isSuccess) "Success" else "Error",
            modifier = Modifier
                .size(100.dp)
                .clip(CircleShape),
            tint = if (isSuccess) SuccessGreen else ErrorRed
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Title
        Text(
            text = if (isSuccess) "Transfer Successful!" else "Transfer Failed",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = if (isSuccess) SuccessGreen else ErrorRed
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Description
        Text(
            text = if (isSuccess)
                "Your funds have been transferred successfully."
            else
                "Insufficient balance. Please check your account and try again.",
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
            textAlign = TextAlign.Center
        )

        if (isSuccess) {
            Spacer(modifier = Modifier.height(32.dp))

            // Transaction Details Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "Transaction Details",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

                    DetailItem(label = "Recipient", value = recipientName)
                    Spacer(modifier = Modifier.height(8.dp))

                    val formattedAmount = try {
                        val num = amount.toDouble()
                        "Rs. %,.2f".format(num)
                    } catch (_: NumberFormatException) {
                        "Rs. $amount"
                    }
                    DetailItem(label = "Amount", value = formattedAmount)
                    Spacer(modifier = Modifier.height(8.dp))
                    DetailItem(label = "Status", value = "Completed")
                    Spacer(modifier = Modifier.height(8.dp))
                    DetailItem(label = "Ref No.", value = "TXN${System.currentTimeMillis().toString().takeLast(8)}")
                }
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = onBackToDashboard,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text(
                text = "Back to Dashboard",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun DetailItem(label: String, value: String) {
    Column {
        Text(
            text = label,
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
        )
        Text(
            text = value,
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
