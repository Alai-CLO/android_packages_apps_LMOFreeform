package com.libremobileos.sidebar.ui.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.libremobileos.sidebar.R

@Immutable
data class CommandPalette(
    val isLight: Boolean,
    val canvas: Color,
    val card: Color,
    val elevated: Color,
    val chip: Color,
    val stroke: Color,
    val iconFg: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val sectionLabel: Color,
    val outline: Color,
    val switchCheckedTrack: Color,
    val switchCheckedThumb: Color,
    val switchUncheckedTrack: Color,
    val switchUncheckedThumb: Color,
    val switchUncheckedBorder: Color,
)

private val LightCommandPalette = CommandPalette(
    isLight = true,
    canvas = Color(0xFFF6F6F8),
    card = Color(0xFFFFFFFF),
    elevated = Color(0xFFF1F2F6),
    chip = Color(0xFFF2F3F6),
    stroke = Color(0x170F1219),
    iconFg = Color(0xFF1B2029),
    textPrimary = Color(0xFF0F1116),
    textSecondary = Color(0xFF555C6B),
    sectionLabel = Color(0xFF7E8594),
    outline = Color(0xFFAEB5C2),
    switchCheckedTrack = Color(0xFF0F1116),
    switchCheckedThumb = Color(0xFFFFFFFF),
    switchUncheckedTrack = Color(0xFFE7E9EF),
    switchUncheckedThumb = Color(0xFF596170),
    switchUncheckedBorder = Color(0xFFAEB5C2),
)

private val DarkCommandPalette = CommandPalette(
    isLight = false,
    canvas = Color(0xFF08090C),
    card = Color(0xFF111318),
    elevated = Color(0xFF161920),
    chip = Color(0xFF191C23),
    stroke = Color(0x14FFFFFF),
    iconFg = Color(0xFFE6E9F2),
    textPrimary = Color(0xFFF3F4F7),
    textSecondary = Color(0xFF939AAA),
    sectionLabel = Color(0xFF6B7282),
    outline = Color(0xFF3D4352),
    switchCheckedTrack = Color(0xFFF3F4F7),
    switchCheckedThumb = Color(0xFF08090C),
    switchUncheckedTrack = Color(0xFF20232C),
    switchUncheckedThumb = Color(0xFFA0A8BA),
    switchUncheckedBorder = Color(0xFF3D4352),
)

val LocalCommandPalette = staticCompositionLocalOf { LightCommandPalette }

val CommandCardRadius = 14.dp

@Composable
fun SidebarTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val palette = if (darkTheme) DarkCommandPalette else LightCommandPalette
    val colorScheme = if (darkTheme) {
        darkColorScheme(
            primary = palette.textPrimary,
            onPrimary = palette.canvas,
            primaryContainer = Color(0xFF1C2029),
            onPrimaryContainer = palette.textPrimary,
            secondary = palette.textSecondary,
            onSecondary = palette.canvas,
            secondaryContainer = Color(0xFF1E222B),
            onSecondaryContainer = palette.textPrimary,
            background = palette.canvas,
            onBackground = palette.textPrimary,
            surface = palette.canvas,
            onSurface = palette.textPrimary,
            surfaceVariant = palette.chip,
            onSurfaceVariant = palette.textSecondary,
            surfaceContainerLowest = Color(0xFF0D0F14),
            surfaceContainerLow = palette.card,
            surfaceContainer = palette.canvas,
            surfaceContainerHigh = Color(0xFF171A22),
            surfaceContainerHighest = palette.chip,
            outline = palette.outline,
            outlineVariant = palette.stroke,
        )
    } else {
        lightColorScheme(
            primary = palette.textPrimary,
            onPrimary = palette.card,
            primaryContainer = Color(0xFFE9EBF0),
            onPrimaryContainer = palette.textPrimary,
            secondary = palette.textSecondary,
            onSecondary = palette.card,
            secondaryContainer = Color(0xFFECEEF3),
            onSecondaryContainer = palette.textPrimary,
            background = palette.canvas,
            onBackground = palette.textPrimary,
            surface = palette.canvas,
            onSurface = palette.textPrimary,
            surfaceVariant = palette.chip,
            onSurfaceVariant = palette.textSecondary,
            surfaceContainerLowest = palette.card,
            surfaceContainerLow = palette.card,
            surfaceContainer = palette.canvas,
            surfaceContainerHigh = Color(0xFFF3F4F8),
            surfaceContainerHighest = Color(0xFFE7E9EF),
            outline = palette.outline,
            outlineVariant = palette.stroke,
        )
    }

    CompositionLocalProvider(LocalCommandPalette provides palette) {
        MaterialTheme(
            colorScheme = colorScheme,
            content = content,
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommandScaffold(
    title: String,
    onBack: () -> Unit,
    actions: @Composable RowScope.() -> Unit = {},
    content: @Composable (PaddingValues) -> Unit,
) {
    val palette = LocalCommandPalette.current
    Scaffold(
        containerColor = palette.canvas,
        contentColor = palette.textPrimary,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = title,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Medium,
                        color = palette.textPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(start = 6.dp),
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .padding(start = 8.dp)
                            .size(40.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .background(palette.card, RoundedCornerShape(10.dp))
                                .border(1.dp, palette.stroke, RoundedCornerShape(10.dp)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Image(
                                painter = painterResource(R.drawable.ic_command_back),
                                contentDescription = "Back",
                                colorFilter = ColorFilter.tint(palette.iconFg),
                                modifier = Modifier.size(16.dp),
                            )
                        }
                    }
                },
                actions = actions,
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = palette.canvas,
                    scrolledContainerColor = palette.canvas,
                    titleContentColor = palette.textPrimary,
                    actionIconContentColor = palette.iconFg,
                    navigationIconContentColor = palette.iconFg,
                ),
            )
        },
        content = content,
    )
}

@Composable
fun CommandSectionHeader(
    text: String,
    modifier: Modifier = Modifier,
) {
    val palette = LocalCommandPalette.current
    Text(
        text = text.uppercase(),
        fontFamily = FontFamily.Monospace,
        fontSize = 10.5.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = 1.05.sp,
        color = palette.sectionLabel,
        modifier = modifier
            .fillMaxWidth()
            .padding(start = 20.dp, end = 20.dp, top = 18.dp, bottom = 8.dp),
    )
}

@Composable
fun CommandGroupCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    val palette = LocalCommandPalette.current
    val shape = RoundedCornerShape(CommandCardRadius)
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = shape,
        color = palette.card,
        contentColor = palette.textPrimary,
        border = BorderStroke(1.dp, palette.stroke),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            content = content,
        )
    }
}

@Composable
fun CommandRowDivider() {
    val palette = LocalCommandPalette.current
    HorizontalDivider(
        modifier = Modifier.padding(horizontal = 16.dp),
        thickness = 1.dp,
        color = palette.stroke,
    )
}

@Composable
fun CommandSwitch(
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    enabled: Boolean = true,
) {
    val palette = LocalCommandPalette.current
    Switch(
        checked = checked,
        onCheckedChange = onCheckedChange,
        enabled = enabled,
        colors = SwitchDefaults.colors(
            checkedThumbColor = palette.switchCheckedThumb,
            checkedTrackColor = palette.switchCheckedTrack,
            checkedBorderColor = Color.Transparent,
            uncheckedThumbColor = palette.switchUncheckedThumb,
            uncheckedTrackColor = palette.switchUncheckedTrack,
            uncheckedBorderColor = palette.switchUncheckedBorder,
            disabledCheckedThumbColor = palette.switchCheckedThumb.copy(alpha = 0.6f),
            disabledCheckedTrackColor = palette.switchCheckedTrack.copy(alpha = 0.4f),
            disabledUncheckedThumbColor = palette.outline.copy(alpha = 0.6f),
            disabledUncheckedTrackColor = palette.switchUncheckedTrack.copy(alpha = 0.4f),
            disabledUncheckedBorderColor = palette.stroke,
        ),
    )
}

@Composable
fun CommandMainSwitchCard(
    title: String,
    checked: Boolean,
    enabled: Boolean = true,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalCommandPalette.current
    val shape = RoundedCornerShape(CommandCardRadius)
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clip(shape)
            .clickable(enabled = enabled) { onCheckedChange(!checked) }
            .alpha(if (enabled) 1f else 0.55f),
        shape = shape,
        color = palette.card,
        contentColor = palette.textPrimary,
        border = BorderStroke(1.dp, palette.stroke),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 68.dp)
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = palette.textPrimary,
                modifier = Modifier.weight(1f),
            )
            Spacer(modifier = Modifier.width(12.dp))
            CommandSwitch(
                checked = checked,
                enabled = enabled,
                onCheckedChange = onCheckedChange,
            )
        }
    }
}

@Composable
fun CommandSwitchRow(
    title: String,
    checked: Boolean,
    summary: String? = null,
    enabled: Boolean = true,
    leadingContent: (@Composable () -> Unit)? = null,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalCommandPalette.current
    Row(
        modifier = modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 64.dp)
            .clickable(enabled = enabled) { onCheckedChange(!checked) }
            .alpha(if (enabled) 1f else 0.55f)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (leadingContent != null) {
            leadingContent()
            Spacer(modifier = Modifier.width(14.dp))
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 15.5.sp,
                fontWeight = FontWeight.Medium,
                color = palette.textPrimary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            if (!summary.isNullOrEmpty()) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = summary,
                    fontSize = 13.sp,
                    lineHeight = 17.sp,
                    color = palette.textSecondary,
                )
            }
        }
        Spacer(modifier = Modifier.width(12.dp))
        CommandSwitch(
            checked = checked,
            enabled = enabled,
            onCheckedChange = onCheckedChange,
        )
    }
}

@Composable
fun CommandActionRow(
    title: String,
    summary: String? = null,
    trailingText: String? = null,
    enabled: Boolean = true,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalCommandPalette.current
    Row(
        modifier = modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 64.dp)
            .clickable(enabled = enabled, onClick = onClick)
            .alpha(if (enabled) 1f else 0.55f)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 15.5.sp,
                fontWeight = FontWeight.Medium,
                color = palette.textPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            if (!summary.isNullOrEmpty()) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = summary,
                    fontSize = 13.sp,
                    lineHeight = 17.sp,
                    color = palette.textSecondary,
                )
            }
        }
        if (!trailingText.isNullOrEmpty()) {
            Spacer(modifier = Modifier.width(12.dp))
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(palette.chip)
                    .border(1.dp, palette.stroke, RoundedCornerShape(8.dp))
                    .padding(horizontal = 10.dp, vertical = 5.dp),
            ) {
                Text(
                    text = trailingText,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = palette.textPrimary,
                )
            }
        }
    }
}

/**
 * Draws a grouped Command card slice inside a LazyColumn so large lists stay virtualized
 * while sharing one continuous outer hairline border and inner row dividers.
 */
@Composable
fun CommandListItemContainer(
    isFirst: Boolean,
    isLast: Boolean,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val palette = LocalCommandPalette.current
    val top = if (isFirst) CommandCardRadius else 0.dp
    val bottom = if (isLast) CommandCardRadius else 0.dp
    val shape = RoundedCornerShape(topStart = top, topEnd = top, bottomStart = bottom, bottomEnd = bottom)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clip(shape)
            .background(palette.card)
            .drawBehind {
                val strokePx = 1.dp.toPx()
                val r = CommandCardRadius.toPx()
                // Left and right outer hairlines
                drawLine(
                    color = palette.stroke,
                    start = Offset(strokePx / 2f, if (isFirst) r else 0f),
                    end = Offset(strokePx / 2f, if (isLast) size.height - r else size.height),
                    strokeWidth = strokePx,
                )
                drawLine(
                    color = palette.stroke,
                    start = Offset(size.width - strokePx / 2f, if (isFirst) r else 0f),
                    end = Offset(size.width - strokePx / 2f, if (isLast) size.height - r else size.height),
                    strokeWidth = strokePx,
                )
                if (!isLast) {
                    val inset = 16.dp.toPx()
                    drawLine(
                        color = palette.stroke,
                        start = Offset(inset, size.height - strokePx / 2f),
                        end = Offset(size.width - inset, size.height - strokePx / 2f),
                        strokeWidth = strokePx,
                    )
                }
            }
            .then(
                if (isFirst && isLast) {
                    Modifier.border(1.dp, palette.stroke, shape)
                } else {
                    Modifier
                }
            ),
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            if (isFirst && !isLast) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(palette.stroke),
                )
            }
            content()
            if (isLast && !isFirst) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(palette.stroke),
                )
            }
        }
    }
}

@Composable
fun CommandSliderItem(
    title: String,
    value: Float,
    valueRange: ClosedFloatingPointRange<Float>,
    steps: Int,
    summary: String? = null,
    onValueChange: (Float) -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalCommandPalette.current
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
    ) {
        Text(
            text = title,
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            color = palette.textPrimary,
        )
        if (!summary.isNullOrEmpty()) {
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = summary,
                fontSize = 12.5.sp,
                color = palette.textSecondary,
            )
        }
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = valueRange,
            steps = steps,
            modifier = Modifier.fillMaxWidth(),
            colors = SliderDefaults.colors(
                thumbColor = palette.textPrimary,
                activeTrackColor = palette.textPrimary,
                inactiveTrackColor = palette.switchUncheckedTrack,
                activeTickColor = Color.Transparent,
                inactiveTickColor = Color.Transparent,
            ),
        )
    }
}

@Composable
fun <T> CommandSegmentedRow(
    title: String,
    options: List<Pair<T, String>>,
    selected: T,
    onSelect: (T) -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalCommandPalette.current
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp),
    ) {
        Text(
            text = title,
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            color = palette.textPrimary,
            modifier = Modifier.padding(bottom = 10.dp),
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            options.forEach { (value, label) ->
                val isSelected = value == selected
                val shape = RoundedCornerShape(10.dp)
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(shape)
                        .background(if (isSelected) palette.textPrimary else palette.chip)
                        .border(
                            width = 1.dp,
                            color = if (isSelected) palette.textPrimary else palette.stroke,
                            shape = shape,
                        )
                        .clickable { onSelect(value) }
                        .padding(vertical = 10.dp, horizontal = 8.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = label,
                        fontSize = 13.sp,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                        color = if (isSelected) palette.canvas else palette.textSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}

@Composable
fun CommandOptionDialog(
    title: String,
    options: List<Pair<String, String>>,
    selectedValue: String,
    onSelect: (String) -> Unit,
    onDismiss: () -> Unit,
) {
    val palette = LocalCommandPalette.current
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = palette.card,
        titleContentColor = palette.textPrimary,
        textContentColor = palette.textPrimary,
        shape = RoundedCornerShape(18.dp),
        title = {
            Text(
                text = title,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = palette.textPrimary,
            )
        },
        text = {
            Column {
                options.forEach { (value, label) ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { onSelect(value) }
                            .padding(vertical = 10.dp, horizontal = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        RadioButton(
                            selected = selectedValue.equals(value, ignoreCase = true),
                            onClick = null,
                            colors = RadioButtonDefaults.colors(
                                selectedColor = palette.textPrimary,
                                unselectedColor = palette.outline,
                            ),
                        )
                        Text(
                            text = label,
                            fontSize = 15.sp,
                            color = palette.textPrimary,
                            modifier = Modifier.padding(start = 10.dp),
                        )
                    }
                }
            }
        },
        confirmButton = {},
    )
}
