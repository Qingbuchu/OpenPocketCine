package com.opencapture.openpocketcine.assists

import android.content.Context
import com.opencapture.monitorui.MonitorGuideMaskPolicy
import com.opencapture.monitorui.settings.MonitorSettingsColorDot
import com.opencapture.opencine.cameracontrols.AssistHost
import com.opencapture.openpocketcine.settings.SettingsPalette

/** This app's assist values: its settings palettes, the envelope guide mask, and the calibration table before the first tap. */
internal fun appAssistHost(context: Context): AssistHost = AssistHost(
    peakingColors = SettingsPalette.peaking.map { MonitorSettingsColorDot(context.getString(it.nameRes), it.color) },
    highlightColors = SettingsPalette.highlight.map { MonitorSettingsColorDot(context.getString(it.nameRes), it.color) },
    midtoneColors = SettingsPalette.midtone.map { MonitorSettingsColorDot(context.getString(it.nameRes), it.color) },
    guideMaskPolicy = MonitorGuideMaskPolicy.ENVELOPE,
    scopeCeiling = { it.scopeDisplayCeiling },
    rec709LookCurve = { com.opencapture.opencine.dji.DjiMonitorColorProfile.value.rec709LookCurves[it] },
)
