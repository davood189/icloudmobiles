package com.davoos.icloudmobiles.components.sales

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.davoos.icloudmobiles.database.ProductEntity

@Composable
fun SalesBottomBar(

    selectedProduct: ProductEntity?,

    quantitySold: String,

    customSellingPrice: String,

    onPriceChange: (String) -> Unit,

    onIncreaseQty: () -> Unit,

    onDecreaseQty: () -> Unit,

    onSellClick: () -> Unit,

    onClose: () -> Unit

) {

    Card(

        modifier = Modifier
            .fillMaxWidth(),

        shape =
            RoundedCornerShape(24.dp),

        elevation =
            CardDefaults.cardElevation(

                defaultElevation = 10.dp
            ),

        colors =
            CardDefaults.cardColors(

                containerColor = Color.White
            )

    ) {

        Column(

            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)

        ) {

            // TOP ROW

            Row(

                modifier = Modifier
                    .fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.SpaceBetween,

                verticalAlignment =
                    Alignment.CenterVertically

            ) {

                Column {

                    Text(

                        text =

                            selectedProduct?.productName
                                ?: "",

                        fontSize = 20.sp,

                        fontWeight =
                            FontWeight.Bold
                    )

                    Spacer(

                        modifier = Modifier
                            .height(4.dp)
                    )

                    Text(

                        text =

                            "Stock: ${
                                selectedProduct?.quantity ?: 0
                            }",

                        color = Color.Gray,

                        fontSize = 13.sp
                    )
                }

                // CLOSE BUTTON

                IconButton(

                    onClick =
                        onClose
                ) {

                    Icon(

                        imageVector =
                            Icons.Default.Close,

                        contentDescription =
                            "Close"
                    )
                }
            }

            Spacer(

                modifier = Modifier
                    .height(14.dp)
            )

            // PRICE FIELD

            OutlinedTextField(

                value =
                    customSellingPrice,

                onValueChange =
                    onPriceChange,

                modifier = Modifier
                    .fillMaxWidth(),

                label = {

                    Text(
                        "Selling Price"
                    )
                },

                singleLine = true
            )

            Spacer(

                modifier = Modifier
                    .height(14.dp)
            )

            // QUANTITY CONTROLS

            Row(

                modifier = Modifier
                    .fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.Center,

                verticalAlignment =
                    Alignment.CenterVertically

            ) {

                // MINUS

                IconButton(

                    onClick =
                        onDecreaseQty,

                    modifier = Modifier
                        .background(

                            Color(0xFFF2F2F2),

                            RoundedCornerShape(14.dp)
                        )
                        .size(42.dp)

                ) {

                    Icon(

                        imageVector =
                            Icons.Default.Remove,

                        contentDescription =
                            "Decrease"
                    )
                }

                Text(

                    text =
                        quantitySold,

                    modifier = Modifier
                        .padding(

                            horizontal = 24.dp
                        ),

                    fontSize = 22.sp,

                    fontWeight =
                        FontWeight.Bold
                )

                // PLUS

                IconButton(

                    onClick =
                        onIncreaseQty,

                    modifier = Modifier
                        .background(

                            Color(0xFFF2F2F2),

                            RoundedCornerShape(14.dp)
                        )
                        .size(42.dp)

                ) {

                    Icon(

                        imageVector =
                            Icons.Default.Add,

                        contentDescription =
                            "Increase"
                    )
                }
            }

            Spacer(

                modifier = Modifier
                    .height(18.dp)
            )

            // ADD TO CART BUTTON

            Button(

                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),

                onClick =
                    onSellClick,

                enabled =
                    selectedProduct != null,

                shape =
                    RoundedCornerShape(16.dp)

            ) {

                Text(

                    text = "Add To Cart",

                    style =
                        MaterialTheme
                            .typography
                            .titleMedium
                )
            }
        }
    }
}