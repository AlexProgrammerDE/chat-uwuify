package net.pistonmaster.chatuwuify

import kotlin.random.Random

/**
 * Credits for this class go to https://github.com/chell-dev/uwu.kt
 */
class UwUSource(private val stutterChance: Int, private val emojiChance: Int) {
    fun uwuify(input: String): String {
        if (input.isBlank() || input.trimStart().startsWith('/')) return input

        return token.replace(input) { match ->
            val text = match.value
            if (address.containsMatchIn(text) || formatting.matches(text)) return@replace text

            val output = StringBuilder()
            var start = 0
            for (code in formatting.findAll(text)) {
                output.append(translate(text.substring(start, code.range.first)))
                output.append(code.value)
                start = code.range.last + 1
            }
            output.append(translate(text.substring(start)))

            // Duplicate a whole grapheme, never half a surrogate pair or a combining sequence.
            if (output.first().isLetter() && randomWithChance(stutterChance)) {
                val first = grapheme.find(output)?.value
                if (first != null && first.length < output.length) output.insert(0, "$first-")
            }

            val atEnd = match.range.last == input.lastIndex
            if ((atEnd || output.last() in punctuation) && randomWithChance(emojiChance)) {
                output.append(emojis.random())
            }
            output
        }
    }

    private fun translate(text: String): String {
        val replaced = dictionary.replace(text) { match ->
            val word = match.value
            val replacement = words[word.lowercase()] ?: return@replace word
            when {
                word.none(Char::isLowerCase) -> replacement.uppercase()
                word.first().isUpperCase() -> replacement.replaceFirstChar(Char::titlecase)
                else -> replacement
            }
        }
        return replaced
            .replace("na", "nya")
            .replace("Na", "Nya")
            .replace("nA", "nyA")
            .replace("NA", "NYA")
            .replace('l', 'w')
            .replace('r', 'w')
            .replace('L', 'W')
            .replace('R', 'W')
    }

    private val token = Regex("""\S+""")
    private val grapheme = Regex("""\X""")
    private val formatting = Regex("""(?:[§&][0-9a-fk-orx])+""", RegexOption.IGNORE_CASE)
    private val address = Regex("""https?://|www\.""", RegexOption.IGNORE_CASE)

    private fun randomWithChance(chance: Int): Boolean = Random.nextInt(1, 101) <= chance

    private val words = mapOf(
        Pair("small", "smol"),
        Pair("cute", "kawaii~"),
        Pair("fluff", "floof"),
        Pair("love", "luv"),
        Pair("stupid", "baka"),
        Pair("what", "nani"),
        Pair("meow", "nya~"),
    )

    private val dictionary = Regex(words.keys.joinToString("|"), RegexOption.IGNORE_CASE)

    private val emojis = listOf(
        " rawr x3",
        " OwO",
        " UwU",
        // " o.O",
        // " -.-",
        " >w<",
        " (⑅˘꒳˘)",
        " (ꈍᴗꈍ)",
        " (˘ω˘)",
        // " (U ᵕ U❁)",
        " σωσ",
        " òωó",
        " (U ﹏ U)",
        " ʘwʘ",
        " :3",
        " XD",
        " nyaa~~",
        " mya",
        " >_<",
        " rawr",
        " ^^",
        " (^•ω•^)",
        " (✿oωo)",
        " ^w^"
        // " („ᵕᴗᵕ„)",
        // " (。U⁄ ⁄ω⁄ ⁄ U。)"
    )

    private val punctuation = listOf(',', '.', '!', '?')
}
