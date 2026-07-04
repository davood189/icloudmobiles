package com.davoos.icloudmobiles.components.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AnalyticsHeaderCard(

    totalRevenue: String,

    pendingRepairs: String

) {

    Card(
        modifier = Modifier
            .fillMaxWidth(),

        shape = RoundedCornerShape(30.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        ),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(

                    brush = Brush.linearGradient(

                        colors = listOf(

                            Color(0xFF1FA2FF),

                            Color(0xFF12D8FA),

                            Color(0xFFA6FFCB)
                        )
                    )
                )
                .padding(
                    horizontal = 24.dp,
                    vertical = 30.dp
                )
        ) {

            Column(
                modifier = Modifier.fillMaxWidth(),

                horizontalAlignment =
                    Alignment.CenterHorizontally
            ) {

                // HEADING

                Text(
                    text = "TODAY'S BUSINESS",

                    color = Color.White,

                    fontSize = 28.sp,

                    fontWeight = FontWeight.ExtraBold,

                    textAlign = TextAlign.Center
                )

                Spacer(
                    modifier =
                        Modifier.height(14.dp)
                )

                // REVENUE

                Text(
                    text = totalRevenue,

                    color = Color.White,

                    fontSize = 40.sp,

                    fontWeight = FontWeight.Black,

                    textAlign = TextAlign.Center
                )

                Spacer(
                    modifier =
                        Modifier.height(10.dp)
                )

                // SUBTITLE

                Text(
                    text =
                        "$pendingRepairs Pending Repairs",

                    color =
                        Color.White.copy(
                            alpha = 0.92f
                        ),

                    style =
                        MaterialTheme
                            .typography
                            .titleMedium,

                    fontWeight =
                        FontWeight.Bold,

                    textAlign =
                        TextAlign.Center
                )
            }
        }
    }
}