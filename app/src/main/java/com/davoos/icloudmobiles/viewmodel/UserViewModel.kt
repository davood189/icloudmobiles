package com.davoos.icloudmobiles.viewmodel

import androidx.lifecycle.ViewModel
import com.davoos.icloudmobiles.database.UserDao
import com.davoos.icloudmobiles.database.UserEntity

class UserViewModel(

    private val userDao: UserDao

) : ViewModel() {

    // CREATE OWNER

    suspend fun createOwner(

        pattern: String

    ) {

        val existingOwner =

            userDao.getUserByRole(
                "OWNER"
            )

        if (existingOwner == null) {

            userDao.insertUser(

                UserEntity(

                    name = "Owner",

                    role = "OWNER",

                    pattern = pattern
                )
            )
        }
    }

    // LOGIN OWNER

    suspend fun loginOwner(

        pattern: String

    ): Boolean {

        val user =

            userDao.loginWithPattern(

                role = "OWNER",

                pattern = pattern
            )

        return user != null
    }

    // OWNER EXISTS

    suspend fun ownerExists(): Boolean {

        return userDao
            .getUserByRole(
                "OWNER"
            ) != null
    }

    // CREATE EMPLOYEE

    suspend fun createEmployee(

        name: String,

        phone: String,

        employeeType: String

    ) {

        userDao.insertUser(

            UserEntity(

                name =
                    name.trim(),

                // SYSTEM ROLE

                role =
                    "EMPLOYEE",

                // EMPLOYEE TYPE

                employeeType =
                    employeeType,

                // LOGIN PATTERN

                pattern = "",

                // CONTACT

                phone =
                    phone.trim(),

                // PERFORMANCE

                todaySales =
                    0.0,

                repairsDone =
                    0,

                // ATTENDANCE

                isPresent =
                    false,

                // ACCESS

                isActive =
                    true
            )
        )
    }

    // LOGIN EMPLOYEE

    suspend fun loginEmployee(

        name: String,

        pattern: String

    ): Boolean {

        val user =

            userDao.loginEmployeeByName(

                name = name,

                pattern = pattern
            )

        return user != null
    }

    // GET EMPLOYEE

    suspend fun getEmployeeByName(

        name: String

    ): UserEntity? {

        return userDao
            .getEmployeeByName(name)
    }

    // UPDATE EMPLOYEE PATTERN

    suspend fun updateEmployeePattern(

        name: String,

        pattern: String

    ) {

        userDao.updateEmployeePattern(

            name = name,

            pattern = pattern
        )
    }

    // STOP EMPLOYEE ACCESS

    suspend fun stopEmployeeAccess(

        name: String

    ) {

        userDao.stopEmployeeAccess(
            name
        )
    }

    // ENABLE EMPLOYEE ACCESS

    suspend fun enableEmployeeAccess(

        name: String

    ) {

        userDao.enableEmployeeAccess(
            name
        )
    }

    // EMPLOYEE EXISTS

    suspend fun employeeExists(): Boolean {

        return userDao
            .getUserByRole(
                "EMPLOYEE"
            ) != null
    }

    // GET ALL EMPLOYEES

    suspend fun getAllEmployees():

            List<UserEntity> {

        return userDao.getAllEmployees()
    }
}