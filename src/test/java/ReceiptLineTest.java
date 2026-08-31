import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class ReceiptLineTest {
    @DisplayName("receiptLine: (\"Coffee\", 2, 3.5) -> \"Coffee           2     3.50\"")
    @Test
    void receiptLine_Test01() {
        assertEquals("Coffee           2     3.50", Formatter.receiptLine("Coffee", 2, 3.5),
            "item padded to 12, space, qty in 5, space, price in 8 with 2 decimals");
    }

    @DisplayName("receiptLine: (\"Bagel\", 1, 1.25) -> \"Bagel            1     1.25\"")
    @Test
    void receiptLine_Test02() {
        assertEquals("Bagel            1     1.25", Formatter.receiptLine("Bagel", 1, 1.25));
    }

    @DisplayName("receiptLine: two-digit quantity still right-aligns in its 5 columns (\"Notebook\", 12, 2.0)")
    @Test
    void receiptLine_Test03() {
        assertEquals("Notebook        12     2.00", Formatter.receiptLine("Notebook", 12, 2.0),
            "12 takes two of the five quantity columns; 2.0 must print as 2.00");
    }

    @DisplayName("receiptLine: zeros print as 0 and 0.00 (\"Pen\", 0, 0.0)")
    @Test
    void receiptLine_Test04() {
        assertEquals("Pen              0     0.00", Formatter.receiptLine("Pen", 0, 0.0));
    }

    @DisplayName("receiptLine: price is rounded to 2 decimals, not chopped (\"Hoodie\", 3, 24.999)")
    @Test
    void receiptLine_Test05() {
        assertEquals("Hoodie           3    25.00", Formatter.receiptLine("Hoodie", 3, 24.999),
            "%.2f rounds 24.999 up to 25.00");
    }

    @DisplayName("receiptLine: long decimals are cut to 2 places (\"Pi\", 1, 3.14159)")
    @Test
    void receiptLine_Test06() {
        assertEquals("Pi               1     3.14", Formatter.receiptLine("Pi", 1, 3.14159));
    }

    @DisplayName("receiptLine: a 12-character name fills its column exactly, then one space")
    @Test
    void receiptLine_Test07() {
        assertEquals("TwelveChars!     1     9.99", Formatter.receiptLine("TwelveChars!", 1, 9.99),
            "a name of exactly 12 characters gets no padding, just the separating space");
    }

    @DisplayName("receiptLine: a name longer than 12 is NOT cut off (\"Extra Large Pizza\", 1, 18.5)")
    @Test
    void receiptLine_Test08() {
        assertEquals("Extra Large Pizza     1    18.50", Formatter.receiptLine("Extra Large Pizza", 1, 18.5),
            "%-12s is a minimum width, not a maximum; long names push the columns right");
    }

    @DisplayName("receiptLine: every normal line is exactly 27 characters wide")
    @Test
    void receiptLine_Test09() {
        assertEquals(27, Formatter.receiptLine("Gum", 1, 0.1).length(), "12 + 1 + 5 + 1 + 8 = 27");
        assertEquals(27, Formatter.receiptLine("Water", 24, 0.5).length(), "12 + 1 + 5 + 1 + 8 = 27");
    }

    @DisplayName("receiptLine: small price keeps its leading zero (\"Gum\", 1, 0.1) -> \"...     0.10\"")
    @Test
    void receiptLine_Test10() {
        assertEquals("Gum              1     0.10", Formatter.receiptLine("Gum", 1, 0.1));
    }
}
