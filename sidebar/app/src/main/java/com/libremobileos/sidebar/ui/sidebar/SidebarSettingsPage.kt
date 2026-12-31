/*
 * SPDX-FileCopyrightText: 2026 kenway214
 * SPDX-License-Identifier: Apache-2.0
 */

package com.libremobileos.sidebar.ui.sidebar

import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.android.settingslib.spa.framework.compose.rememberDrawablePainter
import com.libremobileos.sidebar.R
import com.libremobileos.sidebar.bean.SidebarAppInfo
import com.libremobileos.sidebar.service.SidebarMonitorService
import com.libremobileos.sidebar.ui.sidebar.SidebarSettingsViewModel.Companion.FREEFORM_BUTTON_MODE
import com.libremobileos.sidebar.ui.sidebar.SidebarSettingsViewModel.Companion.FREEFORM_GESTURE_MODE
import com.libremobileos.sidebar.ui.theme.CommandActionRow
import com.libremobileos.sidebar.ui.theme.CommandGroupCard
import com.libremobileos.sidebar.ui.theme.CommandListItemContainer
import com.libremobileos.sidebar.ui.theme.CommandMainSwitchCard
import com.libremobileos.sidebar.ui.theme.CommandOptionDialog
import com.libremobileos.sidebar.ui.theme.CommandRowDivider
import com.libremobileos.sidebar.ui.theme.CommandScaffold
import com.libremobileos.sidebar.ui.theme.CommandSectionHeader
import com.libremobileos.sidebar.ui.theme.CommandSwitchRow
import com.libremobileos.sidebar.ui.theme.LocalCommandPalette
import com.libremobileos.sidebar.utils.BubbleHelper
import com.libremobileos.sidebar.utils.toKey

@Composable
fun SidebarSettingsPage(
    viewModel: SidebarSettingsViewModel,
    onBack: () -> Unit = {},
) {
    val context = LocalContext.current
    val palette = LocalCommandPalette.current
    val mainChecked = rememberSaveable { mutableStateOf(viewModel.getSidebarEnabled()) }
    val sidebarApps by viewModel.appListFlow.collectAsState()

    CommandScaffold(
        title = stringResource(R.string.sidebar_label),
        onBack = onBack,
        actions = {
            val shape = RoundedCornerShape(10.dp)
            IconButton(
                onClick = {
                    val intent = Intent(context, SidebarCustomizationActivity::class.java)
                    context.startActivity(intent)
                },
                modifier = Modifier
                    .padding(end = 8.dp)
                    .size(38.dp)
                    .clip(shape)
                    .background(palette.card)
                    .border(1.dp, palette.stroke, shape),
            ) {
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = stringResource(R.string.sidebar_customization_title),
                    tint = palette.iconFg,
                    modifier = Modifier.size(18.dp),
                )
            }
        },
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(palette.canvas),
            contentPadding = PaddingValues(
                top = paddingValues.calculateTopPadding() + 8.dp,
                bottom = paddingValues.calculateBottomPadding() + 28.dp,
            ),
        ) {
            item(key = "main_switch") {
                CommandMainSwitchCard(
                    title = stringResource(R.string.enable_sideline),
                    checked = mainChecked.value,
                    enabled = viewModel.isEnabled,
                    onCheckedChange = {
                        mainChecked.value = it
                        viewModel.setSidebarEnabled(it)
                        val intent = Intent(context, SidebarMonitorService::class.java)
                        if (it || viewModel.getAutoEnableSelectedAppsEnabled()) {
                            context.startService(intent)
                        } else {
                            context.stopService(intent)
                        }
                    },
                )
            }
            item(key = "preferences") {
                SidebarPreferences(viewModel, mainChecked)
            }
            if (mainChecked.value) {
                sidebarAppList(viewModel, sidebarApps)
            }
        }
    }
}

@Composable
private fun SidebarPreferences(
    viewModel: SidebarSettingsViewModel,
    mainChecked: MutableState<Boolean>,
) {
    val context = LocalContext.current
    val autoEnableChecked = remember { mutableStateOf(viewModel.getAutoEnableSelectedAppsEnabled()) }
    var freeformControlMode by rememberSaveable {
        mutableStateOf(viewModel.getFreeformControlMode())
    }

    CommandSectionHeader(stringResource(R.string.sidebar_settings_description))
    CommandGroupCard {
        CommandSwitchRow(
            title = stringResource(R.string.sidebar_auto_enable_selected_apps),
            summary = stringResource(R.string.sidebar_auto_enable_selected_apps_summary),
            checked = autoEnableChecked.value,
            enabled = viewModel.isEnabled,
            onCheckedChange = {
                autoEnableChecked.value = it
                viewModel.setAutoEnableSelectedAppsEnabled(it)
                val intent = Intent(context, SidebarMonitorService::class.java)
                if (it || mainChecked.value) {
                    context.startService(intent)
                } else {
                    context.stopService(intent)
                }
            },
        )

        if (viewModel.isLaunchModeConfigurable) {
            CommandRowDivider()
            ModePreference(
                title = stringResource(R.string.sidebar_launch_mode),
                options = listOf(
                    BubbleHelper.LAUNCH_MODE_FREEFORM to stringResource(R.string.sidebar_launch_freeform),
                    BubbleHelper.LAUNCH_MODE_BUBBLE to stringResource(R.string.sidebar_launch_bubble),
                ),
                mode = viewModel.getLaunchMode(),
                onModeChange = { viewModel.setLaunchMode(it) },
            )
        }

        CommandRowDivider()
        ModePreference(
            title = stringResource(R.string.sidebar_freeform_control_mode),
            options = listOf(
                FREEFORM_GESTURE_MODE to stringResource(R.string.sidebar_freeform_control_gesture),
                FREEFORM_BUTTON_MODE to stringResource(R.string.sidebar_freeform_control_button),
            ),
            mode = freeformControlMode,
            onModeChange = {
                freeformControlMode = it
                viewModel.setFreeformControlMode(it)
            },
        )

        if (freeformControlMode == FREEFORM_GESTURE_MODE) {
            CommandRowDivider()
            SidebarSettingSwitch(
                title = stringResource(R.string.sidebar_freeform_swipe_minimize),
                summary = stringResource(R.string.sidebar_freeform_swipe_minimize_summary),
                isChecked = viewModel.isSwipeMinimizeEnabled(),
                onCheckedChange = { viewModel.setSwipeMinimizeEnabled(it) },
            )
        }

        if (autoEnableChecked.value) {
            CommandRowDivider()
            CommandActionRow(
                title = stringResource(R.string.sidebar_per_app_config),
                summary = stringResource(R.string.sidebar_per_app_config_summary),
                onClick = {
                    val intent = Intent(context, SidebarPerAppConfigActivity::class.java)
                    context.startActivity(intent)
                },
            )
        }

        if (mainChecked.value) {
            CommandRowDivider()
            SidebarSettingSwitch(
                title = stringResource(R.string.sidebar_predicted_apps),
                summary = stringResource(R.string.sidebar_predicted_apps_summary),
                isChecked = viewModel.isPredictedAppsEnabled(),
                onCheckedChange = { viewModel.setPredictedAppsEnabled(it) },
            )
        }
    }
}

@Composable
fun ModePreference(
    title: String,
    options: List<Pair<String, String>>,
    mode: String,
    onModeChange: (String) -> Unit,
) {
    var selectedMode by rememberSaveable { mutableStateOf(mode) }
    var showDialog by remember { mutableStateOf(false) }
    val selectedLabel = options.firstOrNull { it.first.equals(selectedMode, ignoreCase = true) }?.second
        ?: options.first().second

    CommandActionRow(
        title = title,
        trailingText = selectedLabel,
        onClick = { showDialog = true },
    )

    if (showDialog) {
        CommandOptionDialog(
            title = title,
            options = options,
            selectedValue = selectedMode,
            onSelect = { value ->
                selectedMode = value
                onModeChange(value)
                showDialog = false
            },
            onDismiss = { showDialog = false },
        )
    }
}

private fun LazyListScope.sidebarAppList(
    viewModel: SidebarSettingsViewModel,
    sidebarApps: List<SidebarAppInfo>,
) {
    if (sidebarApps.isEmpty()) return
    item(key = "app_list_title") {
        CommandSectionHeader(stringResource(R.string.sidebar_app_setting_label))
    }
    itemsIndexed(
        items = sidebarApps,
        key = { _, appInfo -> appInfo.toKey() },
    ) { index, appInfo ->
        CommandListItemContainer(
            isFirst = index == 0,
            isLast = index == sidebarApps.lastIndex,
        ) {
            SidebarAppListItem(
                appInfo = appInfo,
                onCheckedChange = { isChecked ->
                    if (isChecked) {
                        viewModel.addPinnedApp(appInfo)
                    } else {
                        viewModel.deletePinnedApp(appInfo)
                    }
                },
            )
        }
    }
    item(key = "app_list_spacer") {
        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
fun SidebarAppListItem(
    appInfo: SidebarAppInfo,
    onCheckedChange: (Boolean) -> Unit,
) {
    val predictedSummary = stringResource(R.string.sidebar_app_suggested_summary)
    CommandSwitchRow(
        title = appInfo.label,
        summary = if (appInfo.isPredicted) predictedSummary else null,
        checked = appInfo.isPinned,
        leadingContent = {
            Box(
                modifier = Modifier.size(40.dp),
                contentAlignment = Alignment.Center,
            ) {
                Image(
                    painter = rememberDrawablePainter(appInfo.icon),
                    contentDescription = appInfo.label,
                    modifier = Modifier.size(38.dp),
                )
            }
        },
        onCheckedChange = onCheckedChange,
    )
}

@Composable
fun SidebarSettingSwitch(
    title: String,
    summary: String?,
    isChecked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    var myChecked by rememberSaveable { mutableStateOf(isChecked) }
    CommandSwitchRow(
        title = title,
        summary = summary,
        checked = myChecked,
        onCheckedChange = {
            myChecked = it
            onCheckedChange(it)
        },
    )
}
