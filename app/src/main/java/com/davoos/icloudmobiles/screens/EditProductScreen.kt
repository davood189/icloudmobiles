package com.davoos.icloudmobiles.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.davoos.icloudmobiles.viewmodel.ProductViewModel
import com.davoos.icloudmobiles.database.ProductEntity

@Composable
fun EditProductScreen(
    product: ProductEntity,
    viewModel: ProductViewModel,
    onBackClick: () -> Unit
) {

    var productName by remember {
        mutableStateOf(product.productName)
    }

    var brand by remember {
        mutableStateOf(product.brand)
    }

    var description by remember {
        mutableStateOf(product.description)
    }

    var quantity by remember {
        mutableStateOf(product.quantity.toString())
    }

    var buyPrice by remember {
        mutableStateOf(product.buyPrice.toString())
    }

    var sellPrice by remember {
        mutableStateOf(product.sellPrice.toString())
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F7FA))
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        // BACK BUTTON

        Button(
            onClick = {
                onBackClick()
            },

            shape = RoundedCornerShape(14.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black
            )
        ) {

            Text(
                text = "← Back",
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // TITLE

        Text(
            text = "Edit Product",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Update inventory details",
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(30.dp))

        // PRODUCT NAME

        OutlinedTextField(
            value = productName,
            onValueChange = {
                productName = it
            },

            label = {
                Text("Product Name")
            },

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // BRAND

        OutlinedTextField(
            value = brand,
            onValueChange = {
                brand = it
            },

            label = {
                Text("Brand")
            },

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // DESCRIPTION

        OutlinedTextField(
            value = description,
            onValueChange = {
                description = it
            },

            label = {
                Text("Description")
            },

            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp),

            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // QUANTITY

        OutlinedTextField(
            value = quantity,
            onValueChange = {
                quantity = it
            },

            label = {
                Text("Quantity")
            },

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // BUY PRICE

        OutlinedTextField(
            value = buyPrice,
            onValueChange = {
                buyPrice = it
            },

            label = {
                Text("Buy Price")
            },

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // SELL PRICE

        OutlinedTextField(
            value = sellPrice,
            onValueChange = {
                sellPrice = it
            },

            label = {
                Text("Sell Price")
            },

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(30.dp))

        // UPDATE BUTTON

        Button(
            onClick = {

                val updatedProduct = product.copy(

                    productName = productName,

                    brand = brand,

                    description = description,

                    quantity = quantity.toIntOrNull() ?: 0,

                    buyPrice = buyPrice.toDoubleOrNull() ?: 0.0,

                    sellPrice = sellPrice.toDoubleOrNull() ?: 0.0
                )

                viewModel.updateProduct(updatedProduct)

                onBackClick()
            },

            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),

            shape = RoundedCornerShape(18.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF1FA2FF)
            )
        ) {

            Text(
                text = "Update Product",
                fontSize = 18.sp,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(80.dp))
    }
}