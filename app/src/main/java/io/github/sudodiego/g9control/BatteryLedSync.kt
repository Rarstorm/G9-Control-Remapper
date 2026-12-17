package io.github.sudodiego.g9control

import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager
import kotlin.math.roundToInt

/**
 * Las luces LED del control siguen el nivel de batería de la tablet: un gradiente de cinco
 * colores de verde brillante (llena) a púrpura (vacía).
 *
 * El control guarda el tono, la saturación y la luminosidad en bytes; escribir colores
 * muchas veces seguidas desgasta su memoria, así que solo se escribe cuando el color que
 * guarda cambia de verdad (ver Light.relevant en Profiles.kt y MainActivity.syncBatteryLights).
 */
object BatteryLedSync {

    /**
     * Paradas del gradiente, de 100 % a 0 %: (tono, saturación, luminosidad) en las unidades
     * del protocolo (0-360 y 0-100). El tono se guarda en un byte (~1.4° por valor), así que
     * cada cambio de nivel de casi un 1 % mueve el color un byte o más: escritura real, no
     * repetida.
     */
    private val STOPS = listOf(
        Triple(125, 100, 50), // verde brillante (100 %)
        Triple(165, 100, 48), // verde azulado (75 %)
        Triple(210, 100, 50), // azul (50 %)
        Triple(258, 100, 52), // violeta (25 %)
        Triple(285, 100, 50), // púrpura (0 %)
    )

    /** Nivel de batería en % (0-100), o -1 si se desconoce. */
    fun level(ctx: Context): Int {
        val i = ctx.registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED)) ?: return -1
        val lvl = i.getIntExtra(BatteryManager.EXTRA_LEVEL, -1)
        val scale = i.getIntExtra(BatteryManager.EXTRA_SCALE, 100)
        return if (lvl < 0 || scale <= 0) -1 else (lvl * 100 / scale).coerceIn(0, 100)
    }

    /** Color del gradiente para un nivel: interpola linealmente entre las cinco paradas. */
    fun colorFor(level: Int): Light {
        val t = ((100 - level.coerceIn(0, 100)) / 100f) * (STOPS.size - 1)
        val i = t.toInt().coerceIn(0, STOPS.size - 2)
        val f = t - i
        fun lerp(a: Int, b: Int) = (a + (b - a) * f).roundToInt()
        val (h1, s1, l1) = STOPS[i]
        val (h2, s2, l2) = STOPS[i + 1]
        return Light(0, hue = lerp(h1, h2), sat = lerp(s1, s2), lum = lerp(l1, l2))
    }

    /** Los cinco colores del gradiente (llena → vacía), para la vista previa de la página de luces. */
    fun stops(): List<Light> = STOPS.map { (h, s, l) -> Light(0, hue = h, sat = s, lum = l) }
}
