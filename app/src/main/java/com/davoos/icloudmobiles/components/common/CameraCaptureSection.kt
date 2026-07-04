package com.davoos.icloudmobiles.components.common

import android.Manifest
import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CameraCaptureSection(

    capturedImage: Bitmap?,

    hasFullAccess: Boolean,

    onImageCaptured: (Bitmap) -> Unit

) {

    // CAMERA LAUNCHER

    val cameraLauncher =

        rememberLauncherForActivityResult(

            contract =
                ActivityResultContracts.TakePicturePreview()

        ) { bitmap ->

            bitmap?.let {

                onImageCaptured(it)
            }
        }

    // CAMERA PERMISSION

    val permissionLauncher =

        rememberLauncherForActivityResult(

            contract =
                ActivityResultContracts.RequestPermission()

        ) { granted ->

            if (granted) {

                cameraLauncher.launch(null)
            }
        }

    Column {

        Text(

            text = "Product Photo",

            fontSize = 16.sp,

            fontWeight =
                FontWeight.Bold
        )

        Spacer(
            modifier =
                Modifier.height(12.dp)
        )

        // IMAGE PREVIEW

        if (

            capturedImage != null

        ) {

            Card(

                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp),

                shape =
                    RoundedCornerShape(22.dp),

                colors =
                    CardDefaults.cardColors(

                        containerColor =
                            Color.White
                    )
            ) {

                Image(

                    bitmap =
                        capturedImage.asImageBitmap(),

                    contentDescription =
                        "Captured Image",

                    modifier =
                        Modifier.fillMaxSize()
                )
            }

            Spacer(
                modifier =
                    Modifier.height(14.dp)
            )
        }

        // CAMERA BUTTON

        Button(

            onClick = {

                permissionLauncher.launch(

                    Manifest.permission.CAMERA
                )
            },

            enabled =
                hasFullAccess,

            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),

            shape =
                RoundedCornerShape(18.dp),

            colors =
                ButtonDefaults.buttonColors(

                    containerColor =
                        Color.Black,

                    disabledContainerColor =
                        Color.LightGray
                )
        ) {

            Text(

                text =

                    if (
                        capturedImage == null
                    )

                        "Capture Photo"

                    else

                        "Retake Photo",

                color = Color.White,

                fontWeight =
                    FontWeight.Bold
            )
        }
    }
}