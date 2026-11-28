package com.example

import com.example.data.LogoProjectEntity
import com.example.model.LogoIconType
import com.example.model.LogoLayout
import com.example.model.LogoPresets
import com.example.ui.theme.LogoFontOption
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun templates_and_palettes_are_valid() {
        assertTrue(LogoPresets.templates.size >= 8)
        assertTrue(LogoPresets.curatedPalettes.size >= 10)
        assertEquals(24, LogoIconType.entries.size)
        assertEquals(8, LogoFontOption.entries.size)
    }

    @Test
    fun entity_roundtrip_preserves_logo_spec() {
        LogoPresets.templates.forEach { template ->
            val entity = LogoProjectEntity.fromSpec(template.spec)
            val restored = entity.toSpec()
            assertEquals(template.spec.brandName, restored.brandName)
            assertEquals(template.spec.tagline, restored.tagline)
            assertEquals(template.spec.iconType, restored.iconType)
            assertEquals(template.spec.layout, restored.layout)
            assertEquals(template.spec.badgeFrame, restored.badgeFrame)
            assertEquals(template.spec.backgroundStyle, restored.backgroundStyle)
            assertEquals(template.spec.font, restored.font)
        }
    }

    @Test
    fun enum_fallbacks_handle_unknown_values() {
        assertEquals(LogoIconType.PRISM, LogoIconType.fromName("UNKNOWN"))
        assertEquals(LogoLayout.ICON_TOP, LogoLayout.fromName("UNKNOWN"))
        assertEquals(LogoFontOption.SPACE_GROTESK, LogoFontOption.fromName("UNKNOWN"))
    }
}
