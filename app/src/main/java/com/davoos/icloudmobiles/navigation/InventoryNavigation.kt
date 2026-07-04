package com.davoos.icloudmobiles.navigation

import androidx.compose.runtime.Composable
import com.davoos.icloudmobiles.database.ProductEntity
import com.davoos.icloudmobiles.database.UserEntity
import com.davoos.icloudmobiles.screens.AddStockScreen
import com.davoos.icloudmobiles.screens.EditProductScreen
import com.davoos.icloudmobiles.screens.InventoryScreen
import com.davoos.icloudmobiles.screens.StockCategoryScreen
import com.davoos.icloudmobiles.viewmodel.ProductViewModel

@Composable
fun InventoryNavigation(

    currentScreen: String,

    isOwner: Boolean,

    selectedCategory: String,

    selectedProduct: ProductEntity?,

    currentLoggedInUser: String,

    currentEmployee: UserEntity?,

    viewModel: ProductViewModel,

    onScreenChange: (String) -> Unit,

    onCategorySelected: (String) -> Unit,

    onProductSelected: (ProductEntity) -> Unit

) {

    // INVENTORY SCREEN

    if (

        currentScreen ==
        "inventory"

    ) {

        InventoryScreen(

            viewModel =
                viewModel,

            onBackClick = {

                if (isOwner) {

                    onScreenChange(
                        "dashboard"
                    )

                } else {

                    onScreenChange(
                        "employee_dashboard"
                    )
                }
            },

            onEditClick = { product ->

                onProductSelected(
                    product
                )

                onScreenChange(
                    "product_details"
                )
            }
        )
    }

    // STOCK CATEGORY SCREEN

    if (

        currentScreen ==
        "stock_category"

    ) {

        StockCategoryScreen(

            onBackClick = {

                if (isOwner) {

                    onScreenChange(
                        "dashboard"
                    )

                } else {

                    onScreenChange(
                        "employee_dashboard"
                    )
                }
            },

            // NEW MOBILES

            onNewMobilesClick = {

                onCategorySelected(
                    "New Mobiles"
                )

                onScreenChange(
                    "add_stock"
                )
            },

            // SECOND HAND

            onSecondHandMobilesClick = {

                onCategorySelected(
                    "Second Hand Mobiles"
                )

                onScreenChange(
                    "add_stock"
                )
            },

            // ACCESSORIES

            onAccessoriesClick = {

                onCategorySelected(
                    "Accessories"
                )

                onScreenChange(
                    "add_stock"
                )
            },

            // OTHERS

            onOthersClick = {

                onCategorySelected(
                    "Others"
                )

                onScreenChange(
                    "add_stock"
                )
            }
        )
    }

    // ADD STOCK SCREEN

    if (

        currentScreen ==
        "add_stock"

    ) {

        AddStockScreen(

            category =
                selectedCategory,

            viewModel =
                viewModel,

            currentUser =
                currentLoggedInUser,

            currentEmployee =
                currentEmployee,

            onBackClick = {

                onScreenChange(
                    "stock_category"
                )
            }
        )
    }

    // PRODUCT DETAILS SCREEN

    if (

        currentScreen ==
        "product_details"

    ) {

        selectedProduct?.let { product ->

            EditProductScreen(

                product = product,

                viewModel =
                    viewModel,

                onBackClick = {

                    onScreenChange(
                        "inventory"
                    )
                }
            )
        }
    }
}