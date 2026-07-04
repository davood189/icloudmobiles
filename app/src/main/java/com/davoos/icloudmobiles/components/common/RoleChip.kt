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

@Composable
fun RoleChip(

    title: String,

    selected: Boolean,

    onClick: () -> Unit

) {

    Surface(

        onClick = {
            onClick()
        },

        shape = RoundedCornerShape(50.dp),

        color =
            if (selected)
                Color(0xFF1FA2FF)
            else
                Color(0xFFF1F5F9)
    ) {

        Text(
            text = title,

            modifier = Modifier.padding(
                horizontal = 14.dp,
                vertical = 8.dp
            ),

            color =
                if (selected)
                    Color.White
                else
                    Color.Black,

            fontWeight = FontWeight.SemiBold
        )
    }
}