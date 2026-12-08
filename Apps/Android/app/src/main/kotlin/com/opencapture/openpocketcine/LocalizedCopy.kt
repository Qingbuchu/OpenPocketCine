package com.opencapture.openpocketcine

import android.content.Context
import com.opencapture.opencine.cameracontrols.LutPickerCopy
import com.opencapture.opencine.dji.DjiFailures
import com.opencapture.opencine.vocabulary.LutCatalog

/**
 * Operator-visible copy owned by this repository.
 *
 * Android picks `values/` (English) or `values-zh-rCN/` (Simplified Chinese) from the
 * system locale at runtime. The `ENGLISH` defaults below keep the pre-localization
 * contract for the JVM unit-test source set, which has no Android [Context]; plain
 * functions accept a copy object so the UI can inject [Context]-resolved strings
 * without making the tests depend on Android resources.
 *
 * Brand names, protocol names and HUD abbreviations (DJI, DUML, LUT, ISO, WB,
 * FOCUS, SHUTTER, Rec.709, OpenPocketCine) are deliberately left untranslated.
 */
internal data class PairingWizardCopy(
    val bodies: List<String>,
    val approveLines: List<String>,
    val joinLines: List<String>,
    val openSettings: String,
    val allow: (String) -> String,
    val turnBluetoothOn: String,
) {
    companion object {
        /** The English copy asserted by `PairingWizardCopyTest`; used only without a Context. */
        val ENGLISH = PairingWizardCopy(
            bodies = listOf(
                "Turn the camera on and keep the phone nearby. Pocket and Nano both appear. Choose the one you want.",
                "If the camera shows Approve, tap it on that camera's screen. First-time pairing can wait up to 90 seconds.",
                "We read the camera's network over Bluetooth, then join its Wi-Fi for you.",
                "Exposure, LUTs and scopes go live as soon as the video link is up.",
            ),
            approveLines = listOf("Look for an Approve / pairing prompt", "Tap it on the camera screen"),
            joinLines = listOf(
                "Leave the camera on. It brings up its own Wi-Fi",
                "On 5.8 GHz that can take about a minute; we keep trying",
            ),
            openSettings = "Open Settings",
            allow = { "Allow $it" },
            turnBluetoothOn = "Turn Bluetooth on",
        )
    }
}

internal fun Context.pairingWizardCopy(): PairingWizardCopy = PairingWizardCopy(
    bodies = listOf(
        getString(R.string.pair_body_camera_on),
        getString(R.string.pair_body_approve),
        getString(R.string.pair_body_wifi),
        getString(R.string.pair_body_live),
    ),
    approveLines = listOf(getString(R.string.pair_approve_prompt), getString(R.string.pair_approve_tap)),
    joinLines = listOf(getString(R.string.pair_join_camera_on), getString(R.string.pair_join_58ghz)),
    openSettings = getString(R.string.pair_blocker_open_settings),
    allow = { getString(R.string.pair_blocker_allow, it) },
    turnBluetoothOn = getString(R.string.pair_blocker_bluetooth),
)

/** The suffix and approval line on a nearby-camera row. */
internal data class NearbyCardCopyStrings(val unverifiedSuffix: String, val needsApproval: String) {
    companion object {
        val ENGLISH = NearbyCardCopyStrings("· unverified", "Needs approval on the camera")
    }
}

internal fun Context.nearbyCardCopyStrings(): NearbyCardCopyStrings = NearbyCardCopyStrings(
    getString(R.string.nearby_unverified_suffix),
    getString(R.string.nearby_needs_approval),
)

/** Connection prompts shown on the pairing callouts. */
internal data class StartupConnectionStrings(val precheck: String, val stillLooking: String)

internal fun Context.startupConnectionStrings(): StartupConnectionStrings = StartupConnectionStrings(
    getString(R.string.startup_pairing_precheck),
    getString(R.string.startup_still_looking, DjiFailures.DJI_APPS_TIP),
)

/** Recovery / white-balance lines on a multiview tile. */
internal data class TileReadoutCopy(
    val connectionAttention: String,
    val restoringPicture: String,
    val waitingPicture: String,
    val wbAuto: String,
) {
    companion object {
        val ENGLISH = TileReadoutCopy(
            "Connection needs attention", "Restoring picture…", "Waiting for picture…", "Auto",
        )
    }
}

internal fun Context.tileReadoutCopy(): TileReadoutCopy = TileReadoutCopy(
    getString(R.string.multiview_connection_attention),
    getString(R.string.multiview_restoring_picture),
    getString(R.string.multiview_waiting_picture),
    getString(R.string.multiview_wb_auto),
)

/** This app's LUT picker words, resolved for the active locale. */
internal fun Context.appLutPickerCopy(): LutPickerCopy = LutPickerCopy(
    cameraTab = getString(R.string.lut_camera_tab),
    autoId = LutCatalog.OFFICIAL_AUTO,
    customHint = getString(R.string.lut_custom_hint),
    noLookCaption = getString(R.string.lut_no_look_caption),
    officialCubeCaption = getString(R.string.lut_official_cube_caption),
    cameraLooksCaption = getString(R.string.lut_camera_looks_caption),
)
