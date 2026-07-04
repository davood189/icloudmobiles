package com.davoos.icloudmobiles.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class ProductEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    // BARCODE

    val barcode: String = "",

    // CATEGORY

    val category: String = "",

    // PRODUCT DETAILS

    val productName: String = "",

    val brand: String = "",

    val description: String = "",

    // SELLER DETAILS

    val sellerName: String = "",

    val sellerMobile: String = "",

    // STOCK DETAILS

    val quantity: Int = 0,

    val buyPrice: Double = 0.0,

    val sellPrice: Double = 0.0,

    // PRODUCT PHOTO

    val imagePath: String = "",

    // ADDED BY EMPLOYEE

    val addedBy: String = ""
)