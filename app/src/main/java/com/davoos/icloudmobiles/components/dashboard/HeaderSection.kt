package com.davoos.icloudmobiles.components.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HeaderSection() {

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .padding(
                start = 16.dp,
                end = 16.dp,
                top = 12.dp
            ),

        shape =
            RoundedCornerShape(30.dp),

        elevation =
            CardDefaults.cardElevation(
                defaultElevation = 6.dp
            )

    ) {

        Box(

            modifier = Modifier
                .background(

                    brush = Brush.horizontalGradient(

                        colors = listOf(

                            Color(0xFF1BCE6F),

                            Color(0xFF1FA2FF)
                        )
                    )
                )
                .padding(
                    horizontal = 20.dp,
                    vertical = 20.dp
                )
        ) {

            Column(

                modifier = Modifier
                    .fillMaxWidth(),

                horizontalAlignment =
                    Alignment.CenterHorizontally

            ) {

                // SHOP NAME

                Text(

                    text = "icloud Mobiles",

                    color = Color.White,

                    fontSize = 30.sp,

                    fontWeight =
                        FontWeight.ExtraBold,

                    fontStyle =
                        FontStyle.Italic,

                    textAlign =
                        TextAlign.Center
                )

                Spacer(
                    modifier =
                        Modifier.height(4.dp)
                )

                // SUBTITLE

                Text(

                    text = "Sales & Service",

                    color =
                        Color.White.copy(
                            alpha = 0.92f
                        ),

                    fontSize = 13.sp,

                    fontWeight =
                        FontWeight.Medium
                )

                Spacer(
                    modifier =
                        Modifier.height(14.dp)
                )

                // SHOP INFO ROW

                Row(

                    modifier = Modifier
                        .fillMaxWidth(),

                    horizontalArrangement =
                        Arrangement.SpaceBetween,

                    verticalAlignment =
                        Alignment.CenterVertically
                ) {

                    Text(

                        text = "📍 KIZHAKKETHALA",

                        color = Color.White,

                        fontSize = 11.sp
                    )

                    Text(

                        text = "📞 8129 150 681",

                        color = Color.White,

                        fontSize = 11.sp
                    )
                }
            }
        }
    }
}