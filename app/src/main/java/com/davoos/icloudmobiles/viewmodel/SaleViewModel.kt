package com.davoos.icloudmobiles.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.davoos.icloudmobiles.database.CartItem
import com.davoos.icloudmobiles.database.ProductEntity
import com.davoos.icloudmobiles.database.SaleDao
import com.davoos.icloudmobiles.database.SaleEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class SaleViewModel(

    private val saleDao: SaleDao

) : ViewModel() {

    // ALL SALES

    val sales = saleDao
        .getAllSales()
        .stateIn(

            scope = viewModelScope,

            started =
                SharingStarted.WhileSubscribed(),

            initialValue =
                emptyList()
        )

    // ADD SALE

    fun addSale(

        sale: SaleEntity

    ) {

        viewModelScope.launch {

            saleDao.insertSale(
                sale
            )
        }
    }

    // COMPLETE SALE

    fun completeSale(

        cartItems: List<CartItem>,

        customerName: String,

        customerPhone: String,

        paymentMethod: String,

        employeeName: String,

        onUpdateStock: (
            ProductEntity,
            Int
        ) -> Unit,

        onSaleCompleted: () -> Unit

    ) {

        viewModelScope.launch {

            val currentDate =

                SimpleDateFormat(

                    "dd MMM yyyy",

                    Locale.getDefault()

                ).format(Date())

            val currentTime =

                SimpleDateFormat(

                    "hh:mm a",

                    Locale.getDefault()

                ).format(Date())

            cartItems.forEach { item ->

                // REDUCE STOCK

                val updatedQuantity =

                    item.product.quantity -
                            item.quantity

                onUpdateStock(

                    item.product,

                    updatedQuantity
                )

                // CALCULATIONS

                val totalAmount =

                    item.customPrice *
                            item.quantity

                val totalProfit =

                    (
                            item.customPrice
                                    -
                                    item.product.buyPrice
                            ) * item.quantity

                // SAVE SALE

                val sale = SaleEntity(

                    productName =
                        item.product.productName,

                    brand =
                        item.product.brand,

                    category =
                        item.product.category,

                    quantitySold =
                        item.quantity,

                    buyPrice =
                        item.product.buyPrice,

                    sellingPrice =
                        item.customPrice,

                    totalAmount =
                        totalAmount,

                    profit =
                        totalProfit,

                    customerName =
                        customerName,

                    customerPhone =
                        customerPhone,

                    paymentMethod =
                        paymentMethod,

                    sellerName =
                        employeeName,

                    soldBy =
                        employeeName,

                    saleDate =
                        currentDate,

                    saleTime =
                        currentTime
                )

                saleDao.insertSale(
                    sale
                )
            }

            // CALLBACK

            onSaleCompleted()
        }
    }

    // DELETE SALE

    fun deleteSale(

        sale: SaleEntity

    ) {

        viewModelScope.launch {

            saleDao.deleteSale(
                sale
            )
        }
    }

    // TOTAL SALES AMOUNT

    suspend fun getTotalSalesAmount():
            Double {

        return saleDao
            .getTotalSalesAmount()
            ?: 0.0
    }

    // TOTAL PROFIT

    suspend fun getTotalProfit():
            Double {

        return saleDao
            .getTotalProfit()
            ?: 0.0
    }

    // TOTAL SALES COUNT

    suspend fun getSalesCount():
            Int {

        return saleDao
            .getSalesCount()
    }
}