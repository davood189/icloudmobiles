package com.davoos.icloudmobiles.components.common

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CompactChip(
    title: String,
    selected: Boolean,
    onClick: () -> Unit
) {

    Surface(

        onClick = onClick,

        shape = RoundedCornerShape(14.dp),

        color =

            if (selected) {

                Color(0xFF2563EB)

            } else {

                Color.White
            },

        tonalElevation = 2.dp,

        shadowElevation = 2.dp,

        modifier = Modifier.padding(end = 8.dp)
    ) {

        Text(

            text = title,

            modifier = Modifier.padding(
                horizontal = 16.dp,
                vertical = 10.dp
            ),

            color =

                if (selected) {

                    Color.White

                } else {

                    Color.Black
                },

            fontSize = 13.sp,

            fontWeight = FontWeight.Medium
        )
    }
}