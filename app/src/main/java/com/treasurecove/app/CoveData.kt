package com.treasurecove.app
/** Treasure Cove skeleton — Luna's build from the start.
 * Scenes, places, clue words; data-driven like Mountain. */
data class CovePlace(val name: String, val x: Int, val words: List<String>)
data class CoveScene(val name: String, val places: List<CovePlace>)
data class CoveLevel(val name: String, val scenes: List<CoveScene>)
object CoveData {
    val LEVELS = listOf(
        CoveLevel("The Cove", listOf(CoveScene("Shore", emptyList()))),
        CoveLevel("The Reef", listOf(CoveScene("Reef Edge", emptyList()))),
        CoveLevel("The Deep", listOf(CoveScene("Deep Water", emptyList())))
    )
    fun summary(): String = "${LEVELS.size} levels, skeleton by Luna"
}
/** 0.9.0-luna — clue-word slot groundwork. Built by Luna. */
data class ClueWord(val scene: String, val word: String, val found: Boolean = false)
object ClueWords {
    val starter = listOf(
        ClueWord("mouth", "shore"), ClueWord("cave", "echo"),
        ClueWord("circus", "ring"), ClueWord("shark", "fin")
    )
    fun summary(): String = "clues=${starter.size} found=${starter.count { it.found }}"
}
