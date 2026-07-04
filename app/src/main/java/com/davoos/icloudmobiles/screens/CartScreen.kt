package com.davoos.icloudmobiles.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.davoos.icloudmobiles.database.CartItem
import com.davoos.icloudmobiles.viewmodel.CartViewModel

@Composable
fun CartScreen(

    cartViewModel: CartViewModel,

    onBack: () -> Unit,

    onCheckout: () -> Unit

) {

    BackHandler {

        onBack()
    }

    val cartItems =

        cartViewModel.cartItems

    Scaffold(

        bottomBar = {

            Card(

                elevation =
                    CardDefaults.cardElevation(
                        defaultElevation = 8.dp
                    )

            ) {

                Column(

                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(16.dp)

                ) {

                    Text(

                        text =

                            "Total: ₹${
                                cartViewModel
                                    .getTotalPrice()
                                    .toInt()
                            }",

                        fontSize = 22.sp,

                        fontWeight =
                            FontWeight.Bold
                    )

                    Spacer(

                        modifier = Modifier
                            .height(12.dp)
                    )

                    Button(

                        modifier = Modifier
                            .fillMaxWidth(),

                        onClick = {

                            onCheckout()
                        }

                    ) {

                        Text(
                            "Proceed To Checkout"
                        )
                    }
                }
            }
        }

    ) { padding ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)

        ) {

            // BIG COLORFUL HEADER

            Card(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),

                colors =
                    CardDefaults.cardColors(

                        containerColor =
                            Color(0xFF2563EB)
                    ),

                elevation =
                    CardDefaults.cardElevation(

                        defaultElevation = 8.dp
                    )

            ) {

                Column(

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(28.dp)

                ) {

                    // TITLE

                    Text(

                        text = "🛒 CART",

                        modifier = Modifier
                            .fillMaxWidth(),

                        fontSize = 34.sp,

                        fontWeight =
                            FontWeight.ExtraBold,

                        color = Color.White
                    )

                    Spacer(

                        modifier = Modifier
                            .height(16.dp)
                    )

                    // ITEM COUNT

                    Text(

                        text =

                            "${cartViewModel.getTotalItems()} ITEMS",

                        fontSize = 18.sp,

                        fontWeight =
                            FontWeight.Bold,

                        color =
                            Color.White.copy(
                                alpha = 0.9f
                            )
                    )

                    Spacer(

                        modifier = Modifier
                            .height(8.dp)
                    )

                    // TOTAL

                    Text(

                        text =

                            "₹${
                                cartViewModel
                                    .getTotalPrice()
                                    .toInt()
                            }",

                        fontSize = 38.sp,

                        fontWeight =
                            FontWeight.ExtraBold,

                        color = Color.White
                    )
                }
            }

            HorizontalDivider()

            // CART LIST

            LazyColumn(

                modifier = Modifier
                    .fillMaxSize(),

                verticalArrangement =
                    Arrangement.spacedBy(12.dp),

                contentPadding =
                    PaddingValues(16.dp)

            ) {

                items(cartItems) { item ->

                    CartItemCard(

                        item = item,

                        onRemove = {

                            cartViewModel
                                .removeFromCart(
                                    item
                                )
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun CartItemCard(

    item: CartItem,

    onRemove: () -> Unit

) {

    Card(

        elevation =
            CardDefaults.cardElevation(
                defaultElevation = 4.dp
            )

    ) {

        Column(

            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)

        ) {

            Text(

                text =
                    item.product.productName,

                fontSize = 18.sp,

                fontWeight =
                    FontWeight.Bold
            )

            Spacer(

                modifier = Modifier
                    .height(6.dp)
            )

            Text(

                text =
                    "Qty: ${item.quantity}"
            )

            Text(

                text =
                    "Price: ₹${item.customPrice.toInt()}"
            )

            Spacer(

                modifier = Modifier
                    .height(10.dp)
            )

            Row(

                modifier = Modifier
                    .fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.End

            ) {

                TextButton(

                    onClick = onRemove

                ) {

                    Text("Remove")
                }
            }
        }
    }
}