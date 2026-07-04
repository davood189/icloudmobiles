package com.davoos.icloudmobiles.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.davoos.icloudmobiles.components.repairs.RepairCard
import com.davoos.icloudmobiles.components.repairs.RepairFilterChips
import com.davoos.icloudmobiles.components.repairs.RepairHeaderCard
import com.davoos.icloudmobiles.components.repairs.RepairStatsRow
import com.davoos.icloudmobiles.viewmodel.RepairViewModel

@Composable
fun RepairScreen(

    repairViewModel: RepairViewModel,

    onBackClick: () -> Unit,

    onAddRepairClick: () -> Unit

) {

    // PHONE BACK BUTTON

    BackHandler {
        onBackClick()
    }

    // ALL REPAIRS

    val repairs by repairViewModel
        .repairs
        .collectAsState()

    // FILTER STATE

    var selectedFilter by remember {

        mutableStateOf("All")
    }

    // FILTERED REPAIRS

    val filteredRepairs =

        if (selectedFilter == "All") {

            repairs

        } else {

            repairs.filter {

                it.status ==
                        selectedFilter
            }
        }

    // REPAIR COUNTS

    val pendingCount =

        repairs.count {
            it.status == "Pending"
        }

    val workingCount =

        repairs.count {
            it.status == "Working"
        }

    val completedCount =

        repairs.count {
            it.status == "Completed"
        }

    val deliveredCount =

        repairs.count {
            it.status == "Delivered"
        }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF6F7FB))
    ) {

        // TOP SECTION

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 16.dp,
                    vertical = 10.dp
                )
        ) {

            // HEADER CARD

            RepairHeaderCard(

                repairCount =
                    repairs.size,

                onAddRepairClick = {

                    onAddRepairClick()
                }
            )

            Spacer(
                modifier =
                    Modifier.height(12.dp)
            )

            // REPAIR STATS

            RepairStatsRow(

                pendingCount =
                    pendingCount,

                workingCount =
                    workingCount,

                completedCount =
                    completedCount,

                deliveredCount =
                    deliveredCount
            )

            Spacer(
                modifier =
                    Modifier.height(12.dp)
            )

            // FILTER CHIPS

            Box(
                modifier =
                    Modifier.fillMaxWidth()
            ) {

                RepairFilterChips(

                    selectedFilter =
                        selectedFilter,

                    onFilterSelected = {
                            filter ->

                        selectedFilter =
                            filter
                    }
                )
            }
        }

        // EMPTY STATE

        if (filteredRepairs.isEmpty()) {

            Box(
                modifier = Modifier
                    .fillMaxSize(),

                contentAlignment =
                    Alignment.Center
            ) {

                Column(
                    horizontalAlignment =
                        Alignment.CenterHorizontally
                ) {

                    Text(
                        text =
                            "No Repair Jobs",

                        style =
                            MaterialTheme
                                .typography
                                .titleMedium
                    )

                    Spacer(
                        modifier =
                            Modifier.height(6.dp)
                    )

                    Text(
                        text =
                            "No repairs found in this category",

                        style =
                            MaterialTheme
                                .typography
                                .bodySmall,

                        color = Color.Gray
                    )
                }
            }

        } else {

            // REPAIR LIST

            LazyColumn(

                modifier =
                    Modifier.weight(1f),

                contentPadding =
                    PaddingValues(
                        bottom = 12.dp
                    )
            ) {

                items(filteredRepairs) { repair ->

                    RepairCard(

                        repair = repair,

                        onStatusUpdate = {
                                newStatus ->

                            repairViewModel
                                .updateRepairStatus(

                                    repair =
                                        repair,

                                    newStatus =
                                        newStatus
                                )
                        }
                    )
                }
            }
        }
    }
}