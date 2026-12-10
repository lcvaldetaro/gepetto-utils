package club.gepetto

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals

class DrawableRClassTest {

    @Test
    fun testAllKeptAndroidDrawableConstantsExist() {
        val keptDrawables = listOf(
            // 9 primary R.drawable references
            R.drawable.gepetto_parchment,
            R.drawable.gepetto_icon,
            R.drawable.gepetto_hourglass,
            R.drawable.gepetto,
            R.drawable.invertedgepetto,
            R.drawable.gepetto_backarrow,
            R.drawable.gepetto_call_spk_on,
            R.drawable.gepetto_chevronbackward,
            R.drawable.gepetto_chevronforward,
            // 16 defensive R.drawable files
            R.drawable.call_spk,
            R.drawable.call_spk_active,
            R.drawable.gepetto_close_white_x,
            R.drawable.gepetto_delete,
            R.drawable.gepetto_help,
            R.drawable.gepetto_menu,
            R.drawable.gepetto_notes,
            R.drawable.gepetto_outline_close_24,
            R.drawable.gepetto_poweroff,
            R.drawable.gepetto_profile,
            R.drawable.gepetto_refresh,
            R.drawable.gepetto_saveicon,
            R.drawable.gepetto_saveicondark,
            R.drawable.gepetto_saveicondisabled,
            R.drawable.gepetto_settingsbtn,
            R.drawable.gepetto_speaker_off,
        )
        assertEquals(25, keptDrawables.size)
        for (id in keptDrawables) {
            assertNotEquals(0, id, "Android R.drawable constant must be non-zero")
        }
    }
}
