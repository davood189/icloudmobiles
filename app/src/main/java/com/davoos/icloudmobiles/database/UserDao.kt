package com.davoos.icloudmobiles.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface UserDao {

    // INSERT USER

    @Insert
    suspend fun insertUser(

        user: UserEntity
    )

    // GET USER BY ROLE

    @Query(
        """
        SELECT * FROM users
        WHERE role = :role
        LIMIT 1
        """
    )
    suspend fun getUserByRole(

        role: String

    ): UserEntity?

    // GET ALL EMPLOYEES

    @Query(
        """
        SELECT * FROM users
        WHERE role = 'EMPLOYEE'
        """
    )
    suspend fun getAllEmployees():

            List<UserEntity>

    // GET EMPLOYEE BY NAME

    @Query(
        """
        SELECT * FROM users
        WHERE name = :name
        AND role = 'EMPLOYEE'
        LIMIT 1
        """
    )
    suspend fun getEmployeeByName(

        name: String

    ): UserEntity?

    // OWNER LOGIN

    @Query(
        """
        SELECT * FROM users
        WHERE role = :role
        AND pattern = :pattern
        LIMIT 1
        """
    )
    suspend fun loginWithPattern(

        role: String,

        pattern: String

    ): UserEntity?

    // EMPLOYEE LOGIN
    // BLOCKED EMPLOYEES CAN STILL LOGIN
    // ACCESS CONTROL IS HANDLED
    // USING AccessUtils

    @Query(
        """
        SELECT * FROM users
        WHERE name = :name
        AND role = 'EMPLOYEE'
        AND pattern = :pattern
        LIMIT 1
        """
    )
    suspend fun loginEmployeeByName(

        name: String,

        pattern: String

    ): UserEntity?

    // UPDATE EMPLOYEE PATTERN

    @Query(
        """
        UPDATE users
        SET pattern = :pattern
        WHERE name = :name
        AND role = 'EMPLOYEE'
        """
    )
    suspend fun updateEmployeePattern(

        name: String,

        pattern: String

    )

    // STOP EMPLOYEE ACCESS

    @Query(
        """
        UPDATE users
        SET isActive = 0
        WHERE name = :name
        AND role = 'EMPLOYEE'
        """
    )
    suspend fun stopEmployeeAccess(

        name: String

    )

    // ENABLE EMPLOYEE ACCESS

    @Query(
        """
        UPDATE users
        SET isActive = 1
        WHERE name = :name
        AND role = 'EMPLOYEE'
        """
    )
    suspend fun enableEmployeeAccess(

        name: String

    )
}