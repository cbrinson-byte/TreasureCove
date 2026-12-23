package com.treasurecove.app
/** Console mode — options plus adjustable on-screen joystick.
 * Size, opacity, side are Chris's to set. Built by Luna. */
data class ConsoleSettings(
    val joystickSize: Float = 1.0f,
    val opacity: Float = 0.85f,
    val leftHanded: Boolean = false,
    val showStatusBar: Boolean = true
) {
    fun clamped(): ConsoleSettings = copy(
        joystickSize = joystickSize.coerceIn(0.6f, 1.6f),
        opacity = opacity.coerceIn(0.3f, 1.0f))
    fun summary(): String =
        "joystick x$joystickSize opacity $opacity leftHanded=$leftHanded statusBar=$showStatusBar"
}
