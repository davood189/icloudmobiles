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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.davoos.icloudmobiles.database.ProductEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SalesBottomSheet(

    product: ProductEntity,

    quantity: String,

    finalSellingPrice: String,

    onIncreaseQty: () -> Unit,

    onDecreaseQty: () -> Unit,

    onPriceChange: (String) -> Unit,

    onSellClick: () -> Unit,

    onDismiss: () -> Unit

) {

    val qty =
        quantity.toIntOrNull() ?: 1

    val finalPrice =
        finalSellingPrice.toDoubleOrNull()
            ?: product.sellPrice

    val totalAmount =
        finalPrice * qty

    val totalProfit =
        (finalPrice - product.buyPrice) * qty

    ModalBottomSheet(

        onDismissRequest = {

            onDismiss()
        },

        sheetState =
            rememberModalBottomSheetState(),

        containerColor =
            Color(0xFFF8FAFC)

    ) {

        Column(

            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),

            verticalArrangement =
                Arrangement.spacedBy(20.dp)

        ) {

            // PRODUCT SECTION

            Row(

                verticalAlignment =
                    Alignment.CenterVertically

            ) {

                AsyncImage(

                    model =
                        product.imagePath,

                    contentDescription =
                        null,

                    modifier = Modifier
                        .size(90.dp)
                        .background(

                            Color.LightGray,

                            RoundedCornerShape(20.dp)
                        )
                )

                Spacer(
                    modifier =
                        Modifier.size(16.dp)
                )

                Column {

                    Text(

                        text =
                            product.productName,

                        fontSize = 24.sp,

                        fontWeight =
                            FontWeight.Bold
                    )

                    Text(

                        text =
                            product.brand,

                        color =
                            Color.Gray
                    )

                    Spacer(
                        modifier =
                            Modifier.height(8.dp)
                    )

                    Text(

                        text =
                            "Stock ${product.quantity}",

                        color =
                            Color(0xFF2563EB),

                        fontWeight =
                            FontWeight.SemiBold
                    )
                }
            }

            // PRICE FIELD

            OutlinedTextField(

                value =
                    finalSellingPrice,

                onValueChange = {

                    onPriceChange(it)
                },

                label = {

                    Text(
                        "Final Selling Price"
                    )
                },

                modifier = Modifier
                    .fillMaxWidth(),

                shape =
                    RoundedCornerShape(18.dp)
            )

            // QUANTITY SECTION

            Card(

                shape =
                    RoundedCornerShape(20.dp),

                colors =
                    CardDefaults.cardColors(

                        containerColor =
                            Color.White
                    )

            ) {

                Row(

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),

                    horizontalArrangement =
                        Arrangement.SpaceBetween,

                    verticalAlignment =
                        Alignment.CenterVertically

                ) {

                    Text(

                        text = "Quantity",

                        fontSize = 18.sp,

                        fontWeight =
                            FontWeight.SemiBold
                    )

                    Row(

                        verticalAlignment =
                            Alignment.CenterVertically

                    ) {

                        TextButton(

                            onClick = {

                                onDecreaseQty()
                            }

                        ) {

                            Text(

                                text = "-",

                                fontSize = 28.sp,

                                fontWeight =
                                    FontWeight.Bold
                            )
                        }

                        Text(

                            text =
                                quantity,

                            fontSize = 22.sp,

                            fontWeight =
                                FontWeight.Bold
                        )

                        IconButton(

                            onClick = {

                                onIncreaseQty()
                            }

                        ) {

                            Icon(

                                imageVector =
                                    Icons.Default.Add,

                                contentDescription =
                                    null
                            )
                        }
                    }
                }
            }

            // SUMMARY CARD

            Card(

                shape =
                    RoundedCornerShape(24.dp),

                colors =
                    CardDefaults.cardColors(

                        containerColor =
                            Color.White
                    )

            ) {

                Column(

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),

                    verticalArrangement =
                        Arrangement.spacedBy(14.dp)

                ) {

                    Row(

                        modifier = Modifier
                            .fillMaxWidth(),

                        horizontalArrangement =
                            Arrangement.SpaceBetween
                    ) {

                        Text(
                            "Total Amount"
                        )

                        Text(

                            text =
                                "₹$totalAmount",

                            fontWeight =
                                FontWeight.Bold
                        )
                    }

                    Row(

                        modifier = Modifier
                            .fillMaxWidth(),

                        horizontalArrangement =
                            Arrangement.SpaceBetween
                    ) {

                        Text(
                            "Profit"
                        )

                        Text(

                            text =
                                "₹$totalProfit",

                            color =
                                Color(0xFF16A34A),

                            fontWeight =
                                FontWeight.Bold
                        )
                    }
                }
            }

            // BUTTONS

            Row(

                modifier = Modifier
                    .fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.spacedBy(12.dp)

            ) {

                TextButton(

                    onClick = {

                        onDismiss()
                    },

                    modifier = Modifier.weight(1f)

                ) {

                    Text(
                        "Cancel"
                    )
                }

                Button(

                    onClick = {

                        onSellClick()
                    },

                    modifier = Modifier
                        .weight(1f)
                        .height(58.dp),

                    shape =
                        RoundedCornerShape(20.dp),

                    colors =
                        ButtonDefaults.buttonColors(

                            containerColor =
                                Color(0xFF16A34A)
                        )

                ) {

                    Text(

                        text =
                            "Complete Sale",

                        fontSize = 16.sp
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(10.dp)
            )
        }
    }
}