package com.treasurecove.app
/** 0.6.0-luna — Mountain console options into Cove:
 * Sound/Video/Inputs/Accessibility/Game/Quit.
 * Settings save on change. Built by Luna. */
data class ConsoleOptions(
    var musicVolume: Int = 80, var soundFxVolume: Int = 100,
    var muteAll: Boolean = false, var musicStyle: String = "E",
    var dPadShown: Boolean = true, var padSize: String = "MEDIUM",
    var padOpacity: String = "NORMAL", var walkSpeed: String = "NORMAL",
    var swipeCatch: Boolean = true,
    var questionText: String = "EXTRA-LARGE", var uiText: String = "NORMAL",
    var highContrast: Boolean = false)
object ConsoleMenu {
    val sections = listOf("Sound","Video","Inputs","Accessibility","Game","Quit to Title")
}
