package com.example.model

import com.example.ui.theme.LogoFontOption

enum class LogoIconType(val label: String, val tag: String) {
    PRISM("Prism", "Geometric"),
    PEAK("Peak", "Outdoor"),
    ORBIT("Orbit", "Tech"),
    BOLT("Bolt", "Energy"),
    CROWN("Crown", "Luxury"),
    LEAF("Leaf", "Eco"),
    WAVE("Wave", "Fluid"),
    CUBE("Cube", "3D"),
    INFINITY("Infinity", "Loop"),
    COMPASS("Compass", "Explore"),
    SPARK("Spark", "Creative"),
    ARCH("Arch", "Architect"),
    HEX_CORE("Hex Core", "System"),
    FLAME("Flame", "Craft"),
    WING("Wing", "Speed"),
    TARGET("Target", "Focus"),
    DIAMOND("Diamond", "Gem"),
    MOON_SUN("Eclipse", "Zen"),
    GRID("Matrix", "Studio"),
    SHIELD("Shield", "Trust"),
    APERTURE("Lens", "Photo"),
    DROP("Drop", "Pure"),
    SPIRAL("Spiral", "Motion"),
    MONOGRAM("Initials", "Letter");

    companion object {
        fun fromName(name: String): LogoIconType =
            entries.firstOrNull { it.name == name } ?: PRISM
    }
}

enum class LogoLayout(val label: String) {
    ICON_TOP("Stacked"),
    ICON_LEFT("Icon Left"),
    ICON_RIGHT("Icon Right"),
    BADGE_STACK("Crest"),
    WATERMARK("Backdrop"),
    WORDMARK_ONLY("Wordmark");

    companion object {
        fun fromName(name: String): LogoLayout =
            entries.firstOrNull { it.name == name } ?: ICON_TOP
    }
}

enum class BadgeFrame(val label: String) {
    NONE("Open"),
    ROUNDED_SQUARE("Rounded"),
    CIRCLE("Circle"),
    HEXAGON("Hexagon"),
    SHIELD("Shield"),
    ARCH("Arch"),
    DIAMOND("Diamond");

    companion object {
        fun fromName(name: String): BadgeFrame =
            entries.firstOrNull { it.name == name } ?: ROUNDED_SQUARE
    }
}

enum class BackgroundStyle(val label: String) {
    SOLID("Solid"),
    LINEAR_GRADIENT("Linear"),
    RADIAL_GLOW("Radial"),
    SPLIT_DIAGONAL("Split"),
    TRANSPARENT("Clear");

    companion object {
        fun fromName(name: String): BackgroundStyle =
            entries.firstOrNull { it.name == name } ?: SOLID
    }
}

enum class TemplateCategory(val label: String) {
    ALL("All"),
    TECH("Tech"),
    LUXURY("Luxury"),
    MINIMAL("Minimal"),
    CREATIVE("Creative"),
    LIFESTYLE("Lifestyle")
}

data class LogoSpec(
    val id: Long = 0L,
    val brandName: String = "NOVACRAFT",
    val tagline: String = "DESIGN STUDIO",
    val iconType: LogoIconType = LogoIconType.PRISM,
    val layout: LogoLayout = LogoLayout.ICON_TOP,
    val badgeFrame: BadgeFrame = BadgeFrame.ROUNDED_SQUARE,
    val backgroundStyle: BackgroundStyle = BackgroundStyle.LINEAR_GRADIENT,
    val font: LogoFontOption = LogoFontOption.SPACE_GROTESK,
    val backgroundColorArgb: Long = 0xFF141824L,
    val backgroundSecondaryArgb: Long = 0xFF25356BL,
    val iconColorArgb: Long = 0xFF6B8CFFL,
    val textColorArgb: Long = 0xFFF7F5F0L,
    val taglineColorArgb: Long = 0xFFAAB4CCL,
    val borderColorArgb: Long = 0xFF3A497AL,
    val borderWidthDp: Float = 2f,
    val cornerRadiusRatio: Float = 0.22f,
    val iconScale: Float = 1.0f,
    val textScale: Float = 1.0f,
    val letterSpacingEm: Float = 0.12f,
    val iconRotationDeg: Float = 0f,
    val elementSpacingRatio: Float = 1.0f,
    val showDivider: Boolean = false,
    val updatedAt: Long = System.currentTimeMillis()
)

data class LogoTemplate(
    val templateId: String,
    val title: String,
    val category: TemplateCategory,
    val spec: LogoSpec
)

data class LogoPalette(
    val name: String,
    val bgPrimary: Long,
    val bgSecondary: Long,
    val iconColor: Long,
    val textColor: Long,
    val taglineColor: Long,
    val borderColor: Long
)
