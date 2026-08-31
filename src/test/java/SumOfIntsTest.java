import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class SumOfIntsTest {
    @DisplayName("sumOfInts: \"3 4 5\" -> 12")
    @Test
    void sumOfInts_Test01() {
        assertEquals(12, Formatter.sumOfInts("3 4 5"));
    }

    @DisplayName("sumOfInts: \"10 -2\" -> 8 (negative numbers are numbers too)")
    @Test
    void sumOfInts_Test02() {
        assertEquals(8, Formatter.sumOfInts("10 -2"), "nextInt reads -2 as a single token");
    }

    @DisplayName("sumOfInts: empty line -> 0")
    @Test
    void sumOfInts_Test03() {
        assertEquals(0, Formatter.sumOfInts(""), "no numbers means the loop body never runs");
    }

    @DisplayName("sumOfInts: a line of only spaces -> 0")
    @Test
    void sumOfInts_Test04() {
        assertEquals(0, Formatter.sumOfInts("     "),
            "hasNextInt() is false when there is nothing but whitespace left");
    }

    @DisplayName("sumOfInts: a single number is its own sum (\"42\" -> 42)")
    @Test
    void sumOfInts_Test05() {
        assertEquals(42, Formatter.sumOfInts("42"));
    }

    @DisplayName("sumOfInts: extra spaces between numbers do not matter (\"  7   8  \" -> 15)")
    @Test
    void sumOfInts_Test06() {
        assertEquals(15, Formatter.sumOfInts("  7   8  "),
            "Scanner skips any amount of whitespace between tokens");
    }

    @DisplayName("sumOfInts: ten numbers (\"1 2 3 4 5 6 7 8 9 10\" -> 55)")
    @Test
    void sumOfInts_Test07() {
        assertEquals(55, Formatter.sumOfInts("1 2 3 4 5 6 7 8 9 10"));
    }

    @DisplayName("sumOfInts: all negatives (\"-1 -2 -3\" -> -6)")
    @Test
    void sumOfInts_Test08() {
        assertEquals(-6, Formatter.sumOfInts("-1 -2 -3"));
    }

    @DisplayName("sumOfInts: zeros add nothing (\"0 0 0\" -> 0)")
    @Test
    void sumOfInts_Test09() {
        assertEquals(0, Formatter.sumOfInts("0 0 0"));
    }

    @DisplayName("sumOfInts: tabs count as whitespace (\"5\\t6\" -> 11)")
    @Test
    void sumOfInts_Test10() {
        assertEquals(11, Formatter.sumOfInts("5\t6"));
    }
}
