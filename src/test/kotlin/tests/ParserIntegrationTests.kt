package tests

import io.github.cdimascio.dotenv.Dotenv
import io.github.cdimascio.dotenv.DotenvException
import io.github.cdimascio.dotenv.dotenv
import java.nio.file.Files
import java.nio.file.Path
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir

class ParserIntegrationTests {
    @TempDir
    lateinit var folder: Path

    private fun load(contents: String, lenient: Boolean = false): Dotenv {
        Files.writeString(folder.resolve("config.env"), contents)
        return dotenv {
            directory = folder.toString()
            filename = "config.env"
            ignoreIfMalformed = lenient
        }
    }

    @Test
    fun singleQuotedApostropheAndHashKeepTheirLiteralValues() {
        val env = load("DOTENV_AUTHOR='O'Reilly #1' # comment\nDOTENV_EMPTY=''")
        assertEquals("O'Reilly #1", env["DOTENV_AUTHOR"])
        assertEquals("", env["DOTENV_EMPTY", "fallback"])
    }

    @Test
    fun multilineContentStaysInsideTheValue() {
        val text = "\nO'Reilly said \\\"hello\\\" today\n# heading\nDOTENV_INNER=literal\nlast"
        val env = load("DOTENV_TEXT=\"$text\" # comment\nDOTENV_AFTER=ok")
        assertEquals(text, env["DOTENV_TEXT"])
        assertEquals("ok", env["DOTENV_AFTER"])
        assertNull(env["DOTENV_INNER"])
    }

    @Test
    fun escapedQuotesAtLineEndCanContinueWithText() {
        val text = "first\nO'Reilly said \\\"hello\\\"\nlast"
        assertEquals(text, load("DOTENV_TEXT=\"$text\"")["DOTENV_TEXT"])
    }

    @Test
    fun reportsAmbiguousEscapedQuoteFollowedByComment() {
        // dotenv-java 3.3.0 treats a following comment as outside the quoted value.
        val contents = "DOTENV_TEXT=\"first\nsaid \\\"hello\\\"\n# heading\nlast\""
        val error = assertFailsWith<DotenvException> { load(contents) }
        assertEquals("Malformed entry at line 4", error.message)
    }

    @Test
    fun missingClosingQuoteReportsOnlyTheOpeningLine() {
        val error = assertFailsWith<DotenvException> {
            load("# header\nDOTENV_TOKEN=\"private\nmore private text")
        }
        assertEquals("Malformed entry at line 2 (unmatched quotes)", error.message)
    }

    @Test
    fun ignoredMalformedBlockCannotOverrideAnEarlierValue() {
        val env = load("DOTENV_MODE=original\nDOTENV_NOTE=\"open\nDOTENV_MODE=override", lenient = true)
        assertEquals("original", env["DOTENV_MODE"])
        assertNull(env["DOTENV_NOTE"])
    }

    @Test
    fun ignoredInvalidSuffixDoesNotDiscardNextAssignment() {
        val env = load("DOTENV_BAD=\"closed\"junk\nDOTENV_NEXT=next", lenient = true)
        assertNull(env["DOTENV_BAD"])
        assertEquals("next", env["DOTENV_NEXT"])
    }

    @Test
    fun fileEntriesExcludeInheritedVariables() {
        val env = load("DOTENV_ONLY=local")
        val file = env.entries(Dotenv.Filter.DECLARED_IN_ENV_FILE)
        assertEquals(mapOf("DOTENV_ONLY" to "local"), file.associate { it.key to it.value })
    }
}
