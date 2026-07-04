package com.davoos.icloudmobiles.navigation

import androidx.compose.runtime.Composable
import com.davoos.icloudmobiles.screens.EmployeePatternScreen
import com.davoos.icloudmobiles.screens.OwnerPatternScreen
import com.davoos.icloudmobiles.screens.RoleSelectionScreen
import com.davoos.icloudmobiles.screens.SelectEmployeeScreen
import com.davoos.icloudmobiles.viewmodel.UserViewModel

@Composable
fun AuthNavigation(

    currentScreen: String,

    selectedEmployee: String,

    userViewModel: UserViewModel,

    onScreenChange: (String) -> Unit,

    onEmployeeSelected: (String) -> Unit,

    onLoginSuccess: (String) -> Unit

) {

    when (currentScreen) {

        // ROLE SELECTION

        "role_selection" -> RoleSelectionScreen(

            onOwnerClick = {

                onScreenChange(
                    "owner_pattern"
                )
            },

            onEmployeeClick = {

                onScreenChange(
                    "select_employee"
                )
            }
        )

        // SELECT EMPLOYEE

        "select_employee" -> SelectEmployeeScreen(

            userViewModel =
                userViewModel,

            onEmployeeSelected = {

                onEmployeeSelected(it)

                onScreenChange(
                    "employee_pattern"
                )
            }
        )

        // OWNER LOGIN

        "owner_pattern" -> OwnerPatternScreen(

            userViewModel =
                userViewModel,

            onSuccess = {

                onLoginSuccess(
                    "OWNER"
                )

                onScreenChange(
                    "dashboard"
                )
            }
        )

        // EMPLOYEE LOGIN

        "employee_pattern" -> EmployeePatternScreen(

            employeeName =
                selectedEmployee,

            userViewModel =
                userViewModel,

            onSuccess = {

                onLoginSuccess(
                    selectedEmployee
                )

                onScreenChange(
                    "employee_dashboard"
                )
            }
        )
    }
}