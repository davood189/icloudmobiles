package com.davoos.icloudmobiles.components.inventory

import android.content.Context
import android.graphics.Bitmap
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.davoos.icloudmobiles.database.ProductEntity
import com.davoos.icloudmobiles.viewmodel.ProductViewModel
import com.davoos.icloudmobiles.utils.saveImageToStorage

@Composable
fun SaveProductButton(

    category: String,

    barcode: String,

    productName: String,

    brand: String,

    description: String,

    quantity: String,

    buyPrice: String,

    sellPrice: String,

    sellerName: String,

    sellerMobile: String,

    capturedImage: Bitmap?,

    currentUser: String,

    hasFullAccess: Boolean,

    context: Context,

    viewModel: ProductViewModel,

    onSuccess: () -> Unit

) {

    Button(

        onClick = {

            // ACCESS BLOCK

            if (!hasFullAccess) {

                return@Button
            }

            // MAIN VALIDATION

            if (

                barcode.isBlank()

                ||

                productName.isBlank()

                ||

                brand.isBlank()

                ||

                buyPrice.isBlank()

                ||

                capturedImage == null
            ) {

                return@Button
            }

            // SECOND HAND VALIDATION

            if (

                category ==
                "Second Hand Mobiles"

            ) {

                if (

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
                ) {

                    return@Button
                }
            }

            val finalQuantity =

                quantity.toIntOrNull()
                    ?: 1

            // SAVE IMAGE

            var imagePath = ""

            if (capturedImage != null) {

                imagePath =

                    saveImageToStorage(

                        context,

                        capturedImage
                    )
            }

            // CREATE PRODUCT

            val product = ProductEntity(

                barcode =
                    barcode,

                productName =
                    productName,

                brand =
                    brand,

                category =
                    category,

                description =
                    description,

                sellerName =
                    sellerName,

                sellerMobile =
                    sellerMobile,

                quantity =
                    finalQuantity,

                buyPrice =

                    buyPrice
                        .toDoubleOrNull()
                        ?: 0.0,

                sellPrice =

                    if (
                        sellPrice.isBlank()
                    )

                        0.0

                    else

                        sellPrice
                            .toDoubleOrNull()
                            ?: 0.0,

                imagePath =
                    imagePath,

                addedBy =
                    currentUser
            )

            viewModel.addProduct(
                product
            )

            onSuccess()
        },

        enabled =
            hasFullAccess,

        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),

        shape =
            RoundedCornerShape(20.dp),

        colors =
            ButtonDefaults.buttonColors(

                containerColor =
                    Color(0xFF2EA7FF),

                disabledContainerColor =
                    Color.LightGray
            )
    ) {

        Text(

            text = "Save Product",

            fontSize = 16.sp,

            fontWeight =
                FontWeight.Bold,

            color = Color.White
        )
    }
}