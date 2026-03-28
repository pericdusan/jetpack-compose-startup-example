package com.example.androidstartup.util

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.net.Uri
import android.util.Base64
import androidx.compose.runtime.MutableState
import androidx.core.content.ContextCompat
import java.io.*

fun base64ToBitmap(base64String: String): Bitmap? {
    val decodedString = Base64.decode(base64String, Base64.DEFAULT)
    return BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
}

fun bitmapToFile(
    context: Context,
    bitmap: MutableState<Bitmap?>,
    uri: Uri,
): File {
    val file: File = File(URIPathHelper().getPath(context, uri)!!)
    val imageX: Bitmap = bitmap.value!!
    val os: OutputStream = BufferedOutputStream(FileOutputStream(file))
    imageX.compress(Bitmap.CompressFormat.JPEG, 100, os)
    os.close()
    return file
}

@Throws(FileNotFoundException::class, IOException::class)
fun saveBase64StringToFile(
    context: Context,
    base64Str: String?,
): File? {
    var bos: BufferedOutputStream? = null
    var fos: FileOutputStream? = null
    val file: File? = File.createTempFile("picture", null, context.cacheDir)
    try {
        val dir = File(file!!.path)
        if (!dir.exists() && dir.isDirectory) {
            dir.mkdirs()
        }
        fos = FileOutputStream(file)
        bos = BufferedOutputStream(fos)
        val bfile = Base64.decode(base64Str, Base64.DEFAULT)
        bos.write(bfile)
    } catch (e: FileNotFoundException) {
        throw e
    } catch (e: IOException) {
        throw e
    } finally {
        if (bos != null) {
            try {
                bos.close()
            } catch (e1: IOException) {
                e1.printStackTrace()
            }
        }
        if (fos != null) {
            try {
                fos.close()
            } catch (e1: IOException) {
                e1.printStackTrace()
            }
        }
    }
    return file
}

fun bitmapToBase64(bitmap: MutableState<Bitmap?>): String {
    val immagex: Bitmap = bitmap.value!!
    val baos = ByteArrayOutputStream()
    immagex.compress(Bitmap.CompressFormat.PNG, 100, baos)
    val b: ByteArray = baos.toByteArray()
    return Base64.encodeToString(b, Base64.DEFAULT)
}

fun getBitmapFromVectorDrawable(
    context: Context,
    drawableId: Int,
): Bitmap {
    val drawable = ContextCompat.getDrawable(context, drawableId)
    val bitmap =
        Bitmap.createBitmap(
            drawable!!.intrinsicWidth,
            drawable.intrinsicHeight,
            Bitmap.Config.ARGB_8888,
        )
    val canvas = Canvas(bitmap)
    drawable.setBounds(0, 0, canvas.width, canvas.height)
    drawable.draw(canvas)
    return bitmap
}
