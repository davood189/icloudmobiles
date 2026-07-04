package com.davoos.icloudmobiles.utils

import com.davoos.icloudmobiles.database.UserEntity

object AccessUtils {

    // FULL ACCESS CHECK

    fun hasFullAccess(

        employee: UserEntity?,

        isOwner: Boolean

    ): Boolean {

        // OWNER ALWAYS HAS ACCESS

        if (isOwner) {

            return true
        }

        // EMPLOYEE ACCESS

        return employee?.isActive == true
    }

    // READ ONLY CHECK

    fun isReadOnly(

        employee: UserEntity?,

        isOwner: Boolean

    ): Boolean {

        // OWNER NEVER READ ONLY

        if (isOwner) {

            return false
        }

        return employee?.isActive == false
    }
}