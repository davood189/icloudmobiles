package com.davoos.icloudmobiles.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface RepairDao {

    // ADD REPAIR

    @Insert
    suspend fun insertRepair(

        repair: Repair

    )

    // UPDATE REPAIR

    @Update
    suspend fun updateRepair(

        repair: Repair

    )

    // GET ALL REPAIRS

    @Query(
        "SELECT * FROM repairs ORDER BY id DESC"
    )
    fun getAllRepairs():
            Flow<List<Repair>>

    // GET REPAIRS BY STATUS

    @Query(
        "SELECT * FROM repairs WHERE status = :status ORDER BY id DESC"
    )
    fun getRepairsByStatus(

        status: String

    ): Flow<List<Repair>>

    // GET REPAIRS BY TECHNICIAN

    @Query(
        "SELECT * FROM repairs WHERE assignedTechnician = :technician ORDER BY id DESC"
    )
    fun getRepairsByTechnician(

        technician: String

    ): Flow<List<Repair>>

    // TOTAL PENDING REPAIRS

    @Query(
        "SELECT COUNT(*) FROM repairs WHERE status = 'Pending'"
    )
    suspend fun getPendingRepairsCount():
            Int

    // TOTAL COMPLETED REPAIRS

    @Query(
        "SELECT COUNT(*) FROM repairs WHERE status = 'Completed'"
    )
    suspend fun getCompletedRepairsCount():
            Int

    // TOTAL REPAIR REVENUE

    @Query(
        "SELECT SUM(CAST(amount AS REAL)) FROM repairs WHERE status = 'Completed'"
    )
    suspend fun getTotalRepairRevenue():
            Double?

    // TODAY COMPLETED REPAIRS

    @Query(
        "SELECT COUNT(*) FROM repairs " +
                "WHERE status = 'Completed' " +
                "AND completedAt IS NOT NULL " +
                "AND completedAt >= :startOfDay"
    )
    suspend fun getTodayCompletedRepairs(

        startOfDay: Long

    ): Int
}