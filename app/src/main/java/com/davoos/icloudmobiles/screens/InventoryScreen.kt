package com.davoos.icloudmobiles.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.davoos.icloudmobiles.viewmodel.ProductViewModel
import com.davoos.icloudmobiles.database.ProductEntity

@Composable
fun InventoryScreen(
    viewModel: ProductViewModel,
    onBackClick: () -> Unit,
    onEditClick: (ProductEntity) -> Unit
) {

    // PHONE BACK BUTTON

    BackHandler {
        onBackClick()
    }

    val products = viewModel.products

    val totalProducts = products.size

    val totalStockValue = products.sumOf {

        it.sellPrice * it.quantity
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF6F7FB))
    ) {

        // HEADER

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 16.dp,
                    vertical = 10.dp
                )
        ) {

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Inventory",

                fontSize = 28.sp,

                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(3.dp))

            Text(
                text = "$totalProducts products",

                fontSize = 12.sp,

                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(14.dp))

            // SUMMARY CARDS

            Row(
                horizontalArrangement =
                    Arrangement.spacedBy(10.dp)
            ) {

                MiniSummaryCard(
                    title = "Products",
                    value = "$totalProducts",
                    color = Color(0xFF2EA7FF),
                    modifier = Modifier.weight(1f)
                )

                MiniSummaryCard(
                    title = "Stock Value",
                    value = "₹${totalStockValue.toInt()}",
                    color = Color(0xFF22C55E),
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // PRODUCT LIST

        if (products.isEmpty()) {

            Box(
                modifier = Modifier.fillMaxSize(),

                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = "No products available",

                    color = Color.Gray,

                    fontSize = 15.sp
                )
            }

        } else {

            LazyColumn(
                modifier = Modifier.weight(1f),

                contentPadding = PaddingValues(
                    horizontal = 16.dp,
                    vertical = 4.dp
                ),

                verticalArrangement =
                    Arrangement.spacedBy(8.dp)
            ) {

                items(products) { product ->

                    CompactInventoryCard(
                        product = product,

                        onEditClick = {
                            onEditClick(product)
                        },

                        onDeleteClick = {
                            viewModel.deleteProduct(product)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun MiniSummaryCard(
    title: String,
    value: String,
    color: Color,
    modifier: Modifier = Modifier
) {

    Card(
        modifier = modifier,

        shape = RoundedCornerShape(20.dp),

        colors = CardDefaults.cardColors(
            containerColor = color
        )
    ) {

        Column(
            modifier = Modifier.padding(14.dp)
        ) {

            Text(
                text = title,

                color = Color.White,

                fontSize = 11.sp
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = value,

                color = Color.White,

                fontSize = 20.sp,

                fontWeight = FontWeight.Bold,

                maxLines = 1,

                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun CompactInventoryCard(
    product: ProductEntity,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit
) {

    // DELETE DIALOG STATE

    var showDeleteDialog by remember {
        mutableStateOf(false)
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onEditClick()
            },

        shape = RoundedCornerShape(20.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),

            verticalAlignment = Alignment.CenterVertically
        ) {

            // PRODUCT IMAGE

            AsyncImage(
                model = product.imagePath,

                contentDescription = "Product",

                modifier = Modifier.size(70.dp),

                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(10.dp))

            // PRODUCT DETAILS

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = product.productName,

                    maxLines = 1,

                    overflow = TextOverflow.Ellipsis,

                    fontWeight = FontWeight.Bold,

                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = product.brand,

                    fontSize = 11.sp,

                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text =
                        "${product.category} • Stock ${product.quantity}",

                    fontSize = 11.sp,

                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "₹${product.sellPrice}",

                    fontWeight = FontWeight.Bold,

                    fontSize = 15.sp,

                    color = Color(0xFF2EA7FF)
                )

                // SELLER DETAILS

                if (product.sellerName.isNotBlank()) {

                    Spacer(modifier = Modifier.height(3.dp))

                    Text(
                        text =
                            "Seller: ${product.sellerName}",

                        fontSize = 10.sp,

                        color = Color(0xFF9C27B0)
                    )
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            // ACTION BUTTONS

            Column(
                verticalArrangement =
                    Arrangement.spacedBy(6.dp)
            ) {

                // EDIT BUTTON

                Surface(
                    modifier = Modifier
                        .clickable {
                            onEditClick()
                        },

                    shape = RoundedCornerShape(10.dp),

                    color = Color(0xFF2EA7FF)
                ) {

                    Box(
                        modifier = Modifier.padding(
                            horizontal = 12.dp,
                            vertical = 6.dp
                        ),

                        contentAlignment = Alignment.Center
                    ) {

                        Text(
                            text = "Details",

                            color = Color.White,

                            fontSize = 11.sp,

                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                // DELETE BUTTON

                Surface(
                    modifier = Modifier
                        .clickable {
                            showDeleteDialog = true
                        },

                    shape = RoundedCornerShape(10.dp),

                    color = Color(0xFFFF5252)
                ) {

                    Box(
                        modifier = Modifier.padding(
                            horizontal = 12.dp,
                            vertical = 6.dp
                        ),

                        contentAlignment = Alignment.Center
                    ) {

                        Text(
                            text = "Delete",

                            color = Color.White,

                            fontSize = 11.sp,

                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }
    }

    // DELETE WARNING DIALOG

    if (showDeleteDialog) {

        AlertDialog(

            onDismissRequest = {
                showDeleteDialog = false
            },

            title = {

                Text(
                    text = "Delete Product"
                )
            },

            text = {

                Text(
                    text =
                        "Are you sure you want to delete this product?"
                )
            },

            confirmButton = {

                TextButton(
                    onClick = {

                        onDeleteClick()

                        showDeleteDialog = false
                    }
                ) {

                    Text(
                        text = "Delete",
                        color = Color.Red
                    )
                }
            },

            dismissButton = {

                TextButton(
                    onClick = {
                        showDeleteDialog = false
                    }
                ) {

                    Text("Cancel")
                }
            }
        )
    }
}