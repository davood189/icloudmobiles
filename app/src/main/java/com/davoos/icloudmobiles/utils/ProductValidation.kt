package com.davoos.icloudmobiles.utils

import android.graphics.Bitmap

object ProductValidation {

    // MAIN PRODUCT VALIDATION

    fun isProductValid(

        productName: String,

        brand: String,

        buyPrice: String,

        capturedImage: Bitmap?

    ): Boolean {

        return !(

                productName.isBlank()

                        ||

                        brand.isBlank()

                        ||

                        buyPrice.isBlank()

                        ||

                        capturedImage == null
                )
    }

    // SECOND HAND PHONE VALIDATION

    fun isSecondHandSellerValid(

        sellerMobile: String

    ): Boolean {

        return !(

                sellerMobile.isBlank()

                        ||

                        sellerMobile.length != 10

                        ||

                        !sellerMobile.all {
                            it.isDigit()
                        }

                        ||

                        sellerMobile.first() !in listOf(
                    '6',
                    '7',
                    '8',
                    '9'
                )
                )
    }
}