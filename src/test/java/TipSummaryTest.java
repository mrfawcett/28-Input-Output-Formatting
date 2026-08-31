import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class TipSummaryTest {

    // %n gives "\r\n" on Windows and "\n" everywhere else. Both are accepted:
    // every result is normalised to "\n" before it is compared.
    private static String norm(String s) {
        if (s == null) return null;
        return s.replace("\r\n", "\n");
    }

    @DisplayName("tipSummary: (40.0, 15) -> three aligned lines, tip 6.00, total 46.00")
    @Test
    void tipSummary_Test01() {
        assertEquals("Subtotal:    40.00\nTip:          6.00\nTotal:       46.00\n",
            norm(Formatter.tipSummary(40.0, 15)),
            "pattern is \"Subtotal: %8.2f%nTip: %13.2f%nTotal: %11.2f%n\"");
    }

    @DisplayName("tipSummary: (100.0, 20) -> tip 20.00, total 120.00")
    @Test
    void tipSummary_Test02() {
        assertEquals("Subtotal:   100.00\nTip:         20.00\nTotal:      120.00\n",
            norm(Formatter.tipSummary(100.0, 20)));
    }

    @DisplayName("tipSummary: a 0% tip gives 0.00 and total equals subtotal (25.5, 0)")
    @Test
    void tipSummary_Test03() {
        assertEquals("Subtotal:    25.50\nTip:          0.00\nTotal:       25.50\n",
            norm(Formatter.tipSummary(25.5, 0)));
    }

    @DisplayName("tipSummary: a 0.00 bill prints three zero lines (0.0, 20)")
    @Test
    void tipSummary_Test04() {
        assertEquals("Subtotal:     0.00\nTip:          0.00\nTotal:        0.00\n",
            norm(Formatter.tipSummary(0.0, 20)));
    }

    @DisplayName("tipSummary: (12.5, 7) -> tip 0.88, not 0.00 (percent / 100 must be percent / 100.0)")
    @Test
    void tipSummary_Test05() {
        assertEquals("Subtotal:    12.50\nTip:          0.88\nTotal:       13.38\n",
            norm(Formatter.tipSummary(12.5, 7)),
            "7 / 100 as ints is 0, which makes the tip 0.00; divide by 100.0");
    }

    @DisplayName("tipSummary: (45.0, 10) -> tip 4.50, total 49.50")
    @Test
    void tipSummary_Test06() {
        assertEquals("Subtotal:    45.00\nTip:          4.50\nTotal:       49.50\n",
            norm(Formatter.tipSummary(45.0, 10)));
    }

    @DisplayName("tipSummary: (33.33, 18) -> tip 6.00 (5.9994 rounds up), total 39.33")
    @Test
    void tipSummary_Test07() {
        assertEquals("Subtotal:    33.33\nTip:          6.00\nTotal:       39.33\n",
            norm(Formatter.tipSummary(33.33, 18)),
            "%.2f does the rounding for you: 5.9994 prints as 6.00");
    }

    @DisplayName("tipSummary: a big bill still lines up because every line is 18 wide (9999.99, 25)")
    @Test
    void tipSummary_Test08() {
        assertEquals("Subtotal:  9999.99\nTip:       2500.00\nTotal:    12499.99\n",
            norm(Formatter.tipSummary(9999.99, 25)));
    }

    @DisplayName("tipSummary: result ends with a newline and has exactly three lines")
    @Test
    void tipSummary_Test09() {
        String s = norm(Formatter.tipSummary(40.0, 15));
        assertNotNull(s, "tipSummary must return a String");
        assertTrue(s.endsWith("\n"), "the last line must end with %n too");
        int newlines = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '\n') newlines++;
        }
        assertEquals(3, newlines, "three lines, each ending in a newline");
    }
}
