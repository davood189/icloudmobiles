package com.davoos.icloudmobiles.screens

import android.graphics.Bitmap
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.davoos.icloudmobiles.components.inventory.AddStockHeader
import com.davoos.icloudmobiles.components.common.CameraCaptureSection
import com.davoos.icloudmobiles.components.inventory.ProductDetailsSection
import com.davoos.icloudmobiles.components.inventory.SaveProductButton
import com.davoos.icloudmobiles.components.inventory.SellerDetailsSection
import com.davoos.icloudmobiles.database.UserEntity
import com.davoos.icloudmobiles.utils.AccessUtils
import com.davoos.icloudmobiles.viewmodel.ProductViewModel

@Composable
fun AddStockScreen(

    category: String,

    viewModel: ProductViewModel,

    currentUser: String,

    currentEmployee: UserEntity?,

    onBackClick: () -> Unit

) {

    BackHandler {

        onBackClick()
    }

    val context =
        LocalContext.current

    // ACCESS CONTROL

    val hasFullAccess =

        AccessUtils.hasFullAccess(

            employee =
                currentEmployee,

            isOwner =
                currentEmployee == null
        )

    // SELLER DETAILS

    var sellerName by remember {

        mutableStateOf("")
    }

    var sellerMobile by remember {

        mutableStateOf("")
    }

    // PRODUCT DETAILS

    var productName by remember {

        mutableStateOf("")
    }

    var brand by remember {

        mutableStateOf("")
    }

    var description by remember {

        mutableStateOf("")
    }
    var barcode by remember {

        mutableStateOf("")
    }

    // QUANTITY

    var quantity by remember {

        mutableStateOf(

            if (

                category ==
                "Second Hand Mobiles"

            ) {

                // DEFAULT SINGLE DEVICE

                "1"

            } else {

                ""
            }
        )
    }

    var buyPrice by remember {

        mutableStateOf("")
    }

    var sellPrice by remember {

        mutableStateOf("")
    }

    // IMAGE

    var capturedImage by remember {

        mutableStateOf<Bitmap?>(
            null
        )
    }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(
                Color(0xFFF6F7FB)
            )
            .verticalScroll(
                rememberScrollState()
            )
            .navigationBarsPadding()
    ) {

        // HEADER

        AddStockHeader(

            category =
                category,

            hasFullAccess =
                hasFullAccess
        )

        // FORM CARD

        Card(

            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),

            shape =
                RoundedCornerShape(28.dp),

            colors =
                CardDefaults.cardColors(

                    containerColor =
                        Color.White
                )
        ) {

            Column(

                modifier = Modifier
                    .padding(18.dp)
            ) {

                // SECOND HAND SECTION

                if (

                    category ==
                    "Second Hand Mobiles"

                ) {

                    SellerDetailsSection(

                        sellerName =
                            sellerName,

                        sellerMobile =
                            sellerMobile,

                        hasFullAccess =
                            hasFullAccess,

                        onSellerNameChange = {

                            sellerName = it
                        },

                        onSellerMobileChange = {

                            sellerMobile = it
                        }
                    )
                }

                // PRODUCT DETAILS

                ProductDetailsSection(

                    category =
                        category,

                    barcode =
                        barcode,

                    productName =
                        productName,

                    brand =
                        brand,

                    description =
                        description,

                    quantity =
                        quantity,

                    buyPrice =
                        buyPrice,

                    sellPrice =
                        sellPrice,

                    hasFullAccess =
                        hasFullAccess,

                    onBarcodeChange = {

                        barcode = it
                    },

                    onProductNameChange = {

                        productName = it
                    },

                    onBrandChange = {

                        brand = it
                    },

                    onDescriptionChange = {

                        description = it
                    },

                    onQuantityChange = {

                        quantity = it
                    },

                    onBuyPriceChange = {

                        buyPrice = it
                    },

                    onSellPriceChange = {

                        sellPrice = it
                    }
                )
                // CAMERA SECTION

                CameraCaptureSection(

                    capturedImage =
                        capturedImage,

                    hasFullAccess =
                        hasFullAccess,

                    onImageCaptured = {

                        capturedImage = it
                    }
                )

                Spacer(
                    modifier =
                        Modifier.height(24.dp)
                )

                // SAVE BUTTON

                SaveProductButton(

                    category =
                        category,

                    barcode =
                        barcode,

                    productName =
                        productName,

                    brand =
                        brand,

                    description =
                        description,

                    quantity =
                        quantity,

                    buyPrice =
                        buyPrice,

                    sellPrice =
                        sellPrice,

                    sellerName =
                        sellerName,

                    sellerMobile =
                        sellerMobile,

                    capturedImage =
                        capturedImage,

                    currentUser =
                        currentUser,

                    hasFullAccess =
                        hasFullAccess,

                    context =
                        context,

                    viewModel =
                        viewModel,

                    onSuccess = {

                        // CLEAR FORM

                        sellerName = ""
                        sellerMobile = ""
                        barcode = ""
                        productName = ""
                        brand = ""
                        description = ""
                        quantity = ""
                        buyPrice = ""
                        sellPrice = ""
                        capturedImage = null
                    }
                )
            }
        }

        Spacer(
            modifier =
                Modifier.height(30.dp)
        )
    }
}