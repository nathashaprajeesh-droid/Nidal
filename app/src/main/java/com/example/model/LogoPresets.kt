package com.example.model

import com.example.ui.theme.LogoFontOption

object LogoPresets {

    val curatedPalettes: List<LogoPalette> = listOf(
        LogoPalette(
            name = "Obsidian Cobalt",
            bgPrimary = 0xFF121622L,
            bgSecondary = 0xFF243980L,
            iconColor = 0xFF6B8CFFL,
            textColor = 0xFFF8F7F4L,
            taglineColor = 0xFFA4B1D1L,
            borderColor = 0xFF39509EL
        ),
        LogoPalette(
            name = "Swiss Alabaster",
            bgPrimary = 0xFFF7F5F0L,
            bgSecondary = 0xFFEBE6DCL,
            iconColor = 0xFFFF5630L,
            textColor = 0xFF13161FL,
            taglineColor = 0xFF5D6475L,
            borderColor = 0xFF13161FL
        ),
        LogoPalette(
            name = "Espresso Gold",
            bgPrimary = 0xFF1D1714L,
            bgSecondary = 0xFF362820L,
            iconColor = 0xFFD9A45BL,
            textColor = 0xFFF9F3E8L,
            taglineColor = 0xFFC5B197L,
            borderColor = 0xFFD9A45BL
        ),
        LogoPalette(
            name = "Botanical Sage",
            bgPrimary = 0xFF162A24L,
            bgSecondary = 0xFF23473CL,
            iconColor = 0xFF7CE0B8L,
            textColor = 0xFFF3F8F5L,
            taglineColor = 0xFFA6CEC0L,
            borderColor = 0xFF478C74L
        ),
        LogoPalette(
            name = "Coral Punch",
            bgPrimary = 0xFFFF5630L,
            bgSecondary = 0xFFD92B1EL,
            iconColor = 0xFFFFFFFFL,
            textColor = 0xFFFFFFFFL,
            taglineColor = 0xFFFFE2DBL,
            borderColor = 0xFFFFFFFFL
        ),
        LogoPalette(
            name = "Arctic Mint",
            bgPrimary = 0xFFECF9F5L,
            bgSecondary = 0xFFD0EFE5L,
            iconColor = 0xFF008761L,
            textColor = 0xFF0B2A22L,
            taglineColor = 0xFF3B6B5CL,
            borderColor = 0xFF00A878L
        ),
        LogoPalette(
            name = "Cyber Violet",
            bgPrimary = 0xFF171126L,
            bgSecondary = 0xFF3E1E78L,
            iconColor = 0xFFC084FCL,
            textColor = 0xFFF8F5FFL,
            taglineColor = 0xFFB8A3D9L,
            borderColor = 0xFF7E49D9L
        ),
        LogoPalette(
            name = "Terracotta Clay",
            bgPrimary = 0xFFFBF1EBL,
            bgSecondary = 0xFFF2DDD0L,
            iconColor = 0xFFC45531L,
            textColor = 0xFF2B1A14L,
            taglineColor = 0xFF7D584AL,
            borderColor = 0xFFC45531L
        ),
        LogoPalette(
            name = "Midnight Cyan",
            bgPrimary = 0xFF0B1924L,
            bgSecondary = 0xFF0F3B52L,
            iconColor = 0xFF38BDF8L,
            textColor = 0xFFF0F9FFL,
            taglineColor = 0xFF93C5FDL,
            borderColor = 0xFF0EA5E9L
        ),
        LogoPalette(
            name = "Monochrome Ink",
            bgPrimary = 0xFF111111L,
            bgSecondary = 0xFF2A2A2AL,
            iconColor = 0xFFFFFFFFL,
            textColor = 0xFFFFFFFFL,
            taglineColor = 0xFFAAAAAAAL,
            borderColor = 0xFF555555L
        ),
        LogoPalette(
            name = "Amber Athletic",
            bgPrimary = 0xFF181A20L,
            bgSecondary = 0xFF2C303BL,
            iconColor = 0xFFFFB020L,
            textColor = 0xFFFFFFFFL,
            taglineColor = 0xFFB0B7C6L,
            borderColor = 0xFFFFB020L
        ),
        LogoPalette(
            name = "Royal Crimson",
            bgPrimary = 0xFF260D16L,
            bgSecondary = 0xFF5C162EL,
            iconColor = 0xFFFCA5A5L,
            textColor = 0xFFFFF5F6L,
            taglineColor = 0xFFE2B4BCL,
            borderColor = 0xFFBE3455L
        )
    )

    val quickSwatches: List<Long> = listOf(
        0xFFFFFFFFL, 0xFFF7F5F0L, 0xFF121622L, 0xFF1D1714L,
        0xFF2E5CFFL, 0xFF6B8CFFL, 0xFF38BDF8L, 0xFF00A878L,
        0xFF7CE0B8L, 0xFFFF5630L, 0xFFFFB020L, 0xFFD9A45BL,
        0xFFC084FCL, 0xFFBE3455L, 0xFFC45531L, 0xFF64748BL
    )

    val blankStarter: LogoSpec = LogoSpec(
        brandName = "BRAND",
        tagline = "YOUR TAGLINE",
        iconType = LogoIconType.PRISM,
        layout = LogoLayout.ICON_TOP,
        badgeFrame = BadgeFrame.ROUNDED_SQUARE,
        backgroundStyle = BackgroundStyle.LINEAR_GRADIENT,
        font = LogoFontOption.SPACE_GROTESK,
        backgroundColorArgb = 0xFF141824L,
        backgroundSecondaryArgb = 0xFF243980L,
        iconColorArgb = 0xFF6B8CFFL,
        textColorArgb = 0xFFF7F5F0L,
        taglineColorArgb = 0xFFA4B1D1L,
        borderColorArgb = 0xFF39509EL,
        borderWidthDp = 2f
    )

    val templates: List<LogoTemplate> = listOf(
        LogoTemplate(
            templateId = "novatech",
            title = "NovaTech",
            category = TemplateCategory.TECH,
            spec = LogoSpec(
                brandName = "NOVATECH",
                tagline = "CLOUD SYSTEMS",
                iconType = LogoIconType.HEX_CORE,
                layout = LogoLayout.ICON_TOP,
                badgeFrame = BadgeFrame.ROUNDED_SQUARE,
                backgroundStyle = BackgroundStyle.RADIAL_GLOW,
                font = LogoFontOption.SPACE_GROTESK,
                backgroundColorArgb = 0xFF0F172AL,
                backgroundSecondaryArgb = 0xFF1E3A8AL,
                iconColorArgb = 0xFF38BDF8L,
                textColorArgb = 0xFFF8FAFC,
                taglineColorArgb = 0xFF94A3B8L,
                borderColorArgb = 0xFF38BDF8L,
                borderWidthDp = 1.5f,
                cornerRadiusRatio = 0.24f,
                letterSpacingEm = 0.16f
            )
        ),
        LogoTemplate(
            templateId = "velvet_roast",
            title = "Velvet Roast",
            category = TemplateCategory.LIFESTYLE,
            spec = LogoSpec(
                brandName = "Velvet Roast",
                tagline = "ARTISAN ROASTERY",
                iconType = LogoIconType.FLAME,
                layout = LogoLayout.BADGE_STACK,
                badgeFrame = BadgeFrame.CIRCLE,
                backgroundStyle = BackgroundStyle.SOLID,
                font = LogoFontOption.PLAYFAIR,
                backgroundColorArgb = 0xFF1D1714L,
                backgroundSecondaryArgb = 0xFF362820L,
                iconColorArgb = 0xFFD9A45BL,
                textColorArgb = 0xFFF9F3E8L,
                taglineColorArgb = 0xFFC5B197L,
                borderColorArgb = 0xFFD9A45BL,
                borderWidthDp = 2.5f,
                cornerRadiusRatio = 0.5f,
                letterSpacingEm = 0.04f,
                showDivider = true
            )
        ),
        LogoTemplate(
            templateId = "pulsefit",
            title = "PulseFit",
            category = TemplateCategory.CREATIVE,
            spec = LogoSpec(
                brandName = "PULSEFIT",
                tagline = "ATHLETIC CLUB",
                iconType = LogoIconType.BOLT,
                layout = LogoLayout.ICON_LEFT,
                badgeFrame = BadgeFrame.SHIELD,
                backgroundStyle = BackgroundStyle.SPLIT_DIAGONAL,
                font = LogoFontOption.OSWALD,
                backgroundColorArgb = 0xFF181A20L,
                backgroundSecondaryArgb = 0xFF282C36L,
                iconColorArgb = 0xFFFF5630L,
                textColorArgb = 0xFFFFFFFFL,
                taglineColorArgb = 0xFFB0B7C6L,
                borderColorArgb = 0xFFFF5630L,
                borderWidthDp = 2.5f,
                letterSpacingEm = 0.10f
            )
        ),
        LogoTemplate(
            templateId = "aether_labs",
            title = "Aether Labs",
            category = TemplateCategory.TECH,
            spec = LogoSpec(
                brandName = "AETHER",
                tagline = "QUANTUM LABS",
                iconType = LogoIconType.ORBIT,
                layout = LogoLayout.ICON_TOP,
                badgeFrame = BadgeFrame.HEXAGON,
                backgroundStyle = BackgroundStyle.LINEAR_GRADIENT,
                font = LogoFontOption.JETBRAINS_MONO,
                backgroundColorArgb = 0xFF0B1924L,
                backgroundSecondaryArgb = 0xFF134E6FL,
                iconColorArgb = 0xFF5EEAD4L,
                textColorArgb = 0xFFF0FDFAL,
                taglineColorArgb = 0xFF99F6E4L,
                borderColorArgb = 0xFF2DD4BFL,
                borderWidthDp = 2f,
                letterSpacingEm = 0.22f
            )
        ),
        LogoTemplate(
            templateId = "bloom_studio",
            title = "Bloom Studio",
            category = TemplateCategory.LIFESTYLE,
            spec = LogoSpec(
                brandName = "Bloom",
                tagline = "BOTANICAL STUDIO",
                iconType = LogoIconType.LEAF,
                layout = LogoLayout.ICON_TOP,
                badgeFrame = BadgeFrame.ARCH,
                backgroundStyle = BackgroundStyle.SOLID,
                font = LogoFontOption.PACIFICO,
                backgroundColorArgb = 0xFFECF9F5L,
                backgroundSecondaryArgb = 0xFFD0EFE5L,
                iconColorArgb = 0xFF008761L,
                textColorArgb = 0xFF0B2A22L,
                taglineColorArgb = 0xFF3B6B5CL,
                borderColorArgb = 0xFF00A878L,
                borderWidthDp = 2f,
                letterSpacingEm = 0.02f,
                showDivider = true
            )
        ),
        LogoTemplate(
            templateId = "maison_aurelia",
            title = "Maison Aurelia",
            category = TemplateCategory.LUXURY,
            spec = LogoSpec(
                brandName = "AURELIA",
                tagline = "HAUTE HORLOGERIE",
                iconType = LogoIconType.CROWN,
                layout = LogoLayout.BADGE_STACK,
                badgeFrame = BadgeFrame.DIAMOND,
                backgroundStyle = BackgroundStyle.RADIAL_GLOW,
                font = LogoFontOption.LORA,
                backgroundColorArgb = 0xFF141218L,
                backgroundSecondaryArgb = 0xFF33293EL,
                iconColorArgb = 0xFFE5C07BL,
                textColorArgb = 0xFFFAF6EFL,
                taglineColorArgb = 0xFFCDBBA0L,
                borderColorArgb = 0xFFE5C07BL,
                borderWidthDp = 1.5f,
                letterSpacingEm = 0.20f,
                showDivider = true
            )
        ),
        LogoTemplate(
            templateId = "kanso_arch",
            title = "Kanso Living",
            category = TemplateCategory.MINIMAL,
            spec = LogoSpec(
                brandName = "KANSO",
                tagline = "ARCHITECTURE",
                iconType = LogoIconType.ARCH,
                layout = LogoLayout.ICON_TOP,
                badgeFrame = BadgeFrame.NONE,
                backgroundStyle = BackgroundStyle.SOLID,
                font = LogoFontOption.MONTSERRAT,
                backgroundColorArgb = 0xFFF7F5F0L,
                backgroundSecondaryArgb = 0xFFEAE5D9L,
                iconColorArgb = 0xFFC45531L,
                textColorArgb = 0xFF13161FL,
                taglineColorArgb = 0xFF646B7AL,
                borderColorArgb = 0xFF13161FL,
                borderWidthDp = 0f,
                cornerRadiusRatio = 0.16f,
                letterSpacingEm = 0.24f
            )
        ),
        LogoTemplate(
            templateId = "apex_summit",
            title = "Apex Summit",
            category = TemplateCategory.MINIMAL,
            spec = LogoSpec(
                brandName = "APEX",
                tagline = "VENTURE CAPITAL",
                iconType = LogoIconType.PEAK,
                layout = LogoLayout.ICON_LEFT,
                badgeFrame = BadgeFrame.ROUNDED_SQUARE,
                backgroundStyle = BackgroundStyle.LINEAR_GRADIENT,
                font = LogoFontOption.MONTSERRAT,
                backgroundColorArgb = 0xFF111111L,
                backgroundSecondaryArgb = 0xFF2D313DL,
                iconColorArgb = 0xFFFFFFFFL,
                textColorArgb = 0xFFFFFFFFL,
                taglineColorArgb = 0xFF9CA3AFL,
                borderColorArgb = 0xFF4B5563L,
                borderWidthDp = 1.5f,
                letterSpacingEm = 0.18f
            )
        ),
        LogoTemplate(
            templateId = "prism_audio",
            title = "Prism Audio",
            category = TemplateCategory.CREATIVE,
            spec = LogoSpec(
                brandName = "PRISM",
                tagline = "SONIC STUDIO",
                iconType = LogoIconType.APERTURE,
                layout = LogoLayout.WATERMARK,
                badgeFrame = BadgeFrame.CIRCLE,
                backgroundStyle = BackgroundStyle.LINEAR_GRADIENT,
                font = LogoFontOption.SPACE_GROTESK,
                backgroundColorArgb = 0xFF1A1033L,
                backgroundSecondaryArgb = 0xFF4C1D95L,
                iconColorArgb = 0xFFC084FCL,
                textColorArgb = 0xFFFFFFFFL,
                taglineColorArgb = 0xFFDDD6FEL,
                borderColorArgb = 0xFFA855F7L,
                borderWidthDp = 2f,
                letterSpacingEm = 0.22f
            )
        ),
        LogoTemplate(
            templateId = "monogram_atelier",
            title = "Monogram Crest",
            category = TemplateCategory.LUXURY,
            spec = LogoSpec(
                brandName = "VALE & CO",
                tagline = "FINE TAILORING",
                iconType = LogoIconType.MONOGRAM,
                layout = LogoLayout.ICON_TOP,
                badgeFrame = BadgeFrame.CIRCLE,
                backgroundStyle = BackgroundStyle.SOLID,
                font = LogoFontOption.PLAYFAIR,
                backgroundColorArgb = 0xFF260D16L,
                backgroundSecondaryArgb = 0xFF5C162EL,
                iconColorArgb = 0xFFFCA5A5L,
                textColorArgb = 0xFFFFF5F6L,
                taglineColorArgb = 0xFFE2B4BCL,
                borderColorArgb = 0xFFFCA5A5L,
                borderWidthDp = 2f,
                letterSpacingEm = 0.16f,
                showDivider = true
            )
        )
    )
}
