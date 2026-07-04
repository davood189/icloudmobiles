package com.davoos.icloudmobiles.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface ProductDao {

    @Insert
    suspend fun insertProduct(
        product: ProductEntity
    )

    @Delete
    suspend fun deleteProduct(
        product: ProductEntity
    )

    @Update
    suspend fun updateProduct(
        product: ProductEntity
    )

    @Query("SELECT * FROM products")
    suspend fun getAllProducts(): List<ProductEntity>

    @Query(
        "SELECT * FROM products WHERE barcode = :barcode LIMIT 1"
    )
    suspend fun getProductByBarcode(
        barcode: String
    ): ProductEntity?

    @Query(
        "SELECT * FROM products WHERE productName LIKE '%' || :query || '%'"
    )
    suspend fun searchProducts(
        query: String
    ): List<ProductEntity>

    @Query(
        "UPDATE products SET quantity = :newQuantity WHERE id = :productId"
    )
    suspend fun updateStock(
        productId: Int,
        newQuantity: Int
    )
}