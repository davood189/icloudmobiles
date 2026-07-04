package com.davoos.icloudmobiles.navigation

import androidx.compose.runtime.Composable
import com.davoos.icloudmobiles.screens.CartScreen
import com.davoos.icloudmobiles.screens.CheckoutScreen
import com.davoos.icloudmobiles.screens.SalesHistoryScreen
import com.davoos.icloudmobiles.screens.SalesScreen
import com.davoos.icloudmobiles.viewmodel.CartViewModel
import com.davoos.icloudmobiles.viewmodel.ProductViewModel
import com.davoos.icloudmobiles.viewmodel.SaleViewModel

@Composable
fun SalesNavigation(

    currentScreen: String,

    isOwner: Boolean,

    currentLoggedInUser: String,

    currentEmployee: Any?,

    viewModel: ProductViewModel,

    onScreenChange: (String) -> Unit,

    saleViewModel: SaleViewModel,

    cartViewModel: CartViewModel,

    userViewModel: Any? = null

) {

    // SALES SCREEN

    if (currentScreen == "sales") {

        SalesScreen(

            productViewModel =
                viewModel,

            saleViewModel =
                saleViewModel,

            cartViewModel =
                cartViewModel,

            onBackToDashboard = {

                onScreenChange(
                    "dashboard"
                )
            },

            onOpenCart = {

                onScreenChange(
                    "cart"
                )
            }
        )
    }

    // CART SCREEN

    if (currentScreen == "cart") {

        CartScreen(

            cartViewModel =
                cartViewModel,

            onBack = {

                onScreenChange(
                    "sales"
                )
            },

            onCheckout = {

                onScreenChange(
                    "checkout"
                )
            }
        )
    }

    // CHECKOUT SCREEN

    if (currentScreen == "checkout") {

        CheckoutScreen(

            cartViewModel =
                cartViewModel,

            onBack = {

                onScreenChange(
                    "cart"
                )
            },

            onCompleteSale = {

                    customerName,
                    customerPhone,
                    paymentMethod ->

                // COMPLETE SALE

                saleViewModel.completeSale(

                    cartItems =
                        cartViewModel.cartItems,

                    customerName =
                        customerName,

                    customerPhone =
                        customerPhone,

                    paymentMethod =
                        paymentMethod,

                    employeeName =
                        currentLoggedInUser,

                    onUpdateStock = {

                            product,
                            newQuantity ->

                        viewModel.updateProductStock(

                            product =
                                product,

                            newQuantity =
                                newQuantity
                        )
                    },

                    onSaleCompleted = {

                        // CLEAR CART

                        cartViewModel.clearCart()

                        // GO BACK TO SALES

                        onScreenChange(
                            "sales"
                        )
                    }
                )
            }
        )
    }

    // SALES HISTORY SCREEN

    if (currentScreen == "sales_history") {

        SalesHistoryScreen(

            saleViewModel =
                saleViewModel,

            isOwner =
                isOwner,

            currentLoggedInUser =
                currentLoggedInUser,

            onBack = {

                onScreenChange(
                    "dashboard"
                )
            }
        )
    }
}