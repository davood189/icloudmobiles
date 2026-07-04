package com.davoos.icloudmobiles.components.common

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AccessBlockedBanner(

    message: String

) {

    Box(

        modifier = Modifier
            .fillMaxWidth()
            .background(

                color =
                    Color(0xFFFFEBEE),

                shape =
                    RoundedCornerShape(18.dp)
            )
            .padding(16.dp)
    ) {

        Column {

            Text(

                text =
                    "Read Only Mode",

                fontWeight =
                    FontWeight.Bold,

                color =
                    Color(0xFFC62828),

                fontSize = 18.sp
            )

            Spacer(
                modifier =
                    Modifier.height(6.dp)
            )

            Text(

                text = message,

                color =
                    Color(0xFF6D4C41),

                fontSize = 13.sp
            )
        }
    }
}