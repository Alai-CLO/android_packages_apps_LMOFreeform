/*
 * SPDX-FileCopyrightText: DerpFest AOSP
 * SPDX-FileCopyrightText: crDroid Android Project
 * SPDX-FileCopyrightText: 2026 kenway214
 * SPDX-License-Identifier: Apache-2.0
 */

package com.libremobileos.sidebar.ui.sidebar

import android.content.SharedPreferences
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.libremobileos.sidebar.R
import com.libremobileos.sidebar.ui.theme.CommandCardRadius
import com.libremobileos.sidebar.ui.theme.CommandGroupCard
import com.libremobileos.sidebar.ui.theme.CommandRowDivider
import com.libremobileos.sidebar.ui.theme.CommandScaffold
import com.libremobileos.sidebar.ui.theme.CommandSectionHeader
import com.libremobileos.sidebar.ui.theme.CommandSegmentedRow
import com.libremobileos.sidebar.ui.theme.CommandSliderItem
import com.libremobileos.sidebar.ui.theme.CommandSwitchRow
import com.libremobileos.sidebar.ui.theme.LocalCommandPalette

@Composable
fun SidebarCustomizationSettingsPage(
    sharedPrefs: SharedPreferences,
    onBack: () -> Unit = {},
    onSettingChanged: () -> Unit = {},
) {
    val palette = LocalCommandPalette.current
    var transparency by remember { mutableStateOf(sharedPrefs.getFloat("slider_transparency", 0.80f)) }
    var sliderLength by remember { mutableStateOf(sharedPrefs.getInt("slider_length", 200)) }
    var sliderWidth by remember { mutableStateOf(sharedPrefs.getInt("slider_width", 100)) }
    var position by remember { mutableStateOf(sharedPrefs.getInt("sideline_position_x", 1)) }
    var positionLocked by remember { mutableStateOf(sharedPrefs.getBoolean("sideline_position_locked", false)) }
    var columnCount by remember { mutableStateOf(sharedPrefs.getInt("sidebar_columns", 1)) }
    var iconSize by remember { mutableStateOf(sharedPrefs.getInt("sidebar_icon_size", 40)) }
    var iconPadding by remember { mutableStateOf(sharedPrefs.getInt("sidebar_icon_padding", 7)) }
    var columnSpacing by remember { mutableStateOf(sharedPrefs.getInt("sidebar_column_spacing", 4)) }
    var cornerRadius by remember { mutableStateOf(sharedPrefs.getFloat("sidebar_corner_radius", 24f)) }
    var backgroundTransparency by remember { mutableStateOf(sharedPrefs.getFloat("sidebar_background_transparency", 1.0f)) }
    var showShadow by remember { mutableStateOf(sharedPrefs.getBoolean("sidebar_show_shadow", true)) }
    var blurBackground by remember { mutableStateOf(sharedPrefs.getBoolean("sidebar_blur_background", false)) }
    var tapToOpen by remember { mutableStateOf(sharedPrefs.getBoolean("sidebar_tap_to_open", false)) }
    var swipeToOpen by remember { mutableStateOf(sharedPrefs.getBoolean("sidebar_swipe_to_open", true)) }
    var hideOnGameSpace by remember { mutableStateOf(sharedPrefs.getBoolean("sidebar_hide_on_gamespace", false)) }
    var autoHideEnabled by remember { mutableStateOf(sharedPrefs.getBoolean("sidebar_auto_hide_enabled", false)) }
    var autoHideTimeout by remember { mutableStateOf(sharedPrefs.getInt("sidebar_auto_hide_timeout", 5)) }

    CommandScaffold(
        title = stringResource(R.string.sidebar_customization_title),
        onBack = onBack,
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(palette.canvas),
            contentPadding = PaddingValues(
                top = paddingValues.calculateTopPadding() + 4.dp,
                bottom = paddingValues.calculateBottomPadding() + 32.dp,
            ),
        ) {
            item(key = "slider_section") {
                CommandSectionHeader(stringResource(R.string.sidebar_section_slider))
                CommandGroupCard {
                    CommandSliderItem(
                        title = stringResource(R.string.sidebar_transparency_value, transparency),
                        value = transparency,
                        valueRange = 0.1f..1.0f,
                        steps = 8,
                        onValueChange = {
                            transparency = it
                            sharedPrefs.edit().putFloat("slider_transparency", transparency).apply()
                            onSettingChanged()
                        },
                    )
                    CommandRowDivider()
                    CommandSliderItem(
                        title = stringResource(R.string.sidebar_length_value, sliderLength),
                        value = sliderLength.toFloat(),
                        valueRange = 100f..500f,
                        steps = 19,
                        onValueChange = {
                            sliderLength = it.toInt()
                            sharedPrefs.edit().putInt("slider_length", sliderLength).apply()
                            onSettingChanged()
                        },
                    )
                    CommandRowDivider()
                    CommandSliderItem(
                        title = stringResource(R.string.sidebar_width_value, sliderWidth),
                        value = sliderWidth.toFloat(),
                        valueRange = 20f..200f,
                        steps = 17,
                        onValueChange = {
                            sliderWidth = it.toInt()
                            sharedPrefs.edit().putInt("slider_width", sliderWidth).apply()
                            onSettingChanged()
                        },
                    )
                    CommandRowDivider()
                    CommandSegmentedRow(
                        title = stringResource(R.string.sidebar_position_label),
                        options = listOf(
                            -1 to stringResource(R.string.sidebar_left),
                            1 to stringResource(R.string.sidebar_right),
                        ),
                        selected = position,
                        onSelect = {
                            position = it
                            sharedPrefs.edit().putInt("sideline_position_x", position).apply()
                            onSettingChanged()
                        },
                    )
                    CommandRowDivider()
                    CommandSwitchRow(
                        title = stringResource(R.string.sidebar_lock_position_title),
                        summary = stringResource(R.string.sidebar_lock_position_summary),
                        checked = positionLocked,
                        onCheckedChange = {
                            positionLocked = it
                            sharedPrefs.edit().putBoolean("sideline_position_locked", positionLocked).apply()
                            onSettingChanged()
                        },
                    )
                }
            }

            item(key = "layout_section") {
                CommandSectionHeader(stringResource(R.string.sidebar_section_layout))
                CommandGroupCard {
                    CommandSegmentedRow(
                        title = pluralStringResource(R.plurals.sidebar_columns_value, columnCount, columnCount),
                        options = (1..3).map { i ->
                            i to pluralStringResource(R.plurals.sidebar_columns_value, i, i)
                        },
                        selected = columnCount,
                        onSelect = {
                            columnCount = it
                            sharedPrefs.edit().putInt("sidebar_columns", columnCount).apply()
                            onSettingChanged()
                        },
                    )
                    CommandRowDivider()
                    CommandSliderItem(
                        title = stringResource(R.string.sidebar_icon_size_value, iconSize),
                        value = iconSize.toFloat(),
                        valueRange = 30f..80f,
                        steps = 9,
                        onValueChange = {
                            iconSize = it.toInt()
                            sharedPrefs.edit().putInt("sidebar_icon_size", iconSize).apply()
                            onSettingChanged()
                        },
                    )
                    CommandRowDivider()
                    CommandSliderItem(
                        title = stringResource(R.string.sidebar_icon_padding_value, iconPadding),
                        summary = stringResource(R.string.sidebar_icon_padding_summary),
                        value = iconPadding.toFloat(),
                        valueRange = 4f..20f,
                        steps = 15,
                        onValueChange = {
                            iconPadding = it.toInt()
                            sharedPrefs.edit().putInt("sidebar_icon_padding", iconPadding).apply()
                            onSettingChanged()
                        },
                    )
                    if (columnCount > 1) {
                        CommandRowDivider()
                        CommandSliderItem(
                            title = stringResource(R.string.sidebar_column_spacing_value, columnSpacing),
                            summary = stringResource(R.string.sidebar_column_spacing_summary),
                            value = columnSpacing.toFloat(),
                            valueRange = 1f..12f,
                            steps = 10,
                            onValueChange = {
                                columnSpacing = it.toInt()
                                sharedPrefs.edit().putInt("sidebar_column_spacing", columnSpacing).apply()
                                onSettingChanged()
                            },
                        )
                    }
                    CommandRowDivider()
                    CommandSliderItem(
                        title = stringResource(R.string.sidebar_corner_radius_value, cornerRadius.toInt()),
                        value = cornerRadius,
                        valueRange = 0f..32f,
                        steps = 15,
                        onValueChange = {
                            cornerRadius = it
                            sharedPrefs.edit().putFloat("sidebar_corner_radius", cornerRadius).apply()
                            onSettingChanged()
                        },
                    )
                    CommandRowDivider()
                    CommandSliderItem(
                        title = stringResource(R.string.sidebar_bg_transparency_value, backgroundTransparency),
                        value = backgroundTransparency,
                        valueRange = 0.1f..1.0f,
                        steps = 8,
                        onValueChange = {
                            backgroundTransparency = it
                            sharedPrefs.edit().putFloat("sidebar_background_transparency", backgroundTransparency).apply()
                            onSettingChanged()
                        },
                    )
                }
            }

            item(key = "visual_section") {
                CommandSectionHeader(stringResource(R.string.sidebar_section_visual))
                CommandGroupCard {
                    CommandSwitchRow(
                        title = stringResource(R.string.sidebar_blur_background_title),
                        summary = stringResource(R.string.sidebar_blur_background_summary),
                        checked = blurBackground,
                        onCheckedChange = {
                            blurBackground = it
                            sharedPrefs.edit().putBoolean("sidebar_blur_background", blurBackground).apply()
                            onSettingChanged()
                        },
                    )
                    CommandRowDivider()
                    CommandSwitchRow(
                        title = stringResource(R.string.sidebar_drop_shadow_title),
                        summary = stringResource(R.string.sidebar_drop_shadow_summary),
                        checked = showShadow,
                        onCheckedChange = {
                            showShadow = it
                            sharedPrefs.edit().putBoolean("sidebar_show_shadow", showShadow).apply()
                            onSettingChanged()
                        },
                    )
                }
            }

            item(key = "misc_section") {
                CommandSectionHeader(stringResource(R.string.sidebar_section_miscellaneous))
                CommandGroupCard {
                    CommandSwitchRow(
                        title = stringResource(R.string.sidebar_tap_to_open_title),
                        summary = stringResource(R.string.sidebar_tap_to_open_summary),
                        checked = tapToOpen,
                        onCheckedChange = {
                            tapToOpen = it
                            sharedPrefs.edit().putBoolean("sidebar_tap_to_open", tapToOpen).apply()
                            onSettingChanged()
                        },
                    )
                    CommandRowDivider()
                    CommandSwitchRow(
                        title = stringResource(R.string.sidebar_swipe_to_open_title),
                        summary = stringResource(R.string.sidebar_swipe_to_open_summary),
                        checked = swipeToOpen,
                        onCheckedChange = {
                            swipeToOpen = it
                            sharedPrefs.edit().putBoolean("sidebar_swipe_to_open", swipeToOpen).apply()
                            onSettingChanged()
                        },
                    )
                    CommandRowDivider()
                    CommandSwitchRow(
                        title = stringResource(R.string.sidebar_hide_on_gamespace_title),
                        summary = stringResource(R.string.sidebar_hide_on_gamespace_summary),
                        checked = hideOnGameSpace,
                        onCheckedChange = {
                            hideOnGameSpace = it
                            sharedPrefs.edit().putBoolean("sidebar_hide_on_gamespace", hideOnGameSpace).apply()
                            onSettingChanged()
                        },
                    )
                    CommandRowDivider()
                    CommandSwitchRow(
                        title = stringResource(R.string.sidebar_auto_hide_title),
                        summary = stringResource(R.string.sidebar_auto_hide_summary),
                        checked = autoHideEnabled,
                        onCheckedChange = {
                            autoHideEnabled = it
                            sharedPrefs.edit().putBoolean("sidebar_auto_hide_enabled", autoHideEnabled).apply()
                            onSettingChanged()
                        },
                    )
                    if (autoHideEnabled) {
                        CommandRowDivider()
                        CommandSliderItem(
                            title = stringResource(R.string.sidebar_auto_hide_timeout_value, autoHideTimeout),
                            summary = stringResource(R.string.sidebar_auto_hide_timeout_summary),
                            value = autoHideTimeout.toFloat(),
                            valueRange = 3f..15f,
                            steps = 11,
                            onValueChange = {
                                autoHideTimeout = it.toInt()
                                sharedPrefs.edit().putInt("sidebar_auto_hide_timeout", autoHideTimeout).apply()
                                onSettingChanged()
                            },
                        )
                    }
                }
            }

            item(key = "reset_button") {
                OutlinedButton(
                    onClick = {
                        transparency = 0.80f
                        sliderLength = 200
                        sliderWidth = 100
                        position = 1
                        positionLocked = false
                        columnCount = 1
                        iconSize = 40
                        iconPadding = 7
                        columnSpacing = 4
                        cornerRadius = 24f
                        backgroundTransparency = 1.0f
                        showShadow = true
                        blurBackground = false
                        tapToOpen = false
                        swipeToOpen = true
                        hideOnGameSpace = false
                        autoHideEnabled = false
                        autoHideTimeout = 5

                        sharedPrefs.edit()
                            .putFloat("slider_transparency", transparency)
                            .putInt("slider_length", sliderLength)
                            .putInt("slider_width", sliderWidth)
                            .putInt("sideline_position_x", position)
                            .putBoolean("sideline_position_locked", positionLocked)
                            .putInt("sidebar_columns", columnCount)
                            .putInt("sidebar_icon_size", iconSize)
                            .putInt("sidebar_icon_padding", iconPadding)
                            .putInt("sidebar_column_spacing", columnSpacing)
                            .putFloat("sidebar_corner_radius", cornerRadius)
                            .putFloat("sidebar_background_transparency", backgroundTransparency)
                            .putBoolean("sidebar_show_shadow", showShadow)
                            .putBoolean("sidebar_blur_background", blurBackground)
                            .putBoolean("sidebar_tap_to_open", tapToOpen)
                            .putBoolean("sidebar_swipe_to_open", swipeToOpen)
                            .putBoolean("sidebar_hide_on_gamespace", hideOnGameSpace)
                            .putBoolean("sidebar_auto_hide_enabled", autoHideEnabled)
                            .putInt("sidebar_auto_hide_timeout", autoHideTimeout)
                            .apply()
                        onSettingChanged()
                    },
                    shape = RoundedCornerShape(CommandCardRadius),
                    border = BorderStroke(1.dp, palette.stroke),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = palette.card,
                        contentColor = palette.textPrimary,
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 20.dp)
                        .height(50.dp),
                ) {
                    Text(
                        text = stringResource(R.string.sidebar_reset_defaults),
                        fontSize = 14.5.sp,
                        fontWeight = FontWeight.Medium,
                    )
                }
            }
        }
    }
}
