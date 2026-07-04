package com.davoos.icloudmobiles.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.davoos.icloudmobiles.viewmodel.ProductViewModel
import com.davoos.icloudmobiles.database.ProductEntity

@Composable
fun ProductDetailsScreen(
    product: ProductEntity,
    viewModel: ProductViewModel,
    onBackClick: () -> Unit
) {

    BackHandler {
        onBackClick()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF6F7FB))
            .verticalScroll(rememberScrollState())
    ) {

        // PRODUCT IMAGE

        AsyncImage(
            model = product.imagePath,

            contentDescription = "Product Image",

            modifier = Modifier
                .fillMaxWidth()
                .height(320.dp),

            contentScale = ContentScale.Crop
        )

        // DETAILS CARD

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),

            shape = RoundedCornerShape(28.dp),

            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                // TITLE

                Text(
                    text = product.productName,

                    fontSize = 28.sp,

                    fontWeight = FontWeight.Bold,

                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = product.brand,

                    fontSize = 15.sp,

                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(20.dp))

                // DETAILS

                DetailItem(
                    title = "Category",
                    value = product.category
                )

                DetailItem(
                    title = "Stock",
                    value = product.quantity.toString()
                )

                DetailItem(
                    title = "Buy Price",
                    value = "₹${product.buyPrice}"
                )

                DetailItem(
                    title = "Sell Price",
                    value = "₹${product.sellPrice}"
                )

                DetailItem(
                    title = "Expected Profit",
                    value =
                        "₹${product.sellPrice - product.buyPrice}"
                )

                // ADDED BY

                if (product.addedBy.isNotBlank()) {

                    DetailItem(
                        title = "Added By",
                        value = product.addedBy
                    )
                }

                // DESCRIPTION

                if (product.description.isNotBlank()) {

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = "Description",

                        fontSize = 16.sp,

                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = product.description,

                        fontSize = 14.sp,

                        color = Color.DarkGray
                    )
                }

                // SELLER DETAILS

                if (product.sellerMobile.isNotBlank()) {

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = "Seller Details",

                        fontSize = 16.sp,

                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    DetailItem(
                        title = "Seller Name",
                        value = product.sellerName
                    )

                    DetailItem(
                        title = "Seller Mobile",
                        value = product.sellerMobile
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // DELETE BUTTON

                Button(
                    onClick = {

                        viewModel.deleteProduct(product)

                        onBackClick()
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),

                    shape = RoundedCornerShape(18.dp),

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFF5252)
                    )
                ) {

                    Text(
                        text = "Delete Product",

                        color = Color.White,

                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun DetailItem(
    title: String,
    value: String
) {

    Column(
        modifier = Modifier.padding(bottom = 14.dp)
    ) {

        Text(
            text = title,

            fontSize = 12.sp,

            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(2.dp))

        Text(
            text = value,

            fontSize = 16.sp,

            fontWeight = FontWeight.Medium,

            color = Color.Black
        )
    }
}