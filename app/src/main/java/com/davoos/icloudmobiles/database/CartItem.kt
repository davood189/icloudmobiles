package com.davoos.icloudmobiles.database

data class CartItem(

    // PRODUCT

    val product: ProductEntity,

    // QUANTITY IN CART

    var quantity: Int = 1,

    // CUSTOM SELLING PRICE

    var customPrice: Double =
        product.sellPrice
)