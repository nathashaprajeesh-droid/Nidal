package com.example.rendering

import android.content.ContentValues
import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import androidx.core.content.FileProvider
import com.example.model.LogoSpec
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

object LogoBitmapExporter {

    fun renderBitmap(
        context: Context,
        spec: LogoSpec,
        sizePx: Int = 1024,
        transparentBackground: Boolean = false
    ): Bitmap {
        val bitmap = Bitmap.createBitmap(sizePx, sizePx, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        LogoRenderer.drawLogo(
            canvas = canvas,
            width = sizePx.toFloat(),
            height = sizePx.toFloat(),
            spec = spec,
            context = context,
            showTransparencyGrid = false,
            forceTransparentBackground = transparentBackground
        )
        return bitmap
    }

    suspend fun savePngToGallery(
        context: Context,
        spec: LogoSpec,
        transparentBackground: Boolean
    ): Result<Uri> = withContext(Dispatchers.IO) {
        runCatching {
            val bitmap = renderBitmap(context, spec, 1024, transparentBackground)
            val sanitizedName = spec.brandName
                .lowercase()
                .replace(Regex("[^a-z0-9]+"), "_")
                .trim('_')
                .ifEmpty { "logocraft_mark" }
            val suffix = if (transparentBackground) "_transparent" else ""
            val fileName = "${sanitizedName}${suffix}_${System.currentTimeMillis()}.png"

            val resolver = context.contentResolver
            val contentValues = ContentValues().apply {
                put(MediaStore.Images.Media.DISPLAY_NAME, fileName)
                put(MediaStore.Images.Media.MIME_TYPE, "image/png")
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    put(MediaStore.Images.Media.RELATIVE_PATH, "${Environment.DIRECTORY_PICTURES}/LogoCraft")
                    put(MediaStore.Images.Media.IS_PENDING, 1)
                }
            }

            val uri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues)
                ?: error("Failed to create MediaStore entry")

            resolver.openOutputStream(uri)?.use { out ->
                if (!bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)) {
                    error("Bitmap compression failed")
                }
            } ?: error("Failed to open output stream")

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                contentValues.clear()
                contentValues.put(MediaStore.Images.Media.IS_PENDING, 0)
                resolver.update(uri, contentValues, null, null)
            }
            bitmap.recycle()
            uri
        }
    }

    suspend fun createShareUri(
        context: Context,
        spec: LogoSpec,
        transparentBackground: Boolean = false
    ): Result<Uri> = withContext(Dispatchers.IO) {
        runCatching {
            val bitmap = renderBitmap(context, spec, 1024, transparentBackground)
            val cacheDir = File(context.cacheDir, "logos").apply { mkdirs() }
            val file = File(cacheDir, "logocraft_export_${System.currentTimeMillis()}.png")
            FileOutputStream(file).use { out ->
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
            }
            bitmap.recycle()
            FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        }
    }
}
