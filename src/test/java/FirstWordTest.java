import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class FirstWordTest {
    @DisplayName("firstWord: \"hello world\" -> \"hello\"")
    @Test
    void firstWord_Test01() {
        assertEquals("hello", Formatter.firstWord("hello world"));
    }

    @DisplayName("firstWord: leading spaces are skipped (\"   Go Bears\" -> \"Go\")")
    @Test
    void firstWord_Test02() {
        assertEquals("Go", Formatter.firstWord("   Go Bears"),
            "Scanner.next() skips leading whitespace; substring(0, indexOf(\" \")) does not");
    }

    @DisplayName("firstWord: a one-word line returns that word (\"single\" -> \"single\")")
    @Test
    void firstWord_Test03() {
        assertEquals("single", Formatter.firstWord("single"),
            "there is no space to find here - indexOf(\" \") would be -1");
    }

    @DisplayName("firstWord: \"a b c\" -> \"a\"")
    @Test
    void firstWord_Test04() {
        assertEquals("a", Formatter.firstWord("a b c"));
    }

    @DisplayName("firstWord: a tab separates words too (\"tab\\tseparated\" -> \"tab\")")
    @Test
    void firstWord_Test05() {
        assertEquals("tab", Formatter.firstWord("tab\tseparated"));
    }

    @DisplayName("firstWord: punctuation stays attached (\"Hello, world\" -> \"Hello,\")")
    @Test
    void firstWord_Test06() {
        assertEquals("Hello,", Formatter.firstWord("Hello, world"),
            "a word is anything between whitespace - the comma is part of it");
    }

    @DisplayName("firstWord: numbers are words to a Scanner (\"42 is the answer\" -> \"42\")")
    @Test
    void firstWord_Test07() {
        assertEquals("42", Formatter.firstWord("42 is the answer"));
    }

    @DisplayName("firstWord: trailing spaces do not matter (\"last   \" -> \"last\")")
    @Test
    void firstWord_Test08() {
        assertEquals("last", Formatter.firstWord("last   "));
    }
}
