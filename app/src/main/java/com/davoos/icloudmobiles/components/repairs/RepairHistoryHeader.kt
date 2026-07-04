package com.davoos.icloudmobiles.components.repairs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun RepairHistoryHeader(

    completedCount: Int,

    deliveredCount: Int

) {

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = 16.dp,
                vertical = 12.dp
            ),

        shape =
            RoundedCornerShape(28.dp),

        elevation =
            CardDefaults.cardElevation(
                defaultElevation = 5.dp
            ),

        colors =
            CardDefaults.cardColors(
                containerColor = Color.Transparent
            )

    ) {

        Column(

            modifier = Modifier
                .background(

                    brush = Brush.linearGradient(

                        colors = listOf(

                            Color(0xFF11998E),

                            Color(0xFF38EF7D)
                        )
                    )
                )
                .padding(22.dp)
        ) {

            // TITLE

            Text(

                text = "REPAIR HISTORY",

                color = Color.White,

                fontSize = 24.sp,

                fontWeight = FontWeight.ExtraBold
            )

            Spacer(
                modifier =
                    Modifier.height(6.dp)
            )

            Text(

                text =
                    "Completed & Delivered Repairs",

                color =
                    Color.White.copy(
                        alpha = 0.9f
                    ),

                style =
                    MaterialTheme
                        .typography
                        .bodyMedium
            )

            Spacer(
                modifier =
                    Modifier.height(22.dp)
            )

            // STATS ROW

            Row(

                modifier =
                    Modifier.fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.spacedBy(12.dp)
            ) {

                // COMPLETED CARD

                HistoryStatCard(

                    title = "Completed",

                    value =
                        completedCount.toString(),

                    modifier =
                        Modifier.weight(1f)
                )

                // DELIVERED CARD

                HistoryStatCard(

                    title = "Delivered",

                    value =
                        deliveredCount.toString(),

                    modifier =
                        Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
fun HistoryStatCard(

    title: String,

    value: String,

    modifier: Modifier = Modifier

) {

    Card(

        modifier = modifier,

        shape =
            RoundedCornerShape(20.dp),

        colors =
            CardDefaults.cardColors(

                containerColor =
                    Color.White.copy(
                        alpha = 0.18f
                    )
            )
    ) {

        Column(

            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    vertical = 18.dp
                ),

            horizontalAlignment =
                Alignment.CenterHorizontally
        ) {

            Text(

                text = value,

                color = Color.White,

                fontSize = 26.sp,

                fontWeight =
                    FontWeight.Black
            )

            Spacer(
                modifier =
                    Modifier.height(4.dp)
            )

            Text(

                text = title,

                color =
                    Color.White.copy(
                        alpha = 0.9f
                    ),

                fontWeight =
                    FontWeight.SemiBold
            )
        }
    }
}