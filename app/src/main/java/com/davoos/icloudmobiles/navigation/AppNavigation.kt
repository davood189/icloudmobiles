package com.davoos.icloudmobiles.navigation

import androidx.compose.runtime.*
import com.davoos.icloudmobiles.database.ProductEntity
import com.davoos.icloudmobiles.database.UserEntity
import com.davoos.icloudmobiles.viewmodel.CartViewModel
import com.davoos.icloudmobiles.viewmodel.ProductViewModel
import com.davoos.icloudmobiles.viewmodel.RepairViewModel
import com.davoos.icloudmobiles.viewmodel.SaleViewModel
import com.davoos.icloudmobiles.viewmodel.UserViewModel

@Composable
fun AppNavigation(

    viewModel: ProductViewModel,

    repairViewModel: RepairViewModel,

    saleViewModel: SaleViewModel,

    userViewModel: UserViewModel

) {

    // CART VIEWMODEL

    val cartViewModel = remember {

        CartViewModel()
    }

    // CURRENT SCREEN

    var currentScreen by remember {

        mutableStateOf(
            "role_selection"
        )
    }

    // SELECTED CATEGORY

    var selectedCategory by remember {

        mutableStateOf(
            "New Mobiles"
        )
    }

    // SELECTED PRODUCT

    var selectedProduct by remember {

        mutableStateOf<ProductEntity?>(
            null
        )
    }

    // SELECTED EMPLOYEE

    var selectedEmployee by remember {

        mutableStateOf("")
    }

    // CURRENT LOGGED-IN USER NAME

    var currentLoggedInUser by remember {

        mutableStateOf("")
    }

    // CURRENT EMPLOYEE OBJECT

    var currentEmployee by remember {

        mutableStateOf<UserEntity?>(
            null
        )
    }

    // OWNER CHECK

    val isOwner =

        currentLoggedInUser == "OWNER"

    // AUTH NAVIGATION

    AuthNavigation(

        currentScreen =
            currentScreen,

        selectedEmployee =
            selectedEmployee,

        userViewModel =
            userViewModel,

        onScreenChange = {

            currentScreen = it
        },

        onEmployeeSelected = {

            selectedEmployee = it
        },

        onLoginSuccess = {

            currentLoggedInUser = it
        }
    )

    // LOAD CURRENT EMPLOYEE

    LaunchedEffect(currentLoggedInUser) {

        if (
            currentLoggedInUser.isNotEmpty()
            &&
            currentLoggedInUser != "OWNER"
        ) {

            currentEmployee =

                userViewModel
                    .getEmployeeByName(

                        currentLoggedInUser
                    )

        } else {

            currentEmployee = null
        }
    }

    // DASHBOARD NAVIGATION

    DashboardNavigation(

        currentScreen =
            currentScreen,

        isOwner =
            isOwner,

        userViewModel =
            userViewModel,

        repairViewModel =
            repairViewModel,

        currentEmployee =
            currentEmployee,

        onScreenChange = {

            currentScreen = it
        },

        onLogout = {

            currentLoggedInUser = ""

            currentEmployee = null
        }
    )

    // INVENTORY NAVIGATION

    InventoryNavigation(

        currentScreen =
            currentScreen,

        isOwner =
            isOwner,

        selectedCategory =
            selectedCategory,

        selectedProduct =
            selectedProduct,

        currentLoggedInUser =
            currentLoggedInUser,

        currentEmployee =
            currentEmployee,

        viewModel =
            viewModel,

        onScreenChange = {

            currentScreen = it
        },

        onCategorySelected = {

            selectedCategory = it
        },

        onProductSelected = {

            selectedProduct = it
        }
    )

    // SALES NAVIGATION

    SalesNavigation(

        currentScreen =
            currentScreen,

        isOwner =
            isOwner,

        currentLoggedInUser =
            currentLoggedInUser,

        currentEmployee =
            currentEmployee,

        viewModel =
            viewModel,

        saleViewModel =
            saleViewModel,

        cartViewModel =
            cartViewModel,

        userViewModel =
            userViewModel,

        onScreenChange = {

            currentScreen = it
        }
    )

    // REPAIR NAVIGATION

    RepairNavigation(

        currentScreen =
            currentScreen,

        isOwner =
            isOwner,

        currentEmployee =
            currentEmployee,

        repairViewModel =
            repairViewModel,

        userViewModel =
            userViewModel,

        onScreenChange = {

            currentScreen = it
        }
    )
}