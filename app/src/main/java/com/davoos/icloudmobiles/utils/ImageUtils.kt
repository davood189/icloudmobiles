package com.davoos.icloudmobiles.utils

import android.content.Context
import android.graphics.Bitmap
import java.io.File
import java.io.FileOutputStream

fun saveImageToStorage(

    context: Context,

    bitmap: Bitmap

): String {

    val fileName =

        "product_${System.currentTimeMillis()}.jpg"

    val file = File(

        context.filesDir,

        fileName
    )

    val outputStream =
        FileOutputStream(file)

    bitmap.compress(

        Bitmap.CompressFormat.JPEG,

        100,

        outputStream
    )

    outputStream.flush()

    outputStream.close()

    return file.absolutePath
}