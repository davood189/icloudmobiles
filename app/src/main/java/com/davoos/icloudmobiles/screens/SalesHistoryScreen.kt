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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.davoos.icloudmobiles.database.SaleEntity
import com.davoos.icloudmobiles.viewmodel.SaleViewModel

@Composable
fun SalesHistoryScreen(

    saleViewModel: SaleViewModel,

    isOwner: Boolean,

    currentLoggedInUser: String,

    onBack: () -> Unit

) {

    BackHandler {

        onBack()
    }

    // ALL SALES

    val allSales by

    saleViewModel.sales
        .collectAsState()

    // FILTER SALES

    val sales =

        if (isOwner) {

            allSales

        } else {

            allSales.filter {

                it.sellerName ==
                        currentLoggedInUser
            }
        }

    Scaffold(

        containerColor =
            Color(0xFFF5F7FB)

    ) { padding ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)

        ) {

            // HEADER

            Card(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),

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

                        text =

                            if (isOwner)

                                "All Sales History"

                            else

                                "My Sales History",

                        color = Color.White,

                        fontSize = 30.sp,

                        fontWeight =
                            FontWeight.ExtraBold
                    )

                    Spacer(

                        modifier = Modifier
                            .height(8.dp)
                    )

                    Text(

                        text =

                            "${sales.size} Sales Records",

                        color =
                            Color.White.copy(
                                alpha = 0.9f
                            ),

                        fontSize = 16.sp
                    )
                }
            }

            // SALES LIST

            LazyColumn(

                modifier = Modifier
                    .fillMaxSize(),

                verticalArrangement =
                    Arrangement.spacedBy(12.dp),

                contentPadding =
                    PaddingValues(

                        start = 16.dp,
                        end = 16.dp,
                        top = 4.dp,
                        bottom = 24.dp
                    )

            ) {

                items(sales.reversed()) { sale ->

                    SaleHistoryCard(
                        sale = sale
                    )
                }
            }
        }
    }
}

@Composable
fun SaleHistoryCard(

    sale: SaleEntity

) {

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

            // PRODUCT

            Text(

                text =
                    sale.productName,

                fontSize = 20.sp,

                fontWeight =
                    FontWeight.Bold
            )

            Spacer(

                modifier = Modifier
                    .height(12.dp)
            )

            // CUSTOMER

            Row(

                modifier = Modifier
                    .fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.SpaceBetween
            ) {

                Text(

                    text = "Customer",

                    color = Color.Gray
                )

                Text(

                    text =
                        sale.customerName
                )
            }

            Spacer(

                modifier = Modifier
                    .height(6.dp)
            )

            // PHONE

            Row(

                modifier = Modifier
                    .fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.SpaceBetween
            ) {

                Text(

                    text = "Phone",

                    color = Color.Gray
                )

                Text(

                    text =
                        sale.customerPhone
                )
            }

            Spacer(

                modifier = Modifier
                    .height(6.dp)
            )

            // PAYMENT

            Row(

                modifier = Modifier
                    .fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.SpaceBetween
            ) {

                Text(

                    text = "Payment",

                    color = Color.Gray
                )

                Text(

                    text =
                        sale.paymentMethod
                )
            }

            Spacer(

                modifier = Modifier
                    .height(6.dp)
            )

            // EMPLOYEE

            Row(

                modifier = Modifier
                    .fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.SpaceBetween
            ) {

                Text(

                    text = "Seller",

                    color = Color.Gray
                )

                Text(

                    text =
                        sale.sellerName
                )
            }

            Spacer(

                modifier = Modifier
                    .height(10.dp)
            )

            HorizontalDivider()

            Spacer(

                modifier = Modifier
                    .height(10.dp)
            )

            // BOTTOM DETAILS

            Row(

                modifier = Modifier
                    .fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.SpaceBetween
            ) {

                Column {

                    Text(

                        text =
                            "Qty: ${sale.quantitySold}",

                        fontWeight =
                            FontWeight.SemiBold
                    )

                    Spacer(

                        modifier = Modifier
                            .height(4.dp)
                    )

                    Text(

                        text =
                            "Profit: ₹${sale.profit.toInt()}",

                        color =
                            Color(0xFF16A34A),

                        fontWeight =
                            FontWeight.Bold
                    )
                }

                Text(

                    text =
                        "₹${sale.sellingPrice.toInt()}",

                    fontSize = 24.sp,

                    fontWeight =
                        FontWeight.ExtraBold
                )
            }
        }
    }
}