package com.davoos.icloudmobiles.utils

import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.barcode.common.Barcode
import com.google.mlkit.vision.common.InputImage

class BarcodeAnalyzer(

    private val onBarcodeDetected: (String) -> Unit

) : ImageAnalysis.Analyzer {

    private val scanner =

        BarcodeScanning.getClient()

    private var barcodeScanned = false

    override fun analyze(

        imageProxy: ImageProxy

    ) {

        val mediaImage = imageProxy.image

        if (mediaImage == null) {

            imageProxy.close()
            return
        }

        if (barcodeScanned) {

            imageProxy.close()
            return
        }

        val image =

            InputImage.fromMediaImage(

                mediaImage,

                imageProxy.imageInfo.rotationDegrees
            )

        scanner.process(image)

            .addOnSuccessListener { barcodes ->

                if (

                    barcodes.isNotEmpty()

                ) {

                    val barcode =

                        barcodes.first()

                    val value =

                        barcode.rawValue

                    if (

                        !value.isNullOrEmpty()

                    ) {

                        barcodeScanned = true

                        onBarcodeDetected(value)
                    }
                }
            }

            .addOnFailureListener {

                // Ignore errors
            }

            .addOnCompleteListener {

                imageProxy.close()
            }
    }

    fun reset() {

        barcodeScanned = false
    }
}