package com.davoos.icloudmobiles.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.davoos.icloudmobiles.database.CartItem
import com.davoos.icloudmobiles.database.ProductEntity

class CartViewModel : ViewModel() {

    // CART ITEMS

    private val _cartItems =

        mutableStateListOf<CartItem>()

    val cartItems: List<CartItem>
        get() = _cartItems

    // ADD TO CART

    fun addToCart(

        product: ProductEntity,

        quantity: Int,

        customPrice: Double

    ) {

        // CHECK IF ALREADY EXISTS

        val existingItem =

            _cartItems.find {

                it.product.id ==
                        product.id
            }

        if (existingItem != null) {

            existingItem.quantity += quantity

        } else {

            _cartItems.add(

                CartItem(

                    product = product,

                    quantity = quantity,

                    customPrice = customPrice
                )
            )
        }
    }

    // REMOVE ITEM

    fun removeFromCart(

        item: CartItem

    ) {

        _cartItems.remove(item)
    }

    // CLEAR CART

    fun clearCart() {

        _cartItems.clear()
    }

    // TOTAL ITEMS

    fun getTotalItems(): Int {

        return _cartItems.sumOf {

            it.quantity
        }
    }

    // TOTAL PRICE

    fun getTotalPrice(): Double {

        return _cartItems.sumOf {

            it.customPrice * it.quantity
        }
    }
}