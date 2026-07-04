package com.davoos.icloudmobiles.components.inventory

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ProductDetailsSection(

    category: String,

    barcode: String,

    productName: String,

    brand: String,

    description: String,

    quantity: String,

    buyPrice: String,

    sellPrice: String,

    hasFullAccess: Boolean,

    onBarcodeChange: (String) -> Unit,

    onProductNameChange: (String) -> Unit,

    onBrandChange: (String) -> Unit,

    onDescriptionChange: (String) -> Unit,

    onQuantityChange: (String) -> Unit,

    onBuyPriceChange: (String) -> Unit,

    onSellPriceChange: (String) -> Unit

) {

    Text(
        text = "Product Details"
    )

    Spacer(
        modifier =
            Modifier.height(14.dp)
    )

    // BARCODE

    OutlinedTextField(

        value = barcode,

        onValueChange = {

            onBarcodeChange(it)
        },

        enabled =
            hasFullAccess,

        label = {

            Text("Barcode")
        },

        modifier =
            Modifier.fillMaxWidth(),

        singleLine = true,

        shape =
            RoundedCornerShape(18.dp)
    )

    Spacer(
        modifier =
            Modifier.height(12.dp)
    )

    // PRODUCT NAME

    OutlinedTextField(

        value = productName,

        onValueChange = {

            onProductNameChange(it)
        },

        enabled =
            hasFullAccess,

        label = {

            if (

                category == "New Mobiles"
                ||
                category ==
                "Second Hand Mobiles"

            ) {

                Text("Phone Model")

            } else {

                Text("$category Name")
            }
        },

        modifier =
            Modifier.fillMaxWidth(),

        singleLine = true,

        shape =
            RoundedCornerShape(18.dp)
    )

    Spacer(
        modifier =
            Modifier.height(12.dp)
    )

    // BRAND

    OutlinedTextField(

        value = brand,

        onValueChange = {

            onBrandChange(it)
        },

        enabled =
            hasFullAccess,

        label = {

            Text("Brand")
        },

        modifier =
            Modifier.fillMaxWidth(),

        singleLine = true,

        shape =
            RoundedCornerShape(18.dp)
    )

    Spacer(
        modifier =
            Modifier.height(12.dp)
    )

    // DESCRIPTION

    OutlinedTextField(

        value = description,

        onValueChange = {

            onDescriptionChange(it)
        },

        enabled =
            hasFullAccess,

        label = {

            Text("Description")
        },

        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp),

        shape =
            RoundedCornerShape(18.dp)
    )

    Spacer(
        modifier =
            Modifier.height(12.dp)
    )

    // QUANTITY + BUY PRICE

    Row(

        horizontalArrangement =
            Arrangement.spacedBy(10.dp)
    ) {

        OutlinedTextField(

            value = quantity,

            onValueChange = {

                onQuantityChange(it)
            },

            enabled =
                hasFullAccess,

            label = {

                Text("Qty")
            },

            modifier =
                Modifier.weight(1f),

            singleLine = true,

            shape =
                RoundedCornerShape(18.dp)
        )

        OutlinedTextField(

            value = buyPrice,

            onValueChange = {

                onBuyPriceChange(it)
            },

            enabled =
                hasFullAccess,

            label = {

                Text("Buy ₹")
            },

            modifier =
                Modifier.weight(1f),

            singleLine = true,

            shape =
                RoundedCornerShape(18.dp)
        )
    }

    Spacer(
        modifier =
            Modifier.height(12.dp)
    )

    // SELL PRICE

    OutlinedTextField(

        value = sellPrice,

        onValueChange = {

            onSellPriceChange(it)
        },

        enabled =
            hasFullAccess,

        label = {

            Text("Sell ₹")
        },

        modifier =
            Modifier.fillMaxWidth(),

        singleLine = true,

        shape =
            RoundedCornerShape(18.dp)
    )

    Spacer(
        modifier =
            Modifier.height(18.dp)
    )
}