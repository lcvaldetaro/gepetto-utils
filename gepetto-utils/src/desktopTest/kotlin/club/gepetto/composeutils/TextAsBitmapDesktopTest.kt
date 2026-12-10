package club.gepetto.composeutils

import kotlin.test.Test
import kotlin.test.assertEquals

class TextAsBitmapDesktopTest {

    @Test
    fun testTextAsBitmapRendersDarkAndLightText() {
        val darkBitmap = textAsBitmap(text = "59", textColor = 0xFF000000.toInt()).toImageBitmap()
        assertEquals(300, darkBitmap.width)
        assertEquals(200, darkBitmap.height)

        val lightBitmap = textAsBitmap(
            text = "Parma / Russkit Long Maker Name",
            textColor = 0xFFFFFFFF.toInt()
        ).toImageBitmap()
        assertEquals(300, lightBitmap.width)
        assertEquals(200, lightBitmap.height)
    }

    @Test
    fun testTextAsBitmapEmptyStringDoesNotDivideByZero() {
        val emptyBitmap = textAsBitmap(text = "", textColor = 0xFF000000.toInt()).toImageBitmap()
        assertEquals(300, emptyBitmap.width)
        assertEquals(200, emptyBitmap.height)
    }
}
