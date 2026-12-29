package com.treasurecove.app
/** PMAP art header — width, height, "RUND" RLE marker.
 * 1,513 resources in TCV256.DLL. Built by Luna. */
data class PmapHeader(val width: Int, val height: Int, val rund: Boolean)
object Pmap {
    fun parse(bytes: ByteArray): PmapHeader? {
        if (bytes.size < 8) return null
        val w = (bytes[0].toInt() and 0xFF) or ((bytes[1].toInt() and 0xFF) shl 8)
        val h = (bytes[2].toInt() and 0xFF) or ((bytes[3].toInt() and 0xFF) shl 8)
        val rund = bytes.copyOfRange(4, 8).decodeToString() == "RUND"
        return PmapHeader(w, h, rund)
    }
}
/** 0.4.0-luna — RUND run decoding groundwork.
 * Runs after header; exact run encoding verified against
 * pixels next. Built by Luna. */
fun PmapHeader.pixelCount(): Int = width * height
/** 0.10.0-luna — RUND payload groundwork, honest: not decoded. Built by Luna. */
fun PmapHeader.rundLine(): String = "${width}x${height} rund=$rund pixels=${pixelCount()} decode pending verification"
/** 0.11.0-luna — palette groundwork, 256-color PMAP. Built by Luna. */
object CovePalette { const val COLORS = 256; fun line() = "$COLORS-color palette, render pending RUND verification" }
/** 0.12.0-luna — RUND run summary groundwork, decode still pending. Built by Luna. */
fun PmapHeader.runSummary(payloadBytes: Int): String = rundLine() + " payload=" + payloadBytes
