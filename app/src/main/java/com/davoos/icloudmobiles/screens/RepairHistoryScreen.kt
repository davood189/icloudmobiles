package com.davoos.icloudmobiles.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.davoos.icloudmobiles.components.repairs.RepairCard
import com.davoos.icloudmobiles.components.repairs.RepairHistoryHeader
import com.davoos.icloudmobiles.viewmodel.RepairViewModel

@Composable
fun RepairHistoryScreen(

    repairViewModel: RepairViewModel,

    isOwner: Boolean,

    currentLoggedInUser: String,

    onBackClick: () -> Unit

) {

    // ANDROID BACK BUTTON

    BackHandler {

        onBackClick()
    }

    // ALL REPAIRS

    val repairs by repairViewModel
        .repairs
        .collectAsState()

    // FILTER REPAIRS

    val filteredRepairs = repairs.filter { repair ->

        // ONLY COMPLETED & DELIVERED

        val isHistoryRepair =

            repair.status == "Completed"
                    ||
                    repair.status == "Delivered"

        if (isOwner) {

            isHistoryRepair

        } else {

            isHistoryRepair
                    &&
                    repair.assignedTechnician ==
                    currentLoggedInUser
        }
    }

    // COMPLETED COUNT

    val completedCount =

        filteredRepairs.count {

            it.status == "Completed"
        }

    // DELIVERED COUNT

    val deliveredCount =

        filteredRepairs.count {

            it.status == "Delivered"
        }

    Column(

        modifier = Modifier
            .fillMaxSize()
    ) {

        // BEAUTIFUL HEADER

        RepairHistoryHeader(

            completedCount =
                completedCount,

            deliveredCount =
                deliveredCount
        )

        Spacer(
            modifier =
                Modifier.height(4.dp)
        )

        // EMPTY STATE

        if (filteredRepairs.isEmpty()) {

            Column(

                modifier = Modifier
                    .fillMaxSize(),

                verticalArrangement =
                    Arrangement.Center
            ) {

                Text(

                    text =
                        "No Repair History Found",

                    modifier = Modifier
                        .fillMaxWidth(),

                    style =
                        MaterialTheme
                            .typography
                            .titleMedium,

                    color = Color.Gray,

                    fontWeight =
                        FontWeight.SemiBold
                )
            }

        } else {

            // REPAIR HISTORY LIST

            LazyColumn(

                contentPadding =
                    PaddingValues(
                        bottom = 20.dp
                    )

            ) {

                items(filteredRepairs) { repair ->

                    RepairCard(

                        repair = repair,

                        onStatusUpdate = {
                            // HISTORY SCREEN
                            // NO STATUS UPDATE
                        }
                    )
                }
            }
        }
    }
}