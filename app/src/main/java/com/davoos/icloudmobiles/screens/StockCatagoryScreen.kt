package com.davoos.icloudmobiles.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.navigationBarsPadding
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
fun StockCategoryScreen(
    onBackClick: () -> Unit,
    onNewMobilesClick: () -> Unit,
    onSecondHandMobilesClick: () -> Unit,
    onAccessoriesClick: () -> Unit,
    onOthersClick: () -> Unit
) {

    // PHONE BACK BUTTON

    BackHandler {
        onBackClick()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF6F7FB))
            .navigationBarsPadding()
            .padding(horizontal = 16.dp)
    ) {

        Spacer(modifier = Modifier.height(24.dp))

        // HEADER

        Text(
            text = "Add Stock",

            fontSize = 32.sp,

            fontWeight = FontWeight.Bold,

            color = Color.Black
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Choose stock category",

            fontSize = 14.sp,

            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(28.dp))

        // CATEGORY GRID

        Column(
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            // NEW MOBILES

            CompactCategoryCard(
                emoji = "🆕",
                title = "New Mobiles",
                subtitle = "Add brand new phones",
                color = Color(0xFF2EA7FF),
                onClick = {
                    onNewMobilesClick()
                }
            )

            // SECOND HAND

            CompactCategoryCard(
                emoji = "📱",
                title = "Second Hand Mobiles",
                subtitle = "Used phones with seller details",
                color = Color(0xFF9C27B0),
                onClick = {
                    onSecondHandMobilesClick()
                }
            )

            // ACCESSORIES

            CompactCategoryCard(
                emoji = "🎧",
                title = "Accessories",
                subtitle = "Chargers, cables, covers",
                color = Color(0xFF1BCE6F),
                onClick = {
                    onAccessoriesClick()
                }
            )

            // OTHERS

            CompactCategoryCard(
                emoji = "📦",
                title = "Others",
                subtitle = "Other shop products",
                color = Color(0xFFFF9800),
                onClick = {
                    onOthersClick()
                }
            )
        }
    }
}

@Composable
fun CompactCategoryCard(
    emoji: String,
    title: String,
    subtitle: String,
    color: Color,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            },

        shape = RoundedCornerShape(24.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),

            verticalAlignment = Alignment.CenterVertically
        ) {

            // EMOJI BOX

            Box(
                modifier = Modifier
                    .size(58.dp)
                    .background(
                        color.copy(alpha = 0.12f),
                        RoundedCornerShape(18.dp)
                    ),

                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = emoji,

                    fontSize = 26.sp
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            // TEXTS

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = title,

                    fontSize = 17.sp,

                    fontWeight = FontWeight.Bold,

                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = subtitle,

                    fontSize = 12.sp,

                    color = Color.Gray
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            // ARROW

            Text(
                text = "›",

                fontSize = 26.sp,

                color = color,

                fontWeight = FontWeight.Bold
            )
        }
    }
}