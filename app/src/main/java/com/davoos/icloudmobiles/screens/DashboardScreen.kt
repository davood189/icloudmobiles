package com.davoos.icloudmobiles.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Inventory
import androidx.compose.material.icons.filled.PointOfSale
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.davoos.icloudmobiles.components.dashboard.AnalyticsHeaderCard
import com.davoos.icloudmobiles.components.dashboard.DashboardMenuCard
import com.davoos.icloudmobiles.components.dashboard.HeaderSection

@Composable
fun DashboardScreen(

    isOwner: Boolean,

    currentLoggedInUser: String,

    onNavigate: (String) -> Unit,

    onLogout: () -> Unit

) {

    // ANDROID SYSTEM BACK BUTTON

    BackHandler {

        onLogout()
    }

    val dashboardItems = mutableListOf(

        DashboardItem(

            title = "Add Stock",

            icon = Icons.Default.Inventory,

            color = Color(0xFF1BCE6F),

            route = "stock_category"
        ),

        DashboardItem(

            title = "Inventory",

            icon = Icons.Default.Inventory,

            color = Color(0xFF1FA2FF),

            route = "inventory"
        ),

        DashboardItem(

            title = "Sales",

            icon = Icons.Default.PointOfSale,

            color = Color(0xFFFF9800),

            route = "sales"
        ),

        DashboardItem(

            title = "Sales History",

            icon = Icons.Default.History,

            color = Color(0xFF7C4DFF),

            route = "sales_history"
        ),

        DashboardItem(

            title = "Repairs",

            icon = Icons.Default.Build,

            color = Color(0xFFE91E63),

            route = "repair"
        ),

        DashboardItem(

            title = "Settings",

            icon = Icons.Default.Settings,

            color = Color(0xFF607D8B),

            route = "settings"
        ),
                DashboardItem(

                title = "Repair History",

        icon = Icons.Default.History,

        color = Color(0xFF009688),

        route = "repair_history"
    ),
    )

    // OWNER ONLY FEATURES

    if (isOwner) {

        dashboardItems.add(

            DashboardItem(

                title = "Employees",

                icon = Icons.Default.Groups,

                color = Color(0xFF9C27B0),

                route = "employees"
            )
        )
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

            HeaderSection()

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            // OWNER ANALYTICS

            if (isOwner) {

                AnalyticsHeaderCard(

                    totalRevenue =
                        "₹25,000",

                    pendingRepairs =
                        "4"
                )

                Spacer(
                    modifier = Modifier.height(18.dp)
                )
            }

            // DASHBOARD MENU GRID

            LazyVerticalGrid(

                columns =
                    GridCells.Fixed(2),

                modifier = Modifier
                    .fillMaxWidth(),

                contentPadding =
                    PaddingValues(16.dp),

                verticalArrangement =
                    Arrangement.spacedBy(16.dp),

                horizontalArrangement =
                    Arrangement.spacedBy(16.dp)

            ) {

                items(dashboardItems) { item ->

                    DashboardMenuCard(

                        title = item.title,

                        icon = item.icon,

                        color = item.color,

                        onClick = {

                            onNavigate(
                                item.route
                            )
                        }
                    )
                }
            }
        }
    }
}

// DASHBOARD ITEM MODEL

data class DashboardItem(

    val title: String,

    val icon: ImageVector,

    val color: Color,

    val route: String
)