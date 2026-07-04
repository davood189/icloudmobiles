package com.davoos.icloudmobiles.navigation

import androidx.compose.runtime.Composable
import com.davoos.icloudmobiles.database.UserEntity
import com.davoos.icloudmobiles.screens.AddRepairScreen
import com.davoos.icloudmobiles.screens.RepairScreen
import com.davoos.icloudmobiles.viewmodel.RepairViewModel
import com.davoos.icloudmobiles.viewmodel.UserViewModel

@Composable
fun RepairNavigation(

    currentScreen: String,

    isOwner: Boolean,

    // CURRENT EMPLOYEE

    currentEmployee: UserEntity?,

    repairViewModel: RepairViewModel,

    userViewModel: UserViewModel,

    onScreenChange: (String) -> Unit

) {

    when (currentScreen) {

        // REPAIR SCREEN

        "repair" -> RepairScreen(

            repairViewModel =
                repairViewModel,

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

            onAddRepairClick = {

                onScreenChange(
                    "add_repair"
                )
            }
        )

        // ADD REPAIR SCREEN

        "add_repair" -> AddRepairScreen(

            repairViewModel =
                repairViewModel,

            userViewModel =
                userViewModel,

            // FIXED

            currentEmployee =
                currentEmployee,

            onBackClick = {

                onScreenChange(
                    "repair"
                )
            }
        )
    }
}