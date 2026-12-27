# chat-uwuify
An April Fools plugin that changes chat messages and PistonChat whispers.

The [uwu.kt](https://github.com/chell-dev/uwu.kt) transformer leaves slash
commands, HTTP links and color codes intact. Set `stutterChance` and
`emojiChance` in `config.yml` to percentages from 0 to 100. Set both to 0
to keep only the word and letter changes.

Run `./gradlew build` with JDK 21 to test and package the plugin. Install
the JAR that ends in `-all.jar` from `build/libs/` on a server with Java 21
or newer.
