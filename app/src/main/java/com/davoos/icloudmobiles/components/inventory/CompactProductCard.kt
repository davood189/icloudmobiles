package com.davoos.icloudmobiles.components.inventory

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.davoos.icloudmobiles.database.ProductEntity

@Composable
fun CompactProductCard(

    product: ProductEntity,

    selected: Boolean,

    onClick: () -> Unit

) {

    val borderColor =

        if (selected)
            Color(0xFF4CAF50)
        else
            Color.Transparent

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .border(

                width = 2.dp,

                color = borderColor,

                shape = RoundedCornerShape(20.dp)
            )
            .clickable {

                onClick()
            },

        shape = RoundedCornerShape(20.dp),

        elevation = CardDefaults.cardElevation(

            defaultElevation = 6.dp
        ),

        colors = CardDefaults.cardColors(

            containerColor = Color.White
        )

    ) {

        Row(

            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),

            verticalAlignment =
                Alignment.CenterVertically

        ) {

            // IMAGE

            AsyncImage(

                model =
                    product.imagePath,

                contentDescription =
                    product.productName,

                modifier = Modifier
                    .size(82.dp)
                    .clip(

                        RoundedCornerShape(18.dp)
                    )

            )

            Spacer(

                modifier = Modifier
                    .width(14.dp)
            )

            // DETAILS

            Column(

                modifier = Modifier
                    .weight(1f),

                verticalArrangement =
                    Arrangement.spacedBy(6.dp)
            ) {

                Text(

                    text =
                        product.productName,

                    fontSize = 22.sp,

                    fontWeight =
                        FontWeight.Bold,

                    maxLines = 1,

                    overflow =
                        TextOverflow.Ellipsis
                )

                Text(

                    text =
                        product.brand,

                    color = Color.Gray,

                    fontSize = 14.sp
                )

                Row(

                    verticalAlignment =
                        Alignment.CenterVertically
                ) {

                    // CATEGORY CHIP

                    Box(

                        modifier = Modifier
                            .background(

                                when (

                                    product.category
                                ) {

                                    "Used Mobiles" ->

                                        Color(
                                            0xFFFF9800
                                        )

                                    "Accessories" ->

                                        Color(
                                            0xFF9C27B0
                                        )

                                    else ->

                                        Color(
                                            0xFF2962FF
                                        )
                                },

                                RoundedCornerShape(
                                    10.dp
                                )
                            )
                            .padding(

                                horizontal = 10.dp,
                                vertical = 5.dp
                            )

                    ) {

                        Text(

                            text =

                                when (

                                    product.category
                                ) {

                                    "Used Mobiles" ->
                                        "USED"

                                    "Accessories" ->
                                        "ACC"

                                    else ->
                                        "NEW"
                                },

                            color = Color.White,

                            fontSize = 11.sp,

                            fontWeight =
                                FontWeight.Bold
                        )
                    }

                    Spacer(

                        modifier = Modifier
                            .width(8.dp)
                    )

                    // STOCK CHIP

                    Box(

                        modifier = Modifier
                            .background(

                                Color(0xFFF3F3F3),

                                RoundedCornerShape(
                                    10.dp
                                )
                            )
                            .padding(

                                horizontal = 10.dp,
                                vertical = 5.dp
                            )

                    ) {

                        Text(

                            text =
                                "Stock ${product.quantity}",

                            fontSize = 11.sp,

                            fontWeight =
                                FontWeight.SemiBold
                        )
                    }
                }

                // PRICE

                Text(

                    text =
                        "₹${product.sellPrice}",

                    color =
                        Color(0xFF18A558),

                    fontSize = 24.sp,

                    fontWeight =
                        FontWeight.Bold
                )
            }
        }
    }

    Spacer(

        modifier = Modifier
            .height(12.dp)
    )
}