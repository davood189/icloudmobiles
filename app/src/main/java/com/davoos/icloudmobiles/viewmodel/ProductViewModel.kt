package com.davoos.icloudmobiles.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.davoos.icloudmobiles.database.ProductDao
import com.davoos.icloudmobiles.database.ProductEntity
import kotlinx.coroutines.launch

class ProductViewModel(

    private val productDao: ProductDao

) : ViewModel() {

    var products =
        mutableStateListOf<ProductEntity>()

        private set

    init {

        loadProducts()
    }

    // LOAD PRODUCTS

    private fun loadProducts() {

        viewModelScope.launch {

            val savedProducts =

                productDao.getAllProducts()

            products.clear()

            products.addAll(
                savedProducts
            )
        }
    }

    // ADD PRODUCT

    fun addProduct(

        product: ProductEntity

    ) {

        viewModelScope.launch {

            productDao.insertProduct(
                product
            )

            loadProducts()
        }
    }

    // DELETE PRODUCT

    fun deleteProduct(

        product: ProductEntity

    ) {

        viewModelScope.launch {

            productDao.deleteProduct(
                product
            )

            loadProducts()
        }
    }

    // UPDATE PRODUCT

    fun updateProduct(

        product: ProductEntity

    ) {

        viewModelScope.launch {

            productDao.updateProduct(
                product
            )

            loadProducts()
        }
    }

    // FIND PRODUCT BY BARCODE

    fun getProductByBarcode(

        barcode: String

    ): ProductEntity? {

        return products.find {

            it.barcode == barcode
        }
    }

    // ADD STOCK USING BARCODE

    fun addStockByBarcode(

        barcode: String,

        quantityToAdd: Int

    ) {

        viewModelScope.launch {

            val product =

                products.find {

                    it.barcode == barcode
                }

            if (product != null) {

                val updatedProduct =

                    product.copy(

                        quantity =
                            product.quantity +
                                    quantityToAdd
                    )

                productDao.updateProduct(
                    updatedProduct
                )

                loadProducts()
            }
        }
    }

    // SELL USING BARCODE

    fun sellProductByBarcode(

        barcode: String,

        quantitySold: Int

    ) {

        viewModelScope.launch {

            val product =

                products.find {

                    it.barcode == barcode
                }

            if (product != null) {

                val remainingStock =

                    product.quantity -
                            quantitySold

                if (remainingStock >= 0) {

                    val updatedProduct =

                        product.copy(

                            quantity =
                                remainingStock
                        )

                    productDao.updateProduct(
                        updatedProduct
                    )

                    loadProducts()
                }
            }
        }
    }

    // REDUCE PRODUCT STOCK AFTER SALE

    fun reduceProductStock(

        productId: Int,

        quantitySold: Int

    ) {

        viewModelScope.launch {

            val product =

                products.find {

                    it.id == productId
                }

            if (product != null) {

                val newQuantity =

                    product.quantity -
                            quantitySold

                if (newQuantity >= 0) {

                    val updatedProduct =

                        product.copy(

                            quantity =
                                newQuantity
                        )

                    productDao.updateProduct(
                        updatedProduct
                    )

                    loadProducts()
                }
            }
        }
    }

    // UPDATE STOCK DIRECTLY

    fun updateProductStock(

        product: ProductEntity,

        newQuantity: Int

    ) {

        viewModelScope.launch {

            if (newQuantity >= 0) {

                val updatedProduct =

                    product.copy(

                        quantity =
                            newQuantity
                    )

                productDao.updateProduct(
                    updatedProduct
                )

                loadProducts()
            }
        }
    }

    // GET PRODUCT BY ID

    fun getProductById(

        productId: Int

    ): ProductEntity? {

        return products.find {

            it.id == productId
        }
    }
}