import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class ReceiptTotalTest {
    @DisplayName("receiptTotal: 7.0 -> \"TOTAL                  7.00\"")
    @Test
    void receiptTotal_Test01() {
        assertEquals("TOTAL                  7.00", Formatter.receiptTotal(7.0),
            "TOTAL padded to 12, a space, then the amount right-aligned in 14 with 2 decimals");
    }

    @DisplayName("receiptTotal: 0.0 -> \"TOTAL                  0.00\"")
    @Test
    void receiptTotal_Test02() {
        assertEquals("TOTAL                  0.00", Formatter.receiptTotal(0.0));
    }

    @DisplayName("receiptTotal: 1234.5 -> \"TOTAL               1234.50\"")
    @Test
    void receiptTotal_Test03() {
        assertEquals("TOTAL               1234.50", Formatter.receiptTotal(1234.5),
            "1234.5 must print as 1234.50 - two decimals always");
    }

    @DisplayName("receiptTotal: rounds to 2 decimals (19.999 -> 20.00)")
    @Test
    void receiptTotal_Test04() {
        assertEquals("TOTAL                 20.00", Formatter.receiptTotal(19.999));
    }

    @DisplayName("receiptTotal: 42.1 -> \"TOTAL                 42.10\"")
    @Test
    void receiptTotal_Test05() {
        assertEquals("TOTAL                 42.10", Formatter.receiptTotal(42.1));
    }

    @DisplayName("receiptTotal: the line is 27 characters wide, the same as receiptLine, so decimals align")
    @Test
    void receiptTotal_Test06() {
        assertEquals(27, Formatter.receiptTotal(3.25).length(), "12 + 1 + 14 = 27");
        assertEquals(24, Formatter.receiptTotal(1.25).indexOf('.'),
            "the decimal point must land at index 24 (counting from 0), the same place as in a receiptLine");
    }
}
