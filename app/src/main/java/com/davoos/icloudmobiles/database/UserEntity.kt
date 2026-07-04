package com.davoos.icloudmobiles.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "users"
)
data class UserEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    // BASIC INFO

    val name: String,

    // SYSTEM ROLE

    // OWNER
    // EMPLOYEE

    val role: String,

    // EMPLOYEE TYPE

    // Sales
    // Technician
    // Others

    val employeeType: String = "",

    // LOGIN PATTERN

    val pattern: String,

    // CONTACT INFO

    val phone: String = "",

    // SALES PERFORMANCE

    val todaySales: Double = 0.0,

    // REPAIR PERFORMANCE

    val repairsDone: Int = 0,

    // ATTENDANCE

    val isPresent: Boolean = false,

    // ACCESS CONTROL
    // TRUE  = CAN USE APP
    // FALSE = ACCESS BLOCKED

    val isActive: Boolean = true
)