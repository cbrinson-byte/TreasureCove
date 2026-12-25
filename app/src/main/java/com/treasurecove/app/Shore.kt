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
