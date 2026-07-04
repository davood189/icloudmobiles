package com.davoos.icloudmobiles.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.davoos.icloudmobiles.database.Repair
import com.davoos.icloudmobiles.database.RepairDao
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class RepairViewModel(

    private val repairDao: RepairDao

) : ViewModel() {

    // ALL REPAIRS

    val repairs = repairDao
        .getAllRepairs()
        .stateIn(

            scope = viewModelScope,

            started =
                SharingStarted
                    .WhileSubscribed(),

            initialValue =
                emptyList()
        )

    // ADD REPAIR

    fun addRepair(

        customerName: String,

        mobileNumber: String,

        phoneModel: String,

        issue: String,

        amount: String,

        assignedTechnician: String

    ) {

        viewModelScope.launch {

            val repair = Repair(

                customerName =
                    customerName,

                mobileNumber =
                    mobileNumber,

                phoneModel =
                    phoneModel,

                issue =
                    issue,

                amount =
                    amount,

                assignedTechnician =
                    assignedTechnician
            )

            repairDao.insertRepair(
                repair
            )
        }
    }

    // UPDATE FULL REPAIR

    fun updateRepair(

        repair: Repair

    ) {

        viewModelScope.launch {

            repairDao.updateRepair(
                repair
            )
        }
    }

    // UPDATE REPAIR STATUS

    fun updateRepairStatus(

        repair: Repair,

        newStatus: String

    ) {

        viewModelScope.launch {

            val updatedRepair =

                if (newStatus == "Completed") {

                    // SAVE COMPLETED TIME

                    repair.copy(

                        status =
                            newStatus,

                        completedAt =
                            System.currentTimeMillis()
                    )

                } else {

                    // REMOVE COMPLETED TIME
                    // IF REPAIR REOPENED

                    repair.copy(

                        status =
                            newStatus,

                        completedAt =
                            null
                    )
                }

            repairDao.updateRepair(
                updatedRepair
            )
        }
    }

    // TOTAL PENDING REPAIRS

    suspend fun getPendingRepairsCount():
            Int {

        return repairDao
            .getPendingRepairsCount()
    }

    // TOTAL COMPLETED REPAIRS

    suspend fun getCompletedRepairsCount():
            Int {

        return repairDao
            .getCompletedRepairsCount()
    }

    // TOTAL REPAIR REVENUE

    suspend fun getTotalRepairRevenue():
            Double {

        return repairDao
            .getTotalRepairRevenue()
            ?: 0.0
    }

    // TODAY COMPLETED REPAIRS

    suspend fun getTodayCompletedRepairs():
            Int {

        // START OF TODAY

        val startOfDay =

            System.currentTimeMillis() -
                    (24 * 60 * 60 * 1000)

        return repairDao
            .getTodayCompletedRepairs(
                startOfDay
            )
    }
}