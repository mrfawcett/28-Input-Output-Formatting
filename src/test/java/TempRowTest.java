import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class TempRowTest {
    @DisplayName("tempRow: 100 -> \"     100    212.0\"")
    @Test
    void tempRow_Test01() {
        assertEquals("     100    212.0", Formatter.tempRow(100),
            "Celsius right-aligned in 8, a space, Fahrenheit right-aligned in 8 with 1 decimal");
    }

    @DisplayName("tempRow: 0 -> \"       0     32.0\"")
    @Test
    void tempRow_Test02() {
        assertEquals("       0     32.0", Formatter.tempRow(0));
    }

    @DisplayName("tempRow: 37 -> 98.6, not 98.0 (9 / 5 must be 9.0 / 5)")
    @Test
    void tempRow_Test03() {
        assertEquals("      37     98.6", Formatter.tempRow(37),
            "37 * 9 / 5 as ints is 66; as doubles it is 66.6 - the .6 matters");
    }

    @DisplayName("tempRow: 1 -> 33.8, not 33.0")
    @Test
    void tempRow_Test04() {
        assertEquals("       1     33.8", Formatter.tempRow(1),
            "1 * 9 / 5 as ints is 1; the right answer is 1.8");
    }

    @DisplayName("tempRow: -40 -> -40.0 (the one temperature where both scales agree)")
    @Test
    void tempRow_Test05() {
        assertEquals("     -40    -40.0", Formatter.tempRow(-40));
    }

    @DisplayName("tempRow: -1 -> 30.2 (negative Celsius, integer division rounds the wrong way)")
    @Test
    void tempRow_Test06() {
        assertEquals("      -1     30.2", Formatter.tempRow(-1),
            "-1 * 9 / 5 as ints is -1, giving 31.0; the right answer is 30.2");
    }

    @DisplayName("tempRow: 21 -> 69.8")
    @Test
    void tempRow_Test07() {
        assertEquals("      21     69.8", Formatter.tempRow(21));
    }

    @DisplayName("tempRow: 25 -> 77.0 (a whole-number result still shows the .0)")
    @Test
    void tempRow_Test08() {
        assertEquals("      25     77.0", Formatter.tempRow(25), "%.1f always prints one decimal");
    }

    @DisplayName("tempRow: four-digit values still fit (1000 -> 1832.0)")
    @Test
    void tempRow_Test09() {
        assertEquals("    1000   1832.0", Formatter.tempRow(1000));
    }

    @DisplayName("tempRow: every row is exactly 17 characters wide")
    @Test
    void tempRow_Test10() {
        assertEquals(17, Formatter.tempRow(5).length(), "8 + 1 + 8 = 17");
        assertEquals(17, Formatter.tempRow(-273).length(), "8 + 1 + 8 = 17");
    }
}
