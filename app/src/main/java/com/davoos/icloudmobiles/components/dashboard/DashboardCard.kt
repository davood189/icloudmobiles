package com.davoos.icloudmobiles.components.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun DashboardCard(

    title: String,

    value: String

) {

    Card(
        modifier = Modifier.width(100.dp),

        shape = RoundedCornerShape(16.dp)
    ) {

        Column(
            modifier = Modifier.padding(12.dp),

            horizontalAlignment =
                Alignment.CenterHorizontally
        ) {

            Text(
                text = value,

                fontWeight = FontWeight.Bold
            )

            Text(text = title)
        }
    }
}