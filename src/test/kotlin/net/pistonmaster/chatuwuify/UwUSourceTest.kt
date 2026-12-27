package net.pistonmaster.chatuwuify

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class UwUSourceTest {
    private val plain = UwUSource(0, 0)
    private val stutter = UwUSource(100, 0)
    private val emoji = UwUSource(0, 100)

    @Test
    fun keepsBlankTextAndCommandsIntact() {
        for (text in listOf("", "  ", "\t", "/tell Friend hello!", "  /msg Red hi")) {
            assertEquals(text, UwUSource(100, 100).uwuify(text))
        }
    }

    @Test
    fun translatesWordsWithoutChangingColorsOrLinks() {
        assertEquals("§c§l", UwUSource(100, 100).uwuify("§c§l"))
        assertEquals("§lHewwo§r &oWed&r", plain.uwuify("§lHello§r &oRed&r"))
        assertEquals("Hewwo https://example.com/Hello", plain.uwuify("Hello https://example.com/Hello"))
        assertEquals("https://example.com/Hello", UwUSource(100, 100).uwuify("https://example.com/Hello"))
    }

    @Test
    fun preservesCaseAndWordReplacements() {
        assertEquals("Nyani smow fwoofy WUV", plain.uwuify("What small fluffy LOVE"))
        assertEquals("S-S-Stuff", stutter.uwuify("S-Stuff"))
    }

    @Test
    fun stuttersEachWordOnceWithoutSplittingEmojiOrLosingWhitespace() {
        assertEquals("w-wo  w-wo\tw-wo w-wo", stutter.uwuify("wo  wo\two wo"))
        assertEquals("🐺 🌍 P-Pwanet", stutter.uwuify("🐺 🌍 Planet"))
        assertEquals("e\u0301-e\u0301cho", stutter.uwuify("e\u0301cho"))
    }

    @Test
    fun decoratesOnlyWordEndsWhenPunctuationRepeats() {
        val result = emoji.uwuify("v1.2. next. done")
        assertTrue(result.startsWith("v1.2. "), result)
        assertTrue(result.substringBefore(" next.").length > "v1.2.".length, result)
        assertTrue(result.substringAfter(" next.").substringBefore(" done").isNotBlank(), result)
        assertTrue(result.substringAfter(" done").isNotBlank(), result)
        val repeated = emoji.uwuify("a! b! c!")
        assertTrue(Regex("""a! .+ b! .+ c! .+""").matches(repeated), repeated)
    }
}
