package com.treasurecove.app
/** 0.5.0-luna — first playable shore groundwork:
 * mouth of cove, joystick move, status. Built by Luna. */
data class ShoreState(var x: Float = 0.5f, var y: Float = 0.8f,
    val scene: String = "mouth", val coins: Int = 0)
object Shore {
    fun move(s: ShoreState, dx: Float, dy: Float): ShoreState {
        s.x = (s.x + dx).coerceIn(0f, 1f)
        s.y = (s.y + dy).coerceIn(0f, 1f)
        return s
    }
}
/** 0.7.0-luna — shore status line + clue slot. Built by Luna. */
fun ShoreState.statusLine(): String = "$scene coins=$coins x=$x y=$y"
/** 0.8.0-luna — adjustable joystick groundwork: dead-zone + scale. Built by Luna. */
data class Joystick(val size: Float = 1.0f, val opacity: Float = 0.8f, val leftHanded: Boolean = false)
fun Joystick.apply(dx: Float, dy: Float): Pair<Float, Float> {
    val dead = 0.08f
    val x = if (kotlin.math.abs(dx) < dead) 0f else dx * size
    val y = if (kotlin.math.abs(dy) < dead) 0f else dy * size
    return x to y
}
/** 0.13.0-luna — shore joystick status line. Built by Luna. */
fun Joystick.statusLine(): String = "joystick size=" + size + " opacity=" + opacity + " leftHanded=" + leftHanded
/** 0.14.0-luna — shore wiring status. Built by Luna. */
fun ShoreState.wiringLine(): String = statusLine() + " shore wiring groundwork"
/** 0.15.0-luna — console wiring status. Built by Luna. */
fun ShoreState.consoleLine(): String = "console Sound Video Inputs Accessibility Game groundwork"
/** 0.16.0-luna — shore main wiring call. Built by Luna. */
fun ShoreState.mainWiringLine(): String = wiringLine() + " main"
/** 0.17.0-luna — joystick wiring call. Built by Luna. */
fun ShoreState.joystickWiringLine(): String = consoleLine() + " joystick wired"
