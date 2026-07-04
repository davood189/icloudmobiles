package com.davoos.icloudmobiles.components.inventory

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.davoos.icloudmobiles.components.common.AccessBlockedBanner

@Composable
fun AddStockHeader(

    category: String,

    hasFullAccess: Boolean

) {

    Column(

        modifier = Modifier
            .fillMaxWidth()
            .padding(

                horizontal = 16.dp,

                vertical = 14.dp
            )
    ) {

        Spacer(
            modifier =
                Modifier.height(8.dp)
        )

        Text(

            text = "Add $category",

            fontSize = 30.sp,

            fontWeight =
                FontWeight.Bold,

            color = Color.Black
        )

        Spacer(
            modifier =
                Modifier.height(4.dp)
        )

        Text(

            text =
                "Add new stock to inventory",

            color = Color.Gray,

            fontSize = 13.sp
        )

        // ACCESS BANNER

        if (!hasFullAccess) {

            Spacer(
                modifier =
                    Modifier.height(16.dp)
            )

            AccessBlockedBanner(

                message =
                    "Stock access disabled by owner. You can still view inventory data."
            )
        }
    }
}