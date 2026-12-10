package club.gepetto.composeutils

import kotlinx.coroutines.runBlocking
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.getDrawableResourceBytes
import org.jetbrains.compose.resources.getSystemResourceEnvironment
import org.jetbrains.skia.Bitmap
import org.jetbrains.skia.Color
import org.jetbrains.skia.Image
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class DrawableResourcesCompatibilityTest {

    private val canonicalRasterDrawables: List<Pair<String, DrawableResource>> = listOf(
        "add" to Res.drawable.add,
        "backarrow" to Res.drawable.backarrow,
        "call_spk" to Res.drawable.call_spk,
        "close_white_x" to Res.drawable.close_white_x,
        "delete" to Res.drawable.delete,
        "edit" to Res.drawable.edit,
        "gepetto" to Res.drawable.gepetto,
        "gepetto_call_spk_on" to Res.drawable.gepetto_call_spk_on,
        "gepetto_chevronbackward" to Res.drawable.gepetto_chevronbackward,
        "gepetto_chevronforward" to Res.drawable.gepetto_chevronforward,
        "gepetto_darkicon" to Res.drawable.gepetto_darkicon,
        "gepetto_delete" to Res.drawable.gepetto_delete,
        "gepetto_hourglass" to Res.drawable.gepetto_hourglass,
        "gepetto_icon" to Res.drawable.gepetto_icon,
        "gepetto_menu" to Res.drawable.gepetto_menu,
        "gepetto_parchment" to Res.drawable.gepetto_parchment,
        "gepetto_refresh" to Res.drawable.gepetto_refresh,
        "gepetto_settingsbtn" to Res.drawable.gepetto_settingsbtn,
        "home" to Res.drawable.home,
        "invertedgepetto" to Res.drawable.invertedgepetto,
        "others" to Res.drawable.others,
        "plastickits" to Res.drawable.plastickits,
        "poweroff" to Res.drawable.poweroff,
        "refresh" to Res.drawable.refresh,
        "slotcaricon" to Res.drawable.slotcaricon,
        "staticmodel" to Res.drawable.staticmodel,
        "train" to Res.drawable.train,
    )

    private val canonicalXmlDrawables: List<Pair<String, DrawableResource>> = listOf(
        "gepetto_help" to Res.drawable.gepetto_help,
        "gepetto_notes" to Res.drawable.gepetto_notes,
        "gepetto_outline_close_24" to Res.drawable.gepetto_outline_close_24,
        "gepetto_profile" to Res.drawable.gepetto_profile,
        "gepetto_speaker_off" to Res.drawable.gepetto_speaker_off,
        "saveicon" to Res.drawable.saveicon,
        "saveicondark" to Res.drawable.saveicondark,
        "saveicondisabled" to Res.drawable.saveicondisabled,
        "search_24px" to Res.drawable.search_24px,
    )

    @Test
    fun testCanonicalDrawablesAndAliasesExist() {
        assertEquals(36, Res.allDrawableResources.size)

        for ((name, res) in canonicalRasterDrawables + canonicalXmlDrawables) {
            assertNotNull(res, "Canonical drawable $name should be non-null")
        }

        val aliases: List<Pair<DrawableResource, DrawableResource>> = listOf(
            Res.drawable.gepetto_plastickits to Res.drawable.plastickits,
            Res.drawable.gepetto_staticicon to Res.drawable.staticmodel,
            Res.drawable.gepetto_slotcaricon to Res.drawable.slotcaricon,
            Res.drawable.icon to Res.drawable.slotcaricon,
            Res.drawable.gepetto_train to Res.drawable.train,
            Res.drawable.gepettoicon to Res.drawable.gepetto_icon,
            Res.drawable.gepetto_poweroff to Res.drawable.poweroff,
            Res.drawable.gepetto_backarrow to Res.drawable.backarrow,
            Res.drawable.gepetto_close_white_x to Res.drawable.close_white_x,
            Res.drawable.chevronforward to Res.drawable.gepetto_chevronforward,
            Res.drawable.chevronbackward to Res.drawable.gepetto_chevronbackward,
            Res.drawable.gepetto_saveicon to Res.drawable.saveicon,
            Res.drawable.gepetto_saveicondark to Res.drawable.saveicondark,
            Res.drawable.gepetto_saveicondisabled to Res.drawable.saveicondisabled,
        )
        assertEquals(14, aliases.size)
        for ((alias, canonical) in aliases) {
            assertNotNull(alias)
            assertEquals(canonical, alias)
        }
    }

    @Test
    fun testAllCanonicalRasterDrawablesDecode() {
        val env = getSystemResourceEnvironment()
        for ((name, res) in canonicalRasterDrawables) {
            val bytes = runBlocking { getDrawableResourceBytes(env, res) }
            val image = Image.makeFromEncoded(bytes)
            assertTrue(image.width > 0 && image.height > 0, "Decoded $name must have positive dimensions")
        }
    }

    @Test
    fun testAllCanonicalXmlVectorDrawablesLoad() {
        val env = getSystemResourceEnvironment()
        for ((name, res) in canonicalXmlDrawables) {
            val bytes = runBlocking { getDrawableResourceBytes(env, res) }
            assertTrue(
                bytes.decodeToString().contains("<vector"),
                "XML drawable $name must contain <vector"
            )
        }
    }

    @Test
    fun testConvertedAndFullScreenImageDimensions() {
        val env = getSystemResourceEnvironment()
        val expectedDimensions = mapOf(
            "gepetto" to (Res.drawable.gepetto to (864 to 924)),
            "invertedgepetto" to (Res.drawable.invertedgepetto to (864 to 924)),
            "gepetto_icon" to (Res.drawable.gepetto_icon to (512 to 512)),
            "slotcaricon" to (Res.drawable.slotcaricon to (512 to 512)),
            "plastickits" to (Res.drawable.plastickits to (512 to 512)),
            "gepetto_darkicon" to (Res.drawable.gepetto_darkicon to (732 to 721)),
            "gepetto_hourglass" to (Res.drawable.gepetto_hourglass to (732 to 870)),
            "gepetto_parchment" to (Res.drawable.gepetto_parchment to (1920 to 1431)),
            "others" to (Res.drawable.others to (353 to 512)),
            "staticmodel" to (Res.drawable.staticmodel to (512 to 415)),
        )
        for ((name, entry) in expectedDimensions) {
            val (res, dims) = entry
            val (expectedW, expectedH) = dims
            val bytes = runBlocking { getDrawableResourceBytes(env, res) }
            val image = Image.makeFromEncoded(bytes)
            assertEquals(expectedW, image.width, "$name width mismatch")
            assertEquals(expectedH, image.height, "$name height mismatch")
        }
    }

    @Test
    fun testParchmentPreservesAlphaTransparency() {
        val env = getSystemResourceEnvironment()
        val bytes = runBlocking { getDrawableResourceBytes(env, Res.drawable.gepetto_parchment) }
        val image = Image.makeFromEncoded(bytes)
        val bitmap = Bitmap.makeFromImage(image)
        assertEquals(0, Color.getA(bitmap.getColor(0, 0)), "Parchment corner must be transparent")
        assertEquals(
            255,
            Color.getA(bitmap.getColor(bitmap.width / 2, bitmap.height / 2)),
            "Parchment center must be opaque"
        )
    }
}
