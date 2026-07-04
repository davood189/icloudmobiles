package com.davoos.icloudmobiles.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sales")
data class SaleEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    // PRODUCT INFO

    val productName: String,

    val brand: String = "",

    val category: String,

    // SALE INFO

    val quantitySold: Int,

    val buyPrice: Double,

    // SINGLE ITEM SELL PRICE

    val sellingPrice: Double,

    // TOTAL BILL AMOUNT

    val totalAmount: Double,

    // TOTAL PROFIT

    val profit: Double,

    // CUSTOMER INFO

    val customerName: String,

    val customerPhone: String,

    // PAYMENT

    val paymentMethod: String,

    // EMPLOYEE INFO

    val sellerName: String,

    // SOLD BY CURRENT LOGGED-IN USER

    val soldBy: String = "",

    // HUMAN READABLE DATE & TIME

    val saleDate: String = "",

    val saleTime: String = "",

    // ANALYTICS TIMESTAMP

    val createdAt: Long =
        System.currentTimeMillis()
)