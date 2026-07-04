package com.davoos.icloudmobiles.components.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DashboardMenuCard(

    title: String,

    icon: ImageVector,

    color: Color,

    onClick: () -> Unit

) {

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .clickable {

                onClick()
            },

        shape =
            RoundedCornerShape(28.dp),

        colors =
            CardDefaults.cardColors(

                containerColor =
                    Color.White
            ),

        elevation =
            CardDefaults.cardElevation(

                defaultElevation = 6.dp
            )

    ) {

        Box(

            modifier = Modifier
                .fillMaxSize()
                .background(

                    brush = Brush.verticalGradient(

                        colors = listOf(

                            Color.White,

                            color.copy(alpha = 0.05f)
                        )
                    )
                )
                .padding(20.dp)
        ) {

            Column(

                modifier = Modifier
                    .fillMaxSize(),

                verticalArrangement =
                    Arrangement.SpaceBetween

            ) {

                // TOP ICON

                Card(

                    shape =
                        RoundedCornerShape(22.dp),

                    colors =
                        CardDefaults.cardColors(

                            containerColor =
                                color.copy(alpha = 0.15f)
                        )

                ) {

                    Icon(

                        imageVector = icon,

                        contentDescription = title,

                        tint = color,

                        modifier = Modifier
                            .padding(16.dp)
                            .size(34.dp)
                    )
                }

                // TEXT AREA

                Column {

                    Text(

                        text = title,

                        style =
                            MaterialTheme
                                .typography
                                .titleMedium,

                        fontWeight =
                            FontWeight.ExtraBold,

                        fontSize = 20.sp,

                        color = Color(0xFF111111)
                    )

                    Text(

                        text =

                            when (title) {

                                "Add Stock" ->
                                    "Add new products"

                                "Inventory" ->
                                    "Manage stock items"

                                "Sales" ->
                                    "Create sales & billing"

                                "Sales History" ->
                                    "View all sale records"

                                "Repairs" ->
                                    "Manage repair jobs"

                                "Employees" ->
                                    "Manage staff accounts"

                                else ->
                                    "Open module"
                            },

                        color =
                            Color.Gray,

                        fontSize = 13.sp,

                        modifier = Modifier
                            .padding(top = 4.dp)
                    )
                }
            }

            // BOTTOM RIGHT BUTTON

            Box(

                modifier = Modifier
                    .align(
                        Alignment.BottomEnd
                    )
                    .background(

                        color = color,

                        shape = CircleShape
                    )
                    .padding(10.dp)

            ) {

                Icon(

                    imageVector =
                        Icons.Default.ArrowForward,

                    contentDescription =
                        "Open",

                    tint = Color.White,

                    modifier = Modifier
                        .size(18.dp)
                )
            }
        }
    }
}