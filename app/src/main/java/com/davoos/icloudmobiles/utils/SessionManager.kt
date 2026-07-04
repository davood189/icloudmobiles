package com.davoos.icloudmobiles.utils

import androidx.compose.runtime.mutableStateOf
import com.davoos.icloudmobiles.database.UserEntity

object SessionManager {

    // LOGGED-IN USER NAME

    var currentUser =
        mutableStateOf("")

    // CURRENT EMPLOYEE

    var currentEmployee =
        mutableStateOf<UserEntity?>(
            null
        )

    // OWNER CHECK

    fun isOwner(): Boolean {

        return currentUser.value ==
                "OWNER"
    }

    // FULL ACCESS CHECK

    fun hasFullAccess(): Boolean {

        return currentEmployee.value
            ?.isActive == true

                ||

                isOwner()
    }

    // LOGOUT

    fun logout() {

        currentUser.value = ""

        currentEmployee.value = null
    }
}