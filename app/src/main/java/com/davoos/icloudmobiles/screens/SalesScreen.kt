package com.davoos.icloudmobiles.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.davoos.icloudmobiles.components.inventory.CompactProductCard
import com.davoos.icloudmobiles.components.sales.SalesBottomBar
import com.davoos.icloudmobiles.components.sales.SalesHeader
import com.davoos.icloudmobiles.database.ProductEntity
import com.davoos.icloudmobiles.viewmodel.CartViewModel
import com.davoos.icloudmobiles.viewmodel.ProductViewModel
import com.davoos.icloudmobiles.viewmodel.SaleViewModel

@Composable
fun SalesScreen(

    productViewModel: ProductViewModel,

    saleViewModel: SaleViewModel,

    cartViewModel: CartViewModel,

    onBackToDashboard: () -> Unit,

    onOpenCart: () -> Unit

) {

    // SEARCH

    var searchText by remember {

        mutableStateOf("")
    }

    // CATEGORY

    var selectedCategory by remember {

        mutableStateOf("All")
    }

    // SELECTED PRODUCT

    var selectedProduct by remember {

        mutableStateOf<ProductEntity?>(null)
    }

    // QUANTITY

    var quantitySold by remember {

        mutableStateOf("1")
    }

    // CUSTOM PRICE

    var customSellingPrice by remember {

        mutableStateOf("")
    }

    // SNACKBAR

    val snackbarHostState = remember {

        SnackbarHostState()
    }

    // BACK HANDLER

    BackHandler {

        if (selectedProduct != null) {

            selectedProduct = null

        } else {

            onBackToDashboard()
        }
    }

    // FILTER PRODUCTS

    val filteredProducts =

        productViewModel.products.filter { product ->

            val matchesSearch =

                product.productName.contains(

                    searchText,

                    ignoreCase = true
                )

            val matchesCategory =

                when (selectedCategory) {

                    "All" -> true

                    "New" ->

                        product.category ==
                                "New Mobiles"

                    "Used" ->

                        product.category ==
                                "Used Mobiles"

                    "Accessories" ->

                        product.category ==
                                "Accessories"

                    "Others" ->

                        product.category ==
                                "Others"

                    else -> true
                }

            matchesSearch &&
                    matchesCategory
        }

    Scaffold(

        snackbarHost = {

            SnackbarHost(

                hostState =
                    snackbarHostState
            )
        }

    ) { padding ->

        Box(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)

        ) {

            // MAIN CONTENT

            Column(

                modifier = Modifier
                    .fillMaxSize()

            ) {

                // HEADER

                SalesHeader(

                    totalProducts =
                        filteredProducts.size,

                    searchText =
                        searchText,

                    selectedCategory =
                        selectedCategory,

                    onSearchChange = {

                        searchText = it
                    },

                    onCategorySelected = {

                        selectedCategory = it
                    }
                )

                // PRODUCT LIST

                LazyColumn(

                    modifier = Modifier
                        .fillMaxSize(),

                    verticalArrangement =
                        Arrangement.spacedBy(12.dp),

                    contentPadding =
                        PaddingValues(

                            start = 16.dp,
                            end = 16.dp,
                            top = 16.dp,
                            bottom = 120.dp
                        )

                ) {

                    items(filteredProducts) { product ->

                        CompactProductCard(

                            product = product,

                            selected =

                                selectedProduct?.id ==
                                        product.id,

                            onClick = {

                                selectedProduct =
                                    product

                                customSellingPrice =

                                    product.sellPrice
                                        .toString()
                            }
                        )
                    }
                }
            }

            // FLOATING SALES POPUP

            if (selectedProduct != null) {

                Box(

                    modifier = Modifier
                        .align(
                            Alignment.BottomCenter
                        )
                        .padding(12.dp)

                ) {

                    SalesBottomBar(

                        selectedProduct =
                            selectedProduct,

                        quantitySold =
                            quantitySold,

                        customSellingPrice =
                            customSellingPrice,

                        onPriceChange = {

                            customSellingPrice = it
                        },

                        onIncreaseQty = {

                            quantitySold =

                                (
                                        quantitySold.toInt()
                                                + 1
                                        ).toString()
                        },

                        onDecreaseQty = {

                            if (

                                quantitySold.toInt()
                                > 1

                            ) {

                                quantitySold =

                                    (
                                            quantitySold.toInt()
                                                    - 1
                                            ).toString()
                            }
                        },

                        onSellClick = {

                            selectedProduct?.let { product ->

                                cartViewModel.addToCart(

                                    product = product,

                                    quantity =
                                        quantitySold.toInt(),

                                    customPrice =

                                        customSellingPrice
                                            .toDoubleOrNull()

                                            ?: product.sellPrice
                                )

                                // RESET UI

                                selectedProduct = null

                                quantitySold = "1"

                                customSellingPrice = ""
                            }
                        },

                        onClose = {

                            selectedProduct = null
                        }
                    )
                }
            }

            // FLOATING CART BUTTON

            if (

                cartViewModel.cartItems
                    .isNotEmpty()

            ) {

                Box(

                    modifier = Modifier
                        .align(
                            Alignment.BottomEnd
                        )
                        .padding(

                            end = 16.dp,
                            bottom = 100.dp
                        )

                ) {

                    Button(

                        onClick = {

                            onOpenCart()
                        }

                    ) {

                        Text(

                            text =

                                "🛒 ${
                                    cartViewModel
                                        .getTotalItems()
                                } | ₹${
                                    cartViewModel
                                        .getTotalPrice()
                                        .toInt()
                                }"
                        )
                    }
                }
            }
        }
    }
}