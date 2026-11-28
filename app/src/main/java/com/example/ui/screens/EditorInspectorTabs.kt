package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.LayersClear
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.BackgroundStyle
import com.example.model.BadgeFrame
import com.example.model.LogoIconType
import com.example.model.LogoLayout
import com.example.model.LogoPalette
import com.example.model.LogoPresets
import com.example.model.LogoSpec
import com.example.ui.ColorTarget
import com.example.ui.components.EmblemPreviewIcon
import com.example.ui.components.LogoCanvas
import com.example.ui.theme.LogoFontOption
import kotlin.math.roundToInt

@Composable
fun TextTabContent(
    spec: LogoSpec,
    onUpdateSpec: (recordHistory: Boolean, (LogoSpec) -> LogoSpec) -> Unit,
    onCaptureCheckpoint: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            OutlinedTextField(
                value = spec.brandName,
                onValueChange = { value ->
                    onUpdateSpec(true) { it.copy(brandName = value.take(28)) }
                },
                label = { Text(stringResource(R.string.label_brand_name)) },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("brand_name_input")
            )
        }
        item {
            OutlinedTextField(
                value = spec.tagline,
                onValueChange = { value ->
                    onUpdateSpec(true) { it.copy(tagline = value.take(36)) }
                },
                label = { Text(stringResource(R.string.label_tagline)) },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("tagline_input")
            )
        }
        item {
            SectionLabel(stringResource(R.string.label_font_family))
            Spacer(modifier = Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(LogoFontOption.entries) { fontOption ->
                    val selected = spec.font == fontOption
                    Surface(
                        onClick = { onUpdateSpec(true) { it.copy(font = fontOption) } },
                        shape = RoundedCornerShape(14.dp),
                        color = if (selected) {
                            MaterialTheme.colorScheme.primaryContainer
                        } else {
                            MaterialTheme.colorScheme.surface
                        },
                        border = BorderStroke(
                            width = if (selected) 2.dp else 1.dp,
                            color = if (selected) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.outline
                            }
                        ),
                        modifier = Modifier
                            .width(126.dp)
                            .minimumInteractiveComponentSize()
                            .testTag("font_option_${fontOption.name.lowercase()}")
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "Aa",
                                fontFamily = fontOption.fontFamily,
                                fontSize = 22.sp,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = fontOption.displayName,
                                style = MaterialTheme.typography.labelLarge,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = fontOption.vibeLabel,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
        item {
            StudioSliderRow(
                label = stringResource(R.string.label_text_size),
                value = spec.textScale,
                valueRange = 0.65f..1.45f,
                valueLabel = "${(spec.textScale * 100).roundToInt()}%",
                onStartDrag = onCaptureCheckpoint,
                onValueChange = { v -> onUpdateSpec(false) { it.copy(textScale = v) } },
                testTag = "text_scale_slider"
            )
        }
        item {
            StudioSliderRow(
                label = stringResource(R.string.label_letter_spacing),
                value = spec.letterSpacingEm,
                valueRange = 0f..0.4f,
                valueLabel = String.format("%.2f", spec.letterSpacingEm),
                onStartDrag = onCaptureCheckpoint,
                onValueChange = { v -> onUpdateSpec(false) { it.copy(letterSpacingEm = v) } },
                testTag = "letter_spacing_slider"
            )
        }
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .clickable {
                        onUpdateSpec(true) { it.copy(showDivider = !it.showDivider) }
                    },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = stringResource(R.string.label_show_divider),
                    style = MaterialTheme.typography.bodyLarge
                )
                Switch(
                    checked = spec.showDivider,
                    onCheckedChange = { checked ->
                        onUpdateSpec(true) { it.copy(showDivider = checked) }
                    },
                    modifier = Modifier.testTag("divider_switch")
                )
            }
        }
    }
}

@Composable
fun EmblemTabContent(
    spec: LogoSpec,
    onUpdateSpec: (recordHistory: Boolean, (LogoSpec) -> LogoSpec) -> Unit,
    onCaptureCheckpoint: () -> Unit
) {
    val iconRows = LogoIconType.entries.chunked(4)
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            SectionLabel("Vector Mark (${LogoIconType.entries.size})")
        }
        items(iconRows) { rowIcons ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                rowIcons.forEach { iconType ->
                    val selected = spec.iconType == iconType
                    Surface(
                        onClick = { onUpdateSpec(true) { it.copy(iconType = iconType) } },
                        shape = RoundedCornerShape(14.dp),
                        color = if (selected) {
                            MaterialTheme.colorScheme.primaryContainer
                        } else {
                            MaterialTheme.colorScheme.surface
                        },
                        border = BorderStroke(
                            width = if (selected) 2.dp else 1.dp,
                            color = if (selected) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.outline
                            }
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .testTag("emblem_option_${iconType.name.lowercase()}")
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 10.dp, horizontal = 4.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            EmblemPreviewIcon(
                                iconType = iconType,
                                tintArgb = if (selected) {
                                    MaterialTheme.colorScheme.primary.toArgb()
                                } else {
                                    MaterialTheme.colorScheme.onSurface.toArgb()
                                },
                                accentBgArgb = MaterialTheme.colorScheme.surface.toArgb(),
                                brandName = spec.brandName,
                                fontResId = spec.font.fontResId,
                                modifier = Modifier.size(32.dp)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = iconType.label,
                                style = MaterialTheme.typography.labelMedium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
        item {
            StudioSliderRow(
                label = stringResource(R.string.label_icon_size),
                value = spec.iconScale,
                valueRange = 0.55f..1.45f,
                valueLabel = "${(spec.iconScale * 100).roundToInt()}%",
                onStartDrag = onCaptureCheckpoint,
                onValueChange = { v -> onUpdateSpec(false) { it.copy(iconScale = v) } },
                testTag = "icon_scale_slider"
            )
        }
        item {
            StudioSliderRow(
                label = stringResource(R.string.label_icon_rotation),
                value = spec.iconRotationDeg,
                valueRange = -180f..180f,
                valueLabel = "${spec.iconRotationDeg.roundToInt()}°",
                onStartDrag = onCaptureCheckpoint,
                onValueChange = { v -> onUpdateSpec(false) { it.copy(iconRotationDeg = v) } },
                testTag = "icon_rotation_slider"
            )
        }
        item {
            StudioSliderRow(
                label = stringResource(R.string.label_icon_spacing),
                value = spec.elementSpacingRatio,
                valueRange = 0.4f..1.8f,
                valueLabel = "${(spec.elementSpacingRatio * 100).roundToInt()}%",
                onStartDrag = onCaptureCheckpoint,
                onValueChange = { v -> onUpdateSpec(false) { it.copy(elementSpacingRatio = v) } },
                testTag = "element_spacing_slider"
            )
        }
    }
}

@Composable
fun LayoutTabContent(
    spec: LogoSpec,
    onUpdateSpec: (recordHistory: Boolean, (LogoSpec) -> LogoSpec) -> Unit,
    onCaptureCheckpoint: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            SectionLabel(stringResource(R.string.label_layout_style))
            Spacer(modifier = Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(LogoLayout.entries) { layout ->
                    FilterChip(
                        selected = spec.layout == layout,
                        onClick = { onUpdateSpec(true) { it.copy(layout = layout) } },
                        label = { Text(layout.label) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("layout_chip_${layout.name.lowercase()}")
                    )
                }
            }
        }
        item {
            SectionLabel(stringResource(R.string.label_badge_frame))
            Spacer(modifier = Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(BadgeFrame.entries) { frame ->
                    FilterChip(
                        selected = spec.badgeFrame == frame,
                        onClick = { onUpdateSpec(true) { it.copy(badgeFrame = frame) } },
                        label = { Text(frame.label) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.secondary,
                            selectedLabelColor = MaterialTheme.colorScheme.onSecondary
                        ),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("frame_chip_${frame.name.lowercase()}")
                    )
                }
            }
        }
        item {
            StudioSliderRow(
                label = stringResource(R.string.label_corner_radius),
                value = spec.cornerRadiusRatio,
                valueRange = 0f..0.5f,
                valueLabel = "${(spec.cornerRadiusRatio * 200).roundToInt()}%",
                onStartDrag = onCaptureCheckpoint,
                onValueChange = { v -> onUpdateSpec(false) { it.copy(cornerRadiusRatio = v) } },
                testTag = "corner_radius_slider"
            )
        }
        item {
            StudioSliderRow(
                label = stringResource(R.string.label_border_width),
                value = spec.borderWidthDp,
                valueRange = 0f..6f,
                valueLabel = String.format("%.1f", spec.borderWidthDp),
                onStartDrag = onCaptureCheckpoint,
                onValueChange = { v -> onUpdateSpec(false) { it.copy(borderWidthDp = v) } },
                testTag = "border_width_slider"
            )
        }
    }
}

@Composable
fun ColorTabContent(
    spec: LogoSpec,
    selectedColorTarget: ColorTarget,
    currentTargetColorArgb: Long,
    onSelectColorTarget: (ColorTarget) -> Unit,
    onApplyPalette: (LogoPalette) -> Unit,
    onUpdateTargetColor: (Long) -> Unit,
    onUpdateBgStyle: (BackgroundStyle) -> Unit
) {
    val activeColor = Color(currentTargetColorArgb)

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            SectionLabel(stringResource(R.string.label_background_style))
            Spacer(modifier = Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(BackgroundStyle.entries) { style ->
                    FilterChip(
                        selected = spec.backgroundStyle == style,
                        onClick = { onUpdateBgStyle(style) },
                        label = { Text(style.label) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("bg_style_chip_${style.name.lowercase()}")
                    )
                }
            }
        }
        item {
            SectionLabel(stringResource(R.string.label_curated_palettes))
            Spacer(modifier = Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(LogoPresets.curatedPalettes) { palette ->
                    Surface(
                        onClick = { onApplyPalette(palette) },
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier
                            .width(128.dp)
                            .minimumInteractiveComponentSize()
                            .testTag("palette_card_${palette.name.lowercase().replace(" ", "_")}")
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                listOf(palette.bgPrimary, palette.bgSecondary, palette.iconColor, palette.textColor)
                                    .forEach { argb ->
                                        Box(
                                            modifier = Modifier
                                                .size(20.dp)
                                                .clip(CircleShape)
                                                .background(Color(argb))
                                                .border(0.5.dp, Color.Gray.copy(alpha = 0.4f), CircleShape)
                                        )
                                    }
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = palette.name,
                                style = MaterialTheme.typography.labelMedium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
        item {
            SectionLabel(stringResource(R.string.label_color_target))
            Spacer(modifier = Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(ColorTarget.entries) { target ->
                    FilterChip(
                        selected = selectedColorTarget == target,
                        onClick = { onSelectColorTarget(target) },
                        label = { Text(target.label) },
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("color_target_${target.name.lowercase()}")
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(LogoPresets.quickSwatches) { swatchArgb ->
                    val isSelected = (swatchArgb and 0xFFFFFFL) == (currentTargetColorArgb and 0xFFFFFFL)
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(Color(swatchArgb))
                            .border(
                                width = if (isSelected) 3.dp else 1.dp,
                                color = if (isSelected) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.outline
                                },
                                shape = CircleShape
                            )
                            .clickable { onUpdateTargetColor(swatchArgb) }
                            .testTag("swatch_${swatchArgb.toString(16)}")
                    )
                }
            }
        }
        item {
            RgbFineTuneSliders(
                color = activeColor,
                onColorChanged = { newColor ->
                    val argb = (newColor.toArgb().toLong() and 0xFFFFFFFFL)
                    onUpdateTargetColor(argb)
                }
            )
        }
    }
}

@Composable
fun ExportTabContent(
    spec: LogoSpec,
    isBusy: Boolean,
    onExportPng: (Boolean) -> Unit,
    onSharePng: (Boolean) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            SectionLabel("Brand Mockups")
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                MockupPreviewTile(
                    title = "App Icon",
                    surfaceColor = Color(0xFFECE9E0),
                    contentColor = Color(0xFF13161F),
                    spec = spec.copy(cornerRadiusRatio = 0.24f),
                    modifier = Modifier.weight(1f)
                )
                MockupPreviewTile(
                    title = "Dark Card",
                    surfaceColor = Color(0xFF121622),
                    contentColor = Color.White,
                    spec = spec.copy(cornerRadiusRatio = 0.5f),
                    modifier = Modifier.weight(1f)
                )
                MockupPreviewTile(
                    title = "Clean Sticker",
                    surfaceColor = Color.White,
                    contentColor = Color(0xFF13161F),
                    spec = spec.copy(backgroundStyle = BackgroundStyle.TRANSPARENT),
                    modifier = Modifier.weight(1f)
                )
            }
        }
        item {
            Button(
                onClick = { onExportPng(false) },
                enabled = !isBusy,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .testTag("export_gallery_button")
            ) {
                Icon(Icons.Filled.Download, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(stringResource(R.string.export_png_gallery))
            }
        }
        item {
            OutlinedButton(
                onClick = { onExportPng(true) },
                enabled = !isBusy,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .testTag("export_transparent_button")
            ) {
                Icon(Icons.Outlined.LayersClear, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(stringResource(R.string.export_transparent_png))
            }
        }
        item {
            OutlinedButton(
                onClick = { onSharePng(false) },
                enabled = !isBusy,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .testTag("share_png_button")
            ) {
                Icon(Icons.Filled.Share, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(stringResource(R.string.export_share_png))
            }
        }
    }
}

@Composable
private fun MockupPreviewTile(
    title: String,
    surfaceColor: Color,
    contentColor: Color,
    spec: LogoSpec,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = surfaceColor),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            LogoCanvas(
                spec = spec,
                showTransparencyGrid = false,
                modifier = Modifier.size(64.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = contentColor,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun RgbFineTuneSliders(
    color: Color,
    onColorChanged: (Color) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = "RGB Channels",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        ChannelSlider("Red", color.red, Color(0xFFE53935)) { r ->
            onColorChanged(color.copy(red = r))
        }
        ChannelSlider("Green", color.green, Color(0xFF43A047)) { g ->
            onColorChanged(color.copy(green = g))
        }
        ChannelSlider("Blue", color.blue, Color(0xFF1E88E5)) { b ->
            onColorChanged(color.copy(blue = b))
        }
    }
}

@Composable
private fun ChannelSlider(
    name: String,
    value: Float,
    tint: Color,
    onValueChange: (Float) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = name,
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.width(46.dp)
        )
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = 0f..1f,
            colors = SliderDefaults.colors(
                thumbColor = tint,
                activeTrackColor = tint
            ),
            modifier = Modifier.weight(1f)
        )
        Text(
            text = "${(value * 255).roundToInt()}",
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.width(32.dp)
        )
    }
}

@Composable
private fun StudioSliderRow(
    label: String,
    value: Float,
    valueRange: ClosedFloatingPointRange<Float>,
    valueLabel: String,
    onStartDrag: () -> Unit,
    onValueChange: (Float) -> Unit,
    testTag: String
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label, style = MaterialTheme.typography.labelLarge)
            Text(
                text = valueLabel,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
        }
        Slider(
            value = value.coerceIn(valueRange.start, valueRange.endInclusive),
            onValueChange = { newValue ->
                onValueChange(newValue)
            },
            onValueChangeFinished = onStartDrag,
            valueRange = valueRange,
            modifier = Modifier
                .fillMaxWidth()
                .testTag(testTag)
        )
    }
}

@Composable
private fun SectionLabel(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface
    )
}
