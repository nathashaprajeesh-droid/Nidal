package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.model.BackgroundStyle
import com.example.model.BadgeFrame
import com.example.model.LogoIconType
import com.example.model.LogoLayout
import com.example.model.LogoSpec
import com.example.ui.theme.LogoFontOption

@Entity(tableName = "logo_projects")
data class LogoProjectEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val brandName: String,
    val tagline: String,
    val iconType: String,
    val layout: String,
    val badgeFrame: String,
    val backgroundStyle: String,
    val fontName: String,
    val backgroundColorArgb: Long,
    val backgroundSecondaryArgb: Long,
    val iconColorArgb: Long,
    val textColorArgb: Long,
    val taglineColorArgb: Long,
    val borderColorArgb: Long,
    val borderWidthDp: Float,
    val cornerRadiusRatio: Float,
    val iconScale: Float,
    val textScale: Float,
    val letterSpacingEm: Float,
    val iconRotationDeg: Float,
    val elementSpacingRatio: Float,
    val showDivider: Boolean,
    val updatedAt: Long
) {
    fun toSpec(): LogoSpec = LogoSpec(
        id = id,
        brandName = brandName,
        tagline = tagline,
        iconType = LogoIconType.fromName(iconType),
        layout = LogoLayout.fromName(layout),
        badgeFrame = BadgeFrame.fromName(badgeFrame),
        backgroundStyle = BackgroundStyle.fromName(backgroundStyle),
        font = LogoFontOption.fromName(fontName),
        backgroundColorArgb = backgroundColorArgb,
        backgroundSecondaryArgb = backgroundSecondaryArgb,
        iconColorArgb = iconColorArgb,
        textColorArgb = textColorArgb,
        taglineColorArgb = taglineColorArgb,
        borderColorArgb = borderColorArgb,
        borderWidthDp = borderWidthDp,
        cornerRadiusRatio = cornerRadiusRatio,
        iconScale = iconScale,
        textScale = textScale,
        letterSpacingEm = letterSpacingEm,
        iconRotationDeg = iconRotationDeg,
        elementSpacingRatio = elementSpacingRatio,
        showDivider = showDivider,
        updatedAt = updatedAt
    )

    companion object {
        fun fromSpec(spec: LogoSpec): LogoProjectEntity = LogoProjectEntity(
            id = spec.id,
            brandName = spec.brandName,
            tagline = spec.tagline,
            iconType = spec.iconType.name,
            layout = spec.layout.name,
            badgeFrame = spec.badgeFrame.name,
            backgroundStyle = spec.backgroundStyle.name,
            fontName = spec.font.name,
            backgroundColorArgb = spec.backgroundColorArgb,
            backgroundSecondaryArgb = spec.backgroundSecondaryArgb,
            iconColorArgb = spec.iconColorArgb,
            textColorArgb = spec.textColorArgb,
            taglineColorArgb = spec.taglineColorArgb,
            borderColorArgb = spec.borderColorArgb,
            borderWidthDp = spec.borderWidthDp,
            cornerRadiusRatio = spec.cornerRadiusRatio,
            iconScale = spec.iconScale,
            textScale = spec.textScale,
            letterSpacingEm = spec.letterSpacingEm,
            iconRotationDeg = spec.iconRotationDeg,
            elementSpacingRatio = spec.elementSpacingRatio,
            showDivider = spec.showDivider,
            updatedAt = System.currentTimeMillis()
        )
    }
}
