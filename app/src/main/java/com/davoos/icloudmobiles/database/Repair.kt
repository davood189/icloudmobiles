package com.davoos.icloudmobiles.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "repairs")
data class Repair(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    // CUSTOMER DETAILS

    val customerName: String,

    val mobileNumber: String,

    // DEVICE DETAILS

    val phoneModel: String,

    // ISSUE DETAILS

    val issue: String,

    // REPAIR AMOUNT

    val amount: String,

    // REPAIR STATUS

    val status: String = "Pending",

    // ASSIGNED TECHNICIAN

    val assignedTechnician: String = "",

    // CREATED TIME

    val createdAt: Long =
        System.currentTimeMillis(),

    // COMPLETED TIME

    val completedAt: Long? = null
)