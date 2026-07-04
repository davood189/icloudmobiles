package com.davoos.icloudmobiles.navigation

import androidx.compose.runtime.Composable
import com.davoos.icloudmobiles.database.UserEntity
import com.davoos.icloudmobiles.screens.DashboardScreen
import com.davoos.icloudmobiles.screens.EmployeesScreen
import com.davoos.icloudmobiles.screens.RepairHistoryScreen
import com.davoos.icloudmobiles.viewmodel.RepairViewModel
import com.davoos.icloudmobiles.viewmodel.UserViewModel

@Composable
fun DashboardNavigation(

    currentScreen: String,

    isOwner: Boolean,

    userViewModel: UserViewModel,

    repairViewModel: RepairViewModel,

    currentEmployee: UserEntity?,

    onScreenChange: (String) -> Unit,

    onLogout: () -> Unit

) {

    when (currentScreen) {

        // OWNER DASHBOARD

        "dashboard" -> {

            DashboardScreen(

                isOwner = true,

                currentLoggedInUser =

                    "OWNER",

                onNavigate = { route ->

                    onScreenChange(route)
                },

                onLogout = {

                    onLogout()

                    onScreenChange(
                        "role_selection"
                    )
                }
            )
        }

        // EMPLOYEE DASHBOARD

        "employee_dashboard" -> {

            DashboardScreen(

                isOwner = false,

                currentLoggedInUser =

                    currentEmployee?.name
                        ?: "Employee",

                onNavigate = { route ->

                    onScreenChange(route)
                },

                onLogout = {

                    onLogout()

                    onScreenChange(
                        "role_selection"
                    )
                }
            )
        }

        // REPAIR HISTORY SCREEN

        "repair_history" -> {

            RepairHistoryScreen(

                repairViewModel =
                    repairViewModel,

                isOwner = isOwner,

                currentLoggedInUser =

                    if (isOwner)

                        "OWNER"

                    else

                        currentEmployee?.name
                            ?: "Employee",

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
                }
            )
        }

        // EMPLOYEES SCREEN

        "employees" -> {

            if (isOwner) {

                EmployeesScreen(

                    userViewModel =
                        userViewModel,

                    onBackClick = {

                        onScreenChange(
                            "dashboard"
                        )
                    }
                )
            }
        }
    }
}