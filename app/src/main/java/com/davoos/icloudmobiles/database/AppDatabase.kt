package com.davoos.icloudmobiles.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(

    entities = [

        ProductEntity::class,

        Repair::class,

        SaleEntity::class,

        UserEntity::class
    ],

    version = 12,

    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    // PRODUCT DAO

    abstract fun productDao(): ProductDao

    // REPAIR DAO

    abstract fun repairDao(): RepairDao

    // SALES DAO

    abstract fun saleDao(): SaleDao

    // USER DAO

    abstract fun userDao(): UserDao
}