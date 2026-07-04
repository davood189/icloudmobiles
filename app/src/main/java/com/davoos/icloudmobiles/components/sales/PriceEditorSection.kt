package com.davoos.icloudmobiles.components.sales

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.davoos.icloudmobiles.database.ProductEntity

@Composable
fun PriceEditorSection(

    selectedProduct: ProductEntity?,

    finalSellingPrice: String,

    hasFullAccess: Boolean,

    onPriceChange: (String) -> Unit

) {

    // NO PRODUCT SELECTED

    if (selectedProduct == null) {

        return
    }

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),

        shape = RoundedCornerShape(22.dp),

        colors = CardDefaults.cardColors(

            containerColor = Color.White
        )
    ) {

        Column(

            modifier = Modifier
                .padding(16.dp)
        ) {

            Text(

                text = "Final Selling Price",

                fontSize = 16.sp,

                fontWeight = FontWeight.Bold
            )

            Spacer(

                modifier = Modifier
                    .height(10.dp)
            )

            OutlinedTextField(

                value = finalSellingPrice,

                onValueChange = {

                    onPriceChange(it)
                },

                enabled = hasFullAccess,

                label = {

                    Text(
                        "Negotiated Price ₹"
                    )
                },

                modifier = Modifier
                    .fillMaxWidth(),

                singleLine = true
            )
        }
    }
}