package com.example.rendering

import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Typeface
import com.example.model.BadgeFrame
import com.example.model.LogoIconType
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

object EmblemRenderer {

    fun drawFramePath(
        frame: BadgeFrame,
        cx: Float,
        cy: Float,
        radius: Float,
        cornerRatio: Float
    ): Path {
        val path = Path()
        when (frame) {
            BadgeFrame.NONE -> Unit
            BadgeFrame.ROUNDED_SQUARE -> {
                val rect = RectF(cx - radius, cy - radius, cx + radius, cy + radius)
                val r = radius * 2f * cornerRatio.coerceIn(0.05f, 0.45f)
                path.addRoundRect(rect, r, r, Path.Direction.CW)
            }
            BadgeFrame.CIRCLE -> {
                path.addCircle(cx, cy, radius, Path.Direction.CW)
            }
            BadgeFrame.HEXAGON -> {
                for (i in 0 until 6) {
                    val angle = Math.toRadians((60 * i - 90).toDouble())
                    val px = cx + (radius * cos(angle)).toFloat()
                    val py = cy + (radius * sin(angle)).toFloat()
                    if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
                }
                path.close()
            }
            BadgeFrame.SHIELD -> {
                val w = radius * 0.92f
                val top = cy - radius * 0.96f
                val bottom = cy + radius * 1.02f
                path.moveTo(cx, top)
                path.lineTo(cx + w, top + radius * 0.24f)
                path.lineTo(cx + w * 0.92f, cy + radius * 0.28f)
                path.cubicTo(
                    cx + w * 0.8f, cy + radius * 0.72f,
                    cx + w * 0.35f, bottom - radius * 0.1f,
                    cx, bottom
                )
                path.cubicTo(
                    cx - w * 0.35f, bottom - radius * 0.1f,
                    cx - w * 0.8f, cy + radius * 0.72f,
                    cx - w * 0.92f, cy + radius * 0.28f
                )
                path.lineTo(cx - w, top + radius * 0.24f)
                path.close()
            }
            BadgeFrame.ARCH -> {
                val w = radius * 0.86f
                val bottom = cy + radius * 0.95f
                val archTop = cy - radius * 0.95f
                val rect = RectF(cx - w, archTop, cx + w, archTop + w * 2f)
                path.moveTo(cx - w, bottom)
                path.lineTo(cx - w, archTop + w)
                path.arcTo(rect, 180f, 180f, false)
                path.lineTo(cx + w, bottom)
                path.close()
            }
            BadgeFrame.DIAMOND -> {
                path.moveTo(cx, cy - radius)
                path.lineTo(cx + radius, cy)
                path.lineTo(cx, cy + radius)
                path.lineTo(cx - radius, cy)
                path.close()
            }
        }
        return path
    }

    fun drawEmblem(
        canvas: Canvas,
        iconType: LogoIconType,
        cx: Float,
        cy: Float,
        size: Float,
        color: Int,
        secondaryAccentColor: Int,
        brandName: String,
        typeface: Typeface?
    ) {
        val r = size * 0.5f
        val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            this.color = color
            style = Paint.Style.FILL
        }
        val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            this.color = color
            style = Paint.Style.STROKE
            strokeWidth = (size * 0.085f).coerceAtLeast(2f)
            strokeCap = Paint.Cap.ROUND
            strokeJoin = Paint.Join.ROUND
        }
        val accentPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            this.color = color
            alpha = 155
            style = Paint.Style.FILL
        }

        when (iconType) {
            LogoIconType.PRISM -> {
                val outer = Path().apply {
                    moveTo(cx, cy - r * 0.95f)
                    lineTo(cx + r * 0.9f, cy + r * 0.72f)
                    lineTo(cx - r * 0.9f, cy + r * 0.72f)
                    close()
                }
                val facet = Path().apply {
                    moveTo(cx, cy - r * 0.95f)
                    lineTo(cx + r * 0.9f, cy + r * 0.72f)
                    lineTo(cx, cy + r * 0.25f)
                    close()
                }
                canvas.drawPath(outer, accentPaint)
                canvas.drawPath(facet, fillPaint)
                val innerCut = Path().apply {
                    moveTo(cx, cy - r * 0.22f)
                    lineTo(cx + r * 0.35f, cy + r * 0.52f)
                    lineTo(cx - r * 0.35f, cy + r * 0.52f)
                    close()
                }
                val cutPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    this.color = secondaryAccentColor
                    alpha = 210
                    style = Paint.Style.FILL
                }
                canvas.drawPath(innerCut, cutPaint)
            }

            LogoIconType.PEAK -> {
                val mainPeak = Path().apply {
                    moveTo(cx - r * 0.95f, cy + r * 0.72f)
                    lineTo(cx - r * 0.12f, cy - r * 0.85f)
                    lineTo(cx + r * 0.38f, cy + r * 0.15f)
                    lineTo(cx + r * 0.58f, cy - r * 0.25f)
                    lineTo(cx + r * 0.95f, cy + r * 0.72f)
                    close()
                }
                canvas.drawPath(mainPeak, fillPaint)
                val ridge = Path().apply {
                    moveTo(cx - r * 0.12f, cy - r * 0.85f)
                    lineTo(cx + r * 0.15f, cy + r * 0.72f)
                    lineTo(cx - r * 0.52f, cy + r * 0.72f)
                    close()
                }
                canvas.drawPath(ridge, accentPaint)
            }

            LogoIconType.ORBIT -> {
                canvas.drawCircle(cx, cy, r * 0.22f, fillPaint)
                strokePaint.strokeWidth = size * 0.065f
                canvas.save()
                canvas.rotate(-28f, cx, cy)
                canvas.drawOval(
                    RectF(cx - r * 0.95f, cy - r * 0.36f, cx + r * 0.95f, cy + r * 0.36f),
                    strokePaint
                )
                canvas.rotate(56f, cx, cy)
                canvas.drawOval(
                    RectF(cx - r * 0.95f, cy - r * 0.36f, cx + r * 0.95f, cy + r * 0.36f),
                    strokePaint
                )
                canvas.restore()
                canvas.drawCircle(cx + r * 0.68f, cy - r * 0.38f, r * 0.11f, fillPaint)
            }

            LogoIconType.BOLT -> {
                val path = Path().apply {
                    moveTo(cx + r * 0.18f, cy - r * 0.95f)
                    lineTo(cx - r * 0.62f, cy + r * 0.12f)
                    lineTo(cx - r * 0.04f, cy + r * 0.12f)
                    lineTo(cx - r * 0.24f, cy + r * 0.95f)
                    lineTo(cx + r * 0.64f, cy - r * 0.14f)
                    lineTo(cx + r * 0.06f, cy - r * 0.14f)
                    close()
                }
                canvas.drawPath(path, fillPaint)
            }

            LogoIconType.CROWN -> {
                val path = Path().apply {
                    moveTo(cx - r * 0.85f, cy + r * 0.55f)
                    lineTo(cx - r * 0.92f, cy - r * 0.42f)
                    lineTo(cx - r * 0.38f, cy + r * 0.08f)
                    lineTo(cx, cy - r * 0.72f)
                    lineTo(cx + r * 0.38f, cy + r * 0.08f)
                    lineTo(cx + r * 0.92f, cy - r * 0.42f)
                    lineTo(cx + r * 0.85f, cy + r * 0.55f)
                    close()
                }
                canvas.drawPath(path, fillPaint)
                canvas.drawRoundRect(
                    RectF(cx - r * 0.85f, cy + r * 0.66f, cx + r * 0.85f, cy + r * 0.84f),
                    r * 0.08f, r * 0.08f, fillPaint
                )
            }

            LogoIconType.LEAF -> {
                val leaf = Path().apply {
                    moveTo(cx - r * 0.55f, cy + r * 0.65f)
                    cubicTo(cx - r * 0.85f, cy - r * 0.25f, cx - r * 0.1f, cy - r * 0.9f, cx + r * 0.78f, cy - r * 0.78f)
                    cubicTo(cx + r * 0.86f, cy + r * 0.15f, cx + r * 0.25f, cy + r * 0.82f, cx - r * 0.55f, cy + r * 0.65f)
                    close()
                }
                canvas.drawPath(leaf, fillPaint)
                val vein = Path().apply {
                    moveTo(cx - r * 0.75f, cy + r * 0.82f)
                    quadTo(cx - r * 0.05f, cy + r * 0.05f, cx + r * 0.42f, cy - r * 0.42f)
                }
                val veinPaint = Paint(strokePaint).apply {
                    this.color = secondaryAccentColor
                    strokeWidth = size * 0.06f
                }
                canvas.drawPath(vein, veinPaint)
            }

            LogoIconType.WAVE -> {
                strokePaint.strokeWidth = size * 0.12f
                for (row in -1..1) {
                    val yOff = row * r * 0.42f
                    val wave = Path().apply {
                        moveTo(cx - r * 0.85f, cy + yOff)
                        cubicTo(
                            cx - r * 0.35f, cy + yOff - r * 0.45f,
                            cx + r * 0.35f, cy + yOff + r * 0.45f,
                            cx + r * 0.85f, cy + yOff
                        )
                    }
                    strokePaint.alpha = if (row == 0) 255 else 175
                    canvas.drawPath(wave, strokePaint)
                }
            }

            LogoIconType.CUBE -> {
                val topFace = Path().apply {
                    moveTo(cx, cy - r * 0.92f)
                    lineTo(cx + r * 0.82f, cy - r * 0.45f)
                    lineTo(cx, cy)
                    lineTo(cx - r * 0.82f, cy - r * 0.45f)
                    close()
                }
                val leftFace = Path().apply {
                    moveTo(cx - r * 0.82f, cy - r * 0.45f)
                    lineTo(cx, cy)
                    lineTo(cx, cy + r * 0.92f)
                    lineTo(cx - r * 0.82f, cy + r * 0.45f)
                    close()
                }
                val rightFace = Path().apply {
                    moveTo(cx + r * 0.82f, cy - r * 0.45f)
                    lineTo(cx, cy)
                    lineTo(cx, cy + r * 0.92f)
                    lineTo(cx + r * 0.82f, cy + r * 0.45f)
                    close()
                }
                canvas.drawPath(topFace, fillPaint)
                canvas.drawPath(leftFace, accentPaint)
                val rightPaint = Paint(fillPaint).apply { alpha = 210 }
                canvas.drawPath(rightFace, rightPaint)
            }

            LogoIconType.INFINITY -> {
                strokePaint.strokeWidth = size * 0.12f
                val path = Path().apply {
                    moveTo(cx, cy)
                    cubicTo(cx + r * 0.4f, cy - r * 0.65f, cx + r * 0.95f, cy - r * 0.45f, cx + r * 0.9f, cy)
                    cubicTo(cx + r * 0.85f, cy + r * 0.45f, cx + r * 0.35f, cy + r * 0.6f, cx, cy)
                    cubicTo(cx - r * 0.35f, cy - r * 0.6f, cx - r * 0.85f, cy - r * 0.45f, cx - r * 0.9f, cy)
                    cubicTo(cx - r * 0.95f, cy + r * 0.45f, cx - r * 0.4f, cy + r * 0.65f, cx, cy)
                }
                canvas.drawPath(path, strokePaint)
            }

            LogoIconType.COMPASS -> {
                strokePaint.strokeWidth = size * 0.065f
                canvas.drawCircle(cx, cy, r * 0.85f, strokePaint)
                val north = Path().apply {
                    moveTo(cx, cy - r * 0.68f)
                    lineTo(cx + r * 0.22f, cy)
                    lineTo(cx - r * 0.22f, cy)
                    close()
                }
                val south = Path().apply {
                    moveTo(cx, cy + r * 0.68f)
                    lineTo(cx + r * 0.22f, cy)
                    lineTo(cx - r * 0.22f, cy)
                    close()
                }
                canvas.drawPath(north, fillPaint)
                canvas.drawPath(south, accentPaint)
            }

            LogoIconType.SPARK -> {
                val star = Path().apply {
                    moveTo(cx, cy - r * 0.95f)
                    quadTo(cx + r * 0.1f, cy - r * 0.1f, cx + r * 0.95f, cy)
                    quadTo(cx + r * 0.1f, cy + r * 0.1f, cx, cy + r * 0.95f)
                    quadTo(cx - r * 0.1f, cy + r * 0.1f, cx - r * 0.95f, cy)
                    quadTo(cx - r * 0.1f, cy - r * 0.1f, cx, cy - r * 0.95f)
                    close()
                }
                canvas.drawPath(star, fillPaint)
                canvas.drawCircle(cx + r * 0.65f, cy - r * 0.65f, r * 0.13f, accentPaint)
            }

            LogoIconType.ARCH -> {
                val outer = Path().apply {
                    val w = r * 0.85f
                    val top = cy - r * 0.85f
                    val bot = cy + r * 0.85f
                    moveTo(cx - w, bot)
                    lineTo(cx - w, top + w)
                    arcTo(RectF(cx - w, top, cx + w, top + 2 * w), 180f, 180f, false)
                    lineTo(cx + w, bot)
                    lineTo(cx + w * 0.45f, bot)
                    lineTo(cx + w * 0.45f, top + w)
                    arcTo(RectF(cx - w * 0.45f, top + w * 0.55f, cx + w * 0.45f, top + w * 1.45f), 0f, -180f, false)
                    lineTo(cx - w * 0.45f, bot)
                    close()
                }
                canvas.drawPath(outer, fillPaint)
                canvas.drawCircle(cx, cy + r * 0.48f, r * 0.22f, accentPaint)
            }

            LogoIconType.HEX_CORE -> {
                strokePaint.strokeWidth = size * 0.085f
                val hex = drawFramePath(BadgeFrame.HEXAGON, cx, cy, r * 0.88f, 0f)
                canvas.drawPath(hex, strokePaint)
                val innerHex = drawFramePath(BadgeFrame.HEXAGON, cx, cy, r * 0.45f, 0f)
                canvas.drawPath(innerHex, fillPaint)
            }

            LogoIconType.FLAME -> {
                val flame = Path().apply {
                    moveTo(cx + r * 0.05f, cy - r * 0.95f)
                    cubicTo(cx + r * 0.85f, cy - r * 0.2f, cx + r * 0.85f, cy + r * 0.78f, cx, cy + r * 0.88f)
                    cubicTo(cx - r * 0.85f, cy + r * 0.78f, cx - r * 0.82f, cy - r * 0.1f, cx - r * 0.2f, cy - r * 0.45f)
                    cubicTo(cx - r * 0.28f, cy - r * 0.05f, cx - r * 0.05f, cy + r * 0.1f, cx + r * 0.05f, cy - r * 0.95f)
                    close()
                }
                canvas.drawPath(flame, fillPaint)
                val core = Path().apply {
                    moveTo(cx, cy + r * 0.05f)
                    cubicTo(cx + r * 0.35f, cy + r * 0.35f, cx + r * 0.3f, cy + r * 0.78f, cx, cy + r * 0.82f)
                    cubicTo(cx - r * 0.3f, cy + r * 0.78f, cx - r * 0.35f, cy + r * 0.35f, cx, cy + r * 0.05f)
                    close()
                }
                val corePaint = Paint(fillPaint).apply { this.color = secondaryAccentColor }
                canvas.drawPath(core, corePaint)
            }

            LogoIconType.WING -> {
                for (i in 0 until 3) {
                    val scale = 1f - i * 0.22f
                    val yOff = i * r * 0.32f - r * 0.28f
                    val wing = Path().apply {
                        moveTo(cx - r * 0.88f * scale, cy + yOff)
                        quadTo(cx, cy + yOff - r * 0.42f, cx + r * 0.92f, cy + yOff - r * 0.28f)
                        quadTo(cx + r * 0.2f, cy + yOff + r * 0.18f, cx - r * 0.88f * scale, cy + yOff)
                        close()
                    }
                    fillPaint.alpha = 255 - i * 45
                    canvas.drawPath(wing, fillPaint)
                }
            }

            LogoIconType.TARGET -> {
                strokePaint.strokeWidth = size * 0.08f
                canvas.drawCircle(cx, cy, r * 0.86f, strokePaint)
                canvas.drawCircle(cx, cy, r * 0.52f, strokePaint)
                canvas.drawCircle(cx, cy, r * 0.22f, fillPaint)
            }

            LogoIconType.DIAMOND -> {
                val top = Path().apply {
                    moveTo(cx - r * 0.55f, cy - r * 0.65f)
                    lineTo(cx + r * 0.55f, cy - r * 0.65f)
                    lineTo(cx + r * 0.92f, cy - r * 0.15f)
                    lineTo(cx - r * 0.92f, cy - r * 0.15f)
                    close()
                }
                val bottom = Path().apply {
                    moveTo(cx - r * 0.92f, cy - r * 0.15f)
                    lineTo(cx + r * 0.92f, cy - r * 0.15f)
                    lineTo(cx, cy + r * 0.85f)
                    close()
                }
                canvas.drawPath(top, accentPaint)
                canvas.drawPath(bottom, fillPaint)
            }

            LogoIconType.MOON_SUN -> {
                canvas.drawCircle(cx + r * 0.28f, cy - r * 0.25f, r * 0.42f, accentPaint)
                val moon = Path().apply {
                    addCircle(cx - r * 0.15f, cy + r * 0.1f, r * 0.68f, Path.Direction.CW)
                }
                val cut = Path().apply {
                    addCircle(cx + r * 0.16f, cy - r * 0.12f, r * 0.58f, Path.Direction.CW)
                }
                moon.op(cut, Path.Op.DIFFERENCE)
                canvas.drawPath(moon, fillPaint)
            }

            LogoIconType.GRID -> {
                val cell = r * 0.72f
                val gap = r * 0.14f
                val rad = r * 0.16f
                canvas.drawRoundRect(RectF(cx - cell - gap / 2, cy - cell - gap / 2, cx - gap / 2, cy - gap / 2), rad, rad, fillPaint)
                canvas.drawRoundRect(RectF(cx + gap / 2, cy - cell - gap / 2, cx + cell + gap / 2, cy - gap / 2), rad, rad, accentPaint)
                canvas.drawRoundRect(RectF(cx - cell - gap / 2, cy + gap / 2, cx - gap / 2, cy + cell + gap / 2), rad, rad, accentPaint)
                canvas.drawRoundRect(RectF(cx + gap / 2, cy + gap / 2, cx + cell + gap / 2, cy + cell + gap / 2), rad, rad, fillPaint)
            }

            LogoIconType.SHIELD -> {
                val outer = drawFramePath(BadgeFrame.SHIELD, cx, cy, r * 0.9f, 0f)
                canvas.drawPath(outer, accentPaint)
                val check = Path().apply {
                    moveTo(cx - r * 0.36f, cy + r * 0.02f)
                    lineTo(cx - r * 0.08f, cy + r * 0.32f)
                    lineTo(cx + r * 0.42f, cy - r * 0.26f)
                }
                strokePaint.strokeWidth = size * 0.11f
                canvas.drawPath(check, strokePaint)
            }

            LogoIconType.APERTURE -> {
                strokePaint.strokeWidth = size * 0.075f
                canvas.drawCircle(cx, cy, r * 0.88f, strokePaint)
                for (i in 0 until 6) {
                    val angle = (i * 60f) * PI.toFloat() / 180f
                    val x1 = cx + cos(angle) * r * 0.32f
                    val y1 = cy + sin(angle) * r * 0.32f
                    val nextAngle = ((i + 1.4f) * 60f) * PI.toFloat() / 180f
                    val x2 = cx + cos(nextAngle) * r * 0.84f
                    val y2 = cy + sin(nextAngle) * r * 0.84f
                    canvas.drawLine(x1, y1, x2, y2, strokePaint)
                }
            }

            LogoIconType.DROP -> {
                val drop = Path().apply {
                    moveTo(cx, cy - r * 0.92f)
                    cubicTo(cx + r * 0.78f, cy - r * 0.05f, cx + r * 0.78f, cy + r * 0.88f, cx, cy + r * 0.88f)
                    cubicTo(cx - r * 0.78f, cy + r * 0.88f, cx - r * 0.78f, cy - r * 0.05f, cx, cy - r * 0.92f)
                    close()
                }
                canvas.drawPath(drop, fillPaint)
                val highlight = Path().apply {
                    moveTo(cx - r * 0.28f, cy + r * 0.12f)
                    quadTo(cx - r * 0.35f, cy + r * 0.45f, cx - r * 0.08f, cy + r * 0.56f)
                }
                val hiPaint = Paint(strokePaint).apply {
                    this.color = secondaryAccentColor
                    strokeWidth = size * 0.06f
                }
                canvas.drawPath(highlight, hiPaint)
            }

            LogoIconType.SPIRAL -> {
                strokePaint.strokeWidth = size * 0.095f
                val spiral = Path()
                val steps = 72
                for (i in 0..steps) {
                    val t = i.toFloat() / steps
                    val theta = t * 4.2f * PI.toFloat()
                    val rad = r * 0.1f + r * 0.8f * t
                    val px = cx + cos(theta) * rad
                    val py = cy + sin(theta) * rad
                    if (i == 0) spiral.moveTo(px, py) else spiral.lineTo(px, py)
                }
                canvas.drawPath(spiral, strokePaint)
            }

            LogoIconType.MONOGRAM -> {
                strokePaint.strokeWidth = size * 0.07f
                canvas.drawCircle(cx, cy, r * 0.88f, strokePaint)
                val initials = extractInitials(brandName)
                val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    this.color = color
                    textAlign = Paint.Align.CENTER
                    textSize = size * if (initials.length > 1) 0.44f else 0.54f
                    this.typeface = typeface ?: Typeface.DEFAULT_BOLD
                    isFakeBoldText = true
                }
                val fm = textPaint.fontMetrics
                val textY = cy - (fm.ascent + fm.descent) / 2f
                canvas.drawText(initials, cx, textY, textPaint)
            }
        }
    }

    private fun extractInitials(brandName: String): String {
        val words = brandName.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }
        return when {
            words.isEmpty() -> "LC"
            words.size == 1 -> words[0].take(2).uppercase()
            else -> "${words[0].first()}${words[1].first()}".uppercase()
        }
    }
}
