package com.davoos.icloudmobiles.components.common

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun BottomNavBar(

    onHomeClick: () -> Unit = {},

    onCustomersClick: () -> Unit = {},

    onSuppliersClick: () -> Unit = {},

    onEmployeesClick: () -> Unit = {}
) {

    NavigationBar(
        containerColor = Color.White
    ) {

        // HOME

        NavigationBarItem(
            selected = true,

            onClick = {
                onHomeClick()
            },

            icon = {
                Icon(Icons.Default.Home, contentDescription = null)
            },

            label = {
                Text("Home")
            }
        )

        // CUSTOMERS

        NavigationBarItem(
            selected = false,

            onClick = {
                onCustomersClick()
            },

            icon = {
                Icon(Icons.Default.Person, contentDescription = null)
            },

            label = {
                Text("Customers")
            }
        )

        // SUPPLIERS

        NavigationBarItem(
            selected = false,

            onClick = {
                onSuppliersClick()
            },

            icon = {
                Icon(Icons.Default.ShoppingCart, contentDescription = null)
            },

            label = {
                Text("Suppliers")
            }
        )

        // EMPLOYEES

        NavigationBarItem(
            selected = false,

            onClick = {
                onEmployeesClick()
            },

            icon = {
                Icon(Icons.Default.Person, contentDescription = null)
            },

            label = {
                Text("Employees")
            }
        )
    }
}