package com.davoos.icloudmobiles.components.repairs

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun RepairStatsRow(

    pendingCount: Int,

    workingCount: Int,

    completedCount: Int,

    deliveredCount: Int

) {

    Row(
        modifier = Modifier
            .fillMaxWidth(),

        horizontalArrangement =
            Arrangement.spacedBy(8.dp)
    ) {

        RepairStatCard(

            title = "Pending",

            count = pendingCount,

            backgroundColor =
                Color(0xFFFFF3E0),

            textColor =
                Color(0xFFF57C00),

            modifier =
                Modifier.weight(1f)
        )

        RepairStatCard(

            title = "Working",

            count = workingCount,

            backgroundColor =
                Color(0xFFE3F2FD),

            textColor =
                Color(0xFF1976D2),

            modifier =
                Modifier.weight(1f)
        )

        RepairStatCard(

            title = "Done",

            count = completedCount,

            backgroundColor =
                Color(0xFFE8F5E9),

            textColor =
                Color(0xFF2E7D32),

            modifier =
                Modifier.weight(1f)
        )

        RepairStatCard(

            title = "Delivered",

            count = deliveredCount,

            backgroundColor =
                Color(0xFFEEEEEE),

            textColor =
                Color.DarkGray,

            modifier =
                Modifier.weight(1f)
        )
    }
}

@Composable
fun RepairStatCard(

    title: String,

    count: Int,

    backgroundColor: Color,

    textColor: Color,

    modifier: Modifier = Modifier

) {

    Card(

        modifier = modifier,

        shape = RoundedCornerShape(14.dp),

        colors =
            CardDefaults.cardColors(
                containerColor =
                    backgroundColor
            )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    vertical = 10.dp
                ),

            horizontalAlignment =
                Alignment.CenterHorizontally
        ) {

            Text(
                text = count.toString(),

                fontSize = 18.sp,

                fontWeight = FontWeight.Bold,

                color = textColor
            )

            Spacer(
                modifier =
                    Modifier.height(2.dp)
            )

            Text(
                text = title,

                fontSize = 10.sp,

                color = textColor,

                fontWeight =
                    FontWeight.SemiBold
            )
        }
    }
}