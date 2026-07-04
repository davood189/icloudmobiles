package com.davoos.icloudmobiles.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.davoos.icloudmobiles.R

@Composable
fun RoleSelectionScreen(

    onOwnerClick: () -> Unit,

    onEmployeeClick: () -> Unit

) {

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        // BACKGROUND IMAGE

        Image(
            painter = painterResource(
                id = R.drawable.login_bg
            ),

            contentDescription = null,

            modifier = Modifier.fillMaxSize(),

            contentScale = ContentScale.FillBounds
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 22.dp),

            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(300.dp))

            // OWNER CARD

            ModernLoginCard(

                title = "Owner",

                subtitle = "Full system access",

                iconColor = Color(0xFFFF6B00),

                icon = {
                    Icon(
                        Icons.Default.Star,
                        contentDescription = null,
                        tint = Color.White
                    )
                },

                onClick = {
                    onOwnerClick()
                }
            )

            Spacer(modifier = Modifier.height(22.dp))

            // EMPLOYEE CARD

            ModernLoginCard(

                title = "Employee",

                subtitle = "Sales and repairs",

                iconColor = Color(0xFFFF9800),

                icon = {
                    Icon(
                        Icons.Default.Person,
                        contentDescription = null,
                        tint = Color.White
                    )
                },

                onClick = {
                    onEmployeeClick()
                }
            )
        }
    }
}

@Composable
fun ModernLoginCard(

    title: String,

    subtitle: String,

    iconColor: Color,

    icon: @Composable () -> Unit,

    onClick: () -> Unit

) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(88.dp)
            .clickable {
                onClick()
            },

        shape = RoundedCornerShape(24.dp),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        ),

        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.96f)
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 18.dp),

            verticalAlignment = Alignment.CenterVertically
        ) {

            // ICON CIRCLE

            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(CircleShape)
                    .background(iconColor),

                contentAlignment = Alignment.Center
            ) {

                icon()
            }

            Spacer(modifier = Modifier.size(16.dp))

            // TEXTS

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = title,

                    fontSize = 20.sp,

                    fontWeight = FontWeight.SemiBold,

                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(3.dp))

                Text(
                    text = subtitle,

                    fontSize = 13.sp,

                    color = Color.Gray
                )
            }

            // ARROW

            Text(
                text = "›",

                fontSize = 34.sp,

                color = iconColor,

                fontWeight = FontWeight.Bold
            )
        }
    }
}