package com.example.rendering

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RadialGradient
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import androidx.core.content.res.ResourcesCompat
import com.example.model.BackgroundStyle
import com.example.model.BadgeFrame
import com.example.model.LogoLayout
import com.example.model.LogoSpec
import java.util.concurrent.ConcurrentHashMap
import kotlin.math.min

object LogoRenderer {

    private val typefaceCache = ConcurrentHashMap<Int, Typeface?>()

    fun getTypeface(context: Context, fontResId: Int): Typeface? {
        return typefaceCache.getOrPut(fontResId) {
            runCatching { ResourcesCompat.getFont(context, fontResId) }.getOrNull()
        }
    }

    fun drawLogo(
        canvas: Canvas,
        width: Float,
        height: Float,
        spec: LogoSpec,
        context: Context,
        showTransparencyGrid: Boolean = true,
        forceTransparentBackground: Boolean = false
    ) {
        if (width <= 0f || height <= 0f) return
        val minDim = min(width, height)
        val cx = width * 0.5f
        val cy = height * 0.5f
        val cornerPx = minDim * spec.cornerRadiusRatio.coerceIn(0f, 0.5f)
        val clipRect = RectF(0f, 0f, width, height)
        val clipPath = Path().apply {
            addRoundRect(clipRect, cornerPx, cornerPx, Path.Direction.CW)
        }

        canvas.save()
        canvas.clipPath(clipPath)

        val bgStyle = if (forceTransparentBackground) BackgroundStyle.TRANSPARENT else spec.backgroundStyle
        drawBackground(canvas, width, height, bgStyle, spec, showTransparencyGrid)

        val typeface = getTypeface(context, spec.font.fontResId)
        val borderPx = (spec.borderWidthDp / 320f) * minDim

        // Outer badge frame when in BADGE_STACK, WORDMARK_ONLY, or WATERMARK mode
        val drawOuterFrame = spec.badgeFrame != BadgeFrame.NONE &&
            (spec.layout == LogoLayout.BADGE_STACK ||
                spec.layout == LogoLayout.WORDMARK_ONLY ||
                spec.layout == LogoLayout.WATERMARK)

        if (drawOuterFrame && borderPx > 0f) {
            val framePath = EmblemRenderer.drawFramePath(
                frame = spec.badgeFrame,
                cx = cx,
                cy = cy,
                radius = minDim * 0.44f,
                cornerRatio = spec.cornerRadiusRatio
            )
            val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = spec.borderColorArgb.toInt()
                style = Paint.Style.STROKE
                strokeWidth = borderPx
            }
            canvas.drawPath(framePath, borderPaint)
        }

        val brandText = spec.brandName.ifBlank { "BRAND" }
        val taglineText = spec.tagline.trim()

        val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = spec.textColorArgb.toInt()
            this.typeface = typeface ?: Typeface.DEFAULT_BOLD
            letterSpacing = spec.letterSpacingEm
            textAlign = Paint.Align.CENTER
        }
        val taglinePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = spec.taglineColorArgb.toInt()
            this.typeface = typeface ?: Typeface.DEFAULT
            letterSpacing = (spec.letterSpacingEm + 0.14f).coerceAtMost(0.45f)
            textAlign = Paint.Align.CENTER
        }

        val gap = minDim * 0.055f * spec.elementSpacingRatio
        val baseIconSize = minDim * 0.28f * spec.iconScale

        when (spec.layout) {
            LogoLayout.ICON_TOP, LogoLayout.BADGE_STACK -> {
                val maxTextWidth = width * if (spec.layout == LogoLayout.BADGE_STACK) 0.66f else 0.82f
                val brandSize = fitTextSize(textPaint, brandText, minDim * 0.115f * spec.textScale, maxTextWidth)
                textPaint.textSize = brandSize
                val tagSize = fitTextSize(taglinePaint, taglineText, brandSize * 0.34f, maxTextWidth * 0.92f)
                taglinePaint.textSize = tagSize

                val textBlockHeight = brandSize +
                    (if (spec.showDivider) minDim * 0.035f else 0f) +
                    (if (taglineText.isNotEmpty()) tagSize + minDim * 0.022f else 0f)

                val effectiveIconSize = if (spec.layout == LogoLayout.BADGE_STACK) baseIconSize * 0.86f else baseIconSize
                val totalHeight = effectiveIconSize + gap + textBlockHeight
                val startY = cy - totalHeight * 0.5f

                val iconCy = startY + effectiveIconSize * 0.5f
                drawIconWithOptionalFrame(
                    canvas = canvas,
                    spec = spec,
                    cx = cx,
                    cy = iconCy,
                    iconSize = effectiveIconSize,
                    drawLocalFrame = spec.layout == LogoLayout.ICON_TOP,
                    borderPx = borderPx,
                    typeface = typeface
                )

                var cursorY = startY + effectiveIconSize + gap + brandSize * 0.85f
                canvas.drawText(brandText, cx, cursorY, textPaint)

                if (spec.showDivider) {
                    cursorY += minDim * 0.025f
                    val divPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                        color = spec.iconColorArgb.toInt()
                        strokeWidth = (minDim * 0.008f).coerceAtLeast(1.5f)
                        strokeCap = Paint.Cap.ROUND
                    }
                    val divHalf = minDim * 0.12f
                    canvas.drawLine(cx - divHalf, cursorY, cx + divHalf, cursorY, divPaint)
                    cursorY += minDim * 0.015f
                }

                if (taglineText.isNotEmpty()) {
                    cursorY += tagSize + minDim * 0.016f
                    canvas.drawText(taglineText, cx, cursorY, taglinePaint)
                }
            }

            LogoLayout.ICON_LEFT, LogoLayout.ICON_RIGHT -> {
                val iconBox = baseIconSize * 0.92f
                val maxTextWidth = (width * 0.84f - iconBox - gap).coerceAtLeast(minDim * 0.25f)
                val brandSize = fitTextSize(textPaint, brandText, minDim * 0.105f * spec.textScale, maxTextWidth)
                textPaint.textSize = brandSize
                val tagSize = fitTextSize(taglinePaint, taglineText, brandSize * 0.34f, maxTextWidth)
                taglinePaint.textSize = tagSize

                val measuredBrandW = textPaint.measureText(brandText)
                val measuredTagW = if (taglineText.isNotEmpty()) taglinePaint.measureText(taglineText) else 0f
                val textW = maxOf(measuredBrandW, measuredTagW).coerceAtMost(maxTextWidth)
                val totalW = iconBox + gap + textW
                val leftEdge = cx - totalW * 0.5f

                val iconCx = if (spec.layout == LogoLayout.ICON_LEFT) {
                    leftEdge + iconBox * 0.5f
                } else {
                    leftEdge + textW + gap + iconBox * 0.5f
                }

                drawIconWithOptionalFrame(
                    canvas = canvas,
                    spec = spec,
                    cx = iconCx,
                    cy = cy,
                    iconSize = iconBox,
                    drawLocalFrame = true,
                    borderPx = borderPx,
                    typeface = typeface
                )

                val textLeft = if (spec.layout == LogoLayout.ICON_LEFT) leftEdge + iconBox + gap else leftEdge
                textPaint.textAlign = Paint.Align.LEFT
                taglinePaint.textAlign = Paint.Align.LEFT

                val hasTag = taglineText.isNotEmpty()
                val textCenterY = if (hasTag) cy - tagSize * 0.25f else cy + brandSize * 0.34f
                canvas.drawText(brandText, textLeft, textCenterY, textPaint)

                if (spec.showDivider) {
                    val divY = textCenterY + minDim * 0.022f
                    val divPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                        color = spec.iconColorArgb.toInt()
                        strokeWidth = (minDim * 0.008f).coerceAtLeast(1.5f)
                    }
                    canvas.drawLine(textLeft, divY, textLeft + textW * 0.55f, divY, divPaint)
                }

                if (hasTag) {
                    val tagY = textCenterY + tagSize + minDim * (if (spec.showDivider) 0.042f else 0.022f)
                    canvas.drawText(taglineText, textLeft, tagY, taglinePaint)
                }
            }

            LogoLayout.WATERMARK -> {
                canvas.save()
                canvas.rotate(spec.iconRotationDeg, cx, cy)
                val wmSize = minDim * 0.58f * spec.iconScale
                val wmColor = applyAlpha(spec.iconColorArgb.toInt(), 0.28f)
                EmblemRenderer.drawEmblem(
                    canvas = canvas,
                    iconType = spec.iconType,
                    cx = cx,
                    cy = cy,
                    size = wmSize,
                    color = wmColor,
                    secondaryAccentColor = spec.backgroundColorArgb.toInt(),
                    brandName = brandText,
                    typeface = typeface
                )
                canvas.restore()

                val brandSize = fitTextSize(textPaint, brandText, minDim * 0.13f * spec.textScale, width * 0.78f)
                textPaint.textSize = brandSize
                val tagSize = fitTextSize(taglinePaint, taglineText, brandSize * 0.34f, width * 0.72f)
                taglinePaint.textSize = tagSize

                val mainY = if (taglineText.isNotEmpty()) cy - tagSize * 0.15f else cy + brandSize * 0.34f
                canvas.drawText(brandText, cx, mainY, textPaint)
                if (spec.showDivider) {
                    val divY = mainY + minDim * 0.025f
                    val divPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                        color = spec.iconColorArgb.toInt()
                        strokeWidth = (minDim * 0.008f).coerceAtLeast(1.5f)
                    }
                    canvas.drawLine(cx - minDim * 0.14f, divY, cx + minDim * 0.14f, divY, divPaint)
                }
                if (taglineText.isNotEmpty()) {
                    canvas.drawText(taglineText, cx, mainY + tagSize + minDim * 0.04f, taglinePaint)
                }
            }

            LogoLayout.WORDMARK_ONLY -> {
                val brandSize = fitTextSize(textPaint, brandText, minDim * 0.14f * spec.textScale, width * 0.80f)
                textPaint.textSize = brandSize
                val tagSize = fitTextSize(taglinePaint, taglineText, brandSize * 0.33f, width * 0.74f)
                taglinePaint.textSize = tagSize

                val mainY = if (taglineText.isNotEmpty()) cy - tagSize * 0.2f else cy + brandSize * 0.34f
                canvas.drawText(brandText, cx, mainY, textPaint)

                if (spec.showDivider) {
                    val divY = mainY + minDim * 0.028f
                    val divPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                        color = spec.iconColorArgb.toInt()
                        strokeWidth = (minDim * 0.009f).coerceAtLeast(1.5f)
                        strokeCap = Paint.Cap.ROUND
                    }
                    canvas.drawLine(cx - minDim * 0.15f, divY, cx + minDim * 0.15f, divY, divPaint)
                }

                if (taglineText.isNotEmpty()) {
                    val tagY = mainY + tagSize + minDim * (if (spec.showDivider) 0.05f else 0.025f)
                    canvas.drawText(taglineText, cx, tagY, taglinePaint)
                }
            }
        }

        canvas.restore()
    }

    private fun drawIconWithOptionalFrame(
        canvas: Canvas,
        spec: LogoSpec,
        cx: Float,
        cy: Float,
        iconSize: Float,
        drawLocalFrame: Boolean,
        borderPx: Float,
        typeface: Typeface?
    ) {
        if (drawLocalFrame && spec.badgeFrame != BadgeFrame.NONE && borderPx > 0f) {
            val frameRadius = iconSize * 0.68f
            val framePath = EmblemRenderer.drawFramePath(
                frame = spec.badgeFrame,
                cx = cx,
                cy = cy,
                radius = frameRadius,
                cornerRatio = spec.cornerRadiusRatio
            )
            val fillBg = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = applyAlpha(spec.borderColorArgb.toInt(), 0.12f)
                style = Paint.Style.FILL
            }
            val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = spec.borderColorArgb.toInt()
                style = Paint.Style.STROKE
                strokeWidth = borderPx
            }
            canvas.drawPath(framePath, fillBg)
            canvas.drawPath(framePath, borderPaint)
        }

        canvas.save()
        canvas.rotate(spec.iconRotationDeg, cx, cy)
        val innerSize = if (drawLocalFrame && spec.badgeFrame != BadgeFrame.NONE) iconSize * 0.82f else iconSize
        EmblemRenderer.drawEmblem(
            canvas = canvas,
            iconType = spec.iconType,
            cx = cx,
            cy = cy,
            size = innerSize,
            color = spec.iconColorArgb.toInt(),
            secondaryAccentColor = if (spec.backgroundStyle == BackgroundStyle.TRANSPARENT) {
                Color.WHITE
            } else {
                spec.backgroundColorArgb.toInt()
            },
            brandName = spec.brandName,
            typeface = typeface
        )
        canvas.restore()
    }

    private fun drawBackground(
        canvas: Canvas,
        width: Float,
        height: Float,
        style: BackgroundStyle,
        spec: LogoSpec,
        showTransparencyGrid: Boolean
    ) {
        val primary = spec.backgroundColorArgb.toInt()
        val secondary = spec.backgroundSecondaryArgb.toInt()
        when (style) {
            BackgroundStyle.SOLID -> {
                canvas.drawColor(primary)
            }
            BackgroundStyle.LINEAR_GRADIENT -> {
                val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    shader = LinearGradient(
                        0f, 0f, width, height,
                        primary, secondary,
                        Shader.TileMode.CLAMP
                    )
                }
                canvas.drawRect(0f, 0f, width, height, paint)
            }
            BackgroundStyle.RADIAL_GLOW -> {
                canvas.drawColor(primary)
                val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    shader = RadialGradient(
                        width * 0.5f, height * 0.38f,
                        maxOf(width, height) * 0.72f,
                        secondary, primary,
                        Shader.TileMode.CLAMP
                    )
                }
                canvas.drawRect(0f, 0f, width, height, paint)
            }
            BackgroundStyle.SPLIT_DIAGONAL -> {
                canvas.drawColor(primary)
                val splitPath = Path().apply {
                    moveTo(width * 0.35f, 0f)
                    lineTo(width, 0f)
                    lineTo(width, height)
                    lineTo(width * 0.05f, height)
                    close()
                }
                val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    color = secondary
                }
                canvas.drawPath(splitPath, paint)
            }
            BackgroundStyle.TRANSPARENT -> {
                if (showTransparencyGrid) {
                    drawCheckerboard(canvas, width, height)
                }
            }
        }
    }

    private fun drawCheckerboard(canvas: Canvas, width: Float, height: Float) {
        val cell = (min(width, height) / 14f).coerceAtLeast(12f)
        val light = Paint().apply { color = Color.rgb(238, 236, 230) }
        val dark = Paint().apply { color = Color.rgb(218, 215, 208) }
        val cols = (width / cell).toInt() + 1
        val rows = (height / cell).toInt() + 1
        for (r in 0 until rows) {
            for (c in 0 until cols) {
                val paint = if ((r + c) % 2 == 0) light else dark
                canvas.drawRect(c * cell, r * cell, (c + 1) * cell, (r + 1) * cell, paint)
            }
        }
    }

    private fun fitTextSize(paint: Paint, text: String, preferredSize: Float, maxWidth: Float): Float {
        if (text.isEmpty() || maxWidth <= 0f) return preferredSize
        paint.textSize = preferredSize
        val measured = paint.measureText(text)
        return if (measured > maxWidth && measured > 0f) {
            (preferredSize * (maxWidth / measured)).coerceAtLeast(10f)
        } else {
            preferredSize
        }
    }

    private fun applyAlpha(argb: Int, factor: Float): Int {
        val alpha = (Color.alpha(argb) * factor).toInt().coerceIn(0, 255)
        return Color.argb(alpha, Color.red(argb), Color.green(argb), Color.blue(argb))
    }
}
