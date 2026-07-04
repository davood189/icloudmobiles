package com.davoos.icloudmobiles.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SaleDao {

    // INSERT SALE

    @Insert
    suspend fun insertSale(

        sale: SaleEntity

    )

    // DELETE SALE

    @Delete
    suspend fun deleteSale(

        sale: SaleEntity

    )

    // GET ALL SALES

    @Query(
        "SELECT * FROM sales ORDER BY createdAt DESC"
    )
    fun getAllSales():
            Flow<List<SaleEntity>>

    // TOTAL SALES AMOUNT

    @Query(
        "SELECT SUM(totalAmount) FROM sales"
    )
    suspend fun getTotalSalesAmount():
            Double?

    // TOTAL PROFIT

    @Query(
        "SELECT SUM(profit) FROM sales"
    )
    suspend fun getTotalProfit():
            Double?

    // TOTAL SALES COUNT

    @Query(
        "SELECT COUNT(*) FROM sales"
    )
    suspend fun getSalesCount():
            Int
}