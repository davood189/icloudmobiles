package com.davoos.icloudmobiles.components.inventory

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SellerDetailsSection(

    sellerName: String,

    sellerMobile: String,

    hasFullAccess: Boolean,

    onSellerNameChange: (String) -> Unit,

    onSellerMobileChange: (String) -> Unit

) {

    Text(

        text = "Seller Details"
    )

    Spacer(
        modifier =
            Modifier.height(14.dp)
    )

    // SELLER NAME

    OutlinedTextField(

        value = sellerName,

        onValueChange = {

            onSellerNameChange(it)
        },

        enabled =
            hasFullAccess,

        label = {

            Text("Seller Name")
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

    // SELLER MOBILE

    OutlinedTextField(

        value = sellerMobile,

        onValueChange = {

            onSellerMobileChange(it)
        },

        enabled =
            hasFullAccess,

        label = {

            Text("Seller Mobile *")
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