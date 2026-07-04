package com.davoos.icloudmobiles.components.repairs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun RepairHeaderCard(

    repairCount: Int,

    onAddRepairClick: () -> Unit

) {

    Card(
        modifier = Modifier
            .fillMaxWidth(),

        shape = RoundedCornerShape(24.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        ),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color(0xFFFF9800),
                            Color(0xFFFFB74D)
                        )
                    )
                )
                .padding(18.dp)
        ) {

            Column {

                // TITLE

                Text(
                    text = "Repair Jobs",

                    color = Color.White,

                    fontSize = 24.sp,

                    fontWeight = FontWeight.Bold
                )

                Spacer(
                    modifier =
                        Modifier.height(4.dp)
                )

                // SUBTITLE

                Text(
                    text =
                        "$repairCount Active Repairs",

                    color =
                        Color.White.copy(
                            alpha = 0.92f
                        ),

                    fontSize = 13.sp
                )

                Spacer(
                    modifier =
                        Modifier.height(16.dp)
                )

                // BUTTON

                Button(
                    onClick = {
                        onAddRepairClick()
                    },

                    modifier = Modifier
                        .height(44.dp),

                    shape =
                        RoundedCornerShape(14.dp),

                    colors =
                        ButtonDefaults.buttonColors(
                            containerColor =
                                Color.White
                        ),

                    contentPadding =
                        PaddingValues(
                            horizontal = 16.dp
                        )
                ) {

                    Row(
                        verticalAlignment =
                            Alignment.CenterVertically
                    ) {

                        Text(
                            text = "＋",

                            color =
                                Color(0xFFFF9800),

                            fontSize = 16.sp,

                            fontWeight =
                                FontWeight.Bold
                        )

                        Spacer(
                            modifier =
                                Modifier.width(4.dp)
                        )

                        Text(
                            text =
                                "Add Repair",

                            color =
                                Color(0xFFFF9800),

                            fontWeight =
                                FontWeight.Bold,

                            fontSize = 13.sp
                        )
                    }
                }
            }
        }
    }
}