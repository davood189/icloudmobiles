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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.davoos.icloudmobiles.database.CartItem
import com.davoos.icloudmobiles.viewmodel.CartViewModel

@Composable
fun CheckoutScreen(

    cartViewModel: CartViewModel,

    onBack: () -> Unit,

    onCompleteSale: (
        String,
        String,
        String
    ) -> Unit

) {

    BackHandler {

        onBack()
    }

    var customerName by remember {

        mutableStateOf("")
    }

    var customerPhone by remember {

        mutableStateOf("")
    }

    var selectedPaymentMethod by remember {

        mutableStateOf("Cash")
    }

    val cartItems =

        cartViewModel.cartItems

    Scaffold(

        containerColor =
            Color(0xFFF5F7FB),

        bottomBar = {

            Card(

                shape =
                    RoundedCornerShape(

                        topStart = 24.dp,
                        topEnd = 24.dp
                    ),

                elevation =
                    CardDefaults.cardElevation(
                        defaultElevation = 12.dp
                    )

            ) {

                Column(

                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(20.dp)

                ) {

                    Row(

                        modifier = Modifier
                            .fillMaxWidth(),

                        horizontalArrangement =
                            Arrangement.SpaceBetween,

                        verticalAlignment =
                            Alignment.CenterVertically
                    ) {

                        Text(

                            text = "Total",

                            fontSize = 18.sp,

                            color = Color.Gray
                        )

                        Text(

                            text =

                                "₹${
                                    cartViewModel
                                        .getTotalPrice()
                                        .toInt()
                                }",

                            fontSize = 28.sp,

                            fontWeight =
                                FontWeight.ExtraBold
                        )
                    }

                    Spacer(

                        modifier = Modifier
                            .height(16.dp)
                    )

                    Button(

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(58.dp),

                        shape =
                            RoundedCornerShape(18.dp),

                        colors =
                            ButtonDefaults.buttonColors(

                                containerColor =
                                    Color(0xFF2563EB)
                            ),

                        onClick = {

                            onCompleteSale(

                                customerName,

                                customerPhone,

                                selectedPaymentMethod
                            )
                        }

                    ) {

                        Text(

                            text =
                                "Complete Sale",

                            fontSize = 18.sp,

                            fontWeight =
                                FontWeight.Bold
                        )
                    }
                }
            }
        }

    ) { padding ->

        LazyColumn(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding),

            contentPadding =
                PaddingValues(16.dp),

            verticalArrangement =
                Arrangement.spacedBy(16.dp)

        ) {

            // HEADER

            item {

                Card(

                    shape =
                        RoundedCornerShape(24.dp),

                    colors =
                        CardDefaults.cardColors(

                            containerColor =
                                Color(0xFF2563EB)
                        )

                ) {

                    Column(

                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp)

                    ) {

                        Text(

                            text = "Checkout",

                            color = Color.White,

                            fontSize = 32.sp,

                            fontWeight =
                                FontWeight.ExtraBold
                        )

                        Spacer(

                            modifier = Modifier
                                .height(8.dp)
                        )

                        Text(

                            text =

                                "${cartViewModel.getTotalItems()} Items",

                            color =
                                Color.White.copy(
                                    alpha = 0.9f
                                ),

                            fontSize = 16.sp
                        )
                    }
                }
            }

            // CUSTOMER DETAILS

            item {

                Card(

                    shape =
                        RoundedCornerShape(20.dp),

                    elevation =
                        CardDefaults.cardElevation(
                            defaultElevation = 4.dp
                        )

                ) {

                    Column(

                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp)

                    ) {

                        Text(

                            text =
                                "Customer Details",

                            fontWeight =
                                FontWeight.Bold,

                            fontSize = 20.sp
                        )

                        Spacer(

                            modifier = Modifier
                                .height(16.dp)
                        )

                        OutlinedTextField(

                            value =
                                customerName,

                            onValueChange = {

                                customerName = it
                            },

                            modifier = Modifier
                                .fillMaxWidth(),

                            shape =
                                RoundedCornerShape(16.dp),

                            label = {

                                Text(
                                    "Customer Name"
                                )
                            }
                        )

                        Spacer(

                            modifier = Modifier
                                .height(14.dp)
                        )

                        OutlinedTextField(

                            value =
                                customerPhone,

                            onValueChange = {

                                customerPhone = it
                            },

                            modifier = Modifier
                                .fillMaxWidth(),

                            shape =
                                RoundedCornerShape(16.dp),

                            label = {

                                Text(
                                    "Phone Number"
                                )
                            }
                        )
                    }
                }
            }

            // PAYMENT

            item {

                Card(

                    shape =
                        RoundedCornerShape(20.dp)

                ) {

                    Column(

                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp)

                    ) {

                        Text(

                            text =
                                "Payment Method",

                            fontWeight =
                                FontWeight.Bold,

                            fontSize = 20.sp
                        )

                        Spacer(

                            modifier = Modifier
                                .height(16.dp)
                        )

                        PaymentOptionCard(

                            title = "Cash",

                            emoji = "💵",

                            selected =

                                selectedPaymentMethod
                                        == "Cash",

                            onClick = {

                                selectedPaymentMethod =
                                    "Cash"
                            }
                        )

                        PaymentOptionCard(

                            title = "UPI",

                            emoji = "📱",

                            selected =

                                selectedPaymentMethod
                                        == "UPI",

                            onClick = {

                                selectedPaymentMethod =
                                    "UPI"
                            }
                        )

                        PaymentOptionCard(

                            title = "Card",

                            emoji = "💳",

                            selected =

                                selectedPaymentMethod
                                        == "Card",

                            onClick = {

                                selectedPaymentMethod =
                                    "Card"
                            }
                        )
                    }
                }
            }

            // BILL ITEMS

            item {

                Text(

                    text = "Bill Items",

                    fontWeight =
                        FontWeight.Bold,

                    fontSize = 22.sp
                )
            }

            items(cartItems) { item ->

                CheckoutItemCard(item)
            }

            // SUMMARY

            item {

                Card(

                    shape =
                        RoundedCornerShape(20.dp)

                ) {

                    Column(

                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp)

                    ) {

                        Text(

                            text =
                                "Summary",

                            fontWeight =
                                FontWeight.Bold,

                            fontSize = 20.sp
                        )

                        Spacer(

                            modifier = Modifier
                                .height(14.dp)
                        )

                        Row(

                            modifier = Modifier
                                .fillMaxWidth(),

                            horizontalArrangement =
                                Arrangement.SpaceBetween
                        ) {

                            Text(
                                "Items"
                            )

                            Text(

                                "${cartViewModel.getTotalItems()}"
                            )
                        }

                        Spacer(

                            modifier = Modifier
                                .height(8.dp)
                        )

                        HorizontalDivider()

                        Spacer(

                            modifier = Modifier
                                .height(8.dp)
                        )

                        Row(

                            modifier = Modifier
                                .fillMaxWidth(),

                            horizontalArrangement =
                                Arrangement.SpaceBetween
                        ) {

                            Text(

                                text = "Total",

                                fontWeight =
                                    FontWeight.Bold
                            )

                            Text(

                                text =

                                    "₹${
                                        cartViewModel
                                            .getTotalPrice()
                                            .toInt()
                                    }",

                                fontWeight =
                                    FontWeight.ExtraBold
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PaymentOptionCard(

    title: String,

    emoji: String,

    selected: Boolean,

    onClick: () -> Unit

) {

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp),

        shape =
            RoundedCornerShape(16.dp),

        colors =
            CardDefaults.cardColors(

                containerColor =

                    if (selected)

                        Color(0xFFE8F0FF)

                    else

                        Color.White
            )

    ) {

        Row(

            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),

            verticalAlignment =
                Alignment.CenterVertically

        ) {

            Text(

                text = emoji,

                fontSize = 24.sp
            )

            Spacer(

                modifier = Modifier
                    .size(12.dp)
            )

            Text(

                text = title,

                modifier = Modifier.weight(1f),

                fontSize = 17.sp,

                fontWeight =
                    FontWeight.SemiBold
            )

            RadioButton(

                selected = selected,

                onClick = onClick
            )
        }
    }
}

@Composable
fun CheckoutItemCard(

    item: CartItem

) {

    Card(

        shape =
            RoundedCornerShape(18.dp)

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

            Column {

                Text(

                    text =
                        item.product.productName,

                    fontWeight =
                        FontWeight.Bold,

                    fontSize = 17.sp
                )

                Spacer(

                    modifier = Modifier
                        .height(4.dp)
                )

                Text(

                    text =
                        "Qty: ${item.quantity}",

                    color = Color.Gray
                )
            }

            Text(

                text =
                    "₹${item.customPrice.toInt()}",

                fontWeight =
                    FontWeight.Bold,

                fontSize = 18.sp
            )
        }
    }
}