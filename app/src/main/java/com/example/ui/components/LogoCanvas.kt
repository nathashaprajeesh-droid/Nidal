package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.platform.LocalContext
import com.example.model.LogoIconType
import com.example.model.LogoSpec
import com.example.rendering.EmblemRenderer
import com.example.rendering.LogoRenderer

@Composable
fun LogoCanvas(
    spec: LogoSpec,
    modifier: Modifier = Modifier,
    showTransparencyGrid: Boolean = true
) {
    val context = LocalContext.current
    Box(modifier = modifier.aspectRatio(1f)) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawIntoCanvas { canvas ->
                LogoRenderer.drawLogo(
                    canvas = canvas.nativeCanvas,
                    width = size.width,
                    height = size.height,
                    spec = spec,
                    context = context,
                    showTransparencyGrid = showTransparencyGrid
                )
            }
        }
    }
}

@Composable
fun EmblemPreviewIcon(
    iconType: LogoIconType,
    tintArgb: Int,
    accentBgArgb: Int,
    brandName: String,
    fontResId: Int,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    Canvas(modifier = modifier) {
        val typeface = LogoRenderer.getTypeface(context, fontResId)
        drawIntoCanvas { canvas ->
            EmblemRenderer.drawEmblem(
                canvas = canvas.nativeCanvas,
                iconType = iconType,
                cx = size.width * 0.5f,
                cy = size.height * 0.5f,
                size = minOf(size.width, size.height) * 0.82f,
                color = tintArgb,
                secondaryAccentColor = accentBgArgb,
                brandName = brandName,
                typeface = typeface
            )
        }
    }
}
