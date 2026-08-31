import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class AverageTest {
    @DisplayName("average: {90, 80} -> 85.0")
    @Test
    void average_Test01() {
        assertEquals(85.0, Formatter.average(new int[]{90, 80}), 1e-9);
    }

    @DisplayName("average: {1, 2} -> 1.5, not 1.0 (the integer-division trap)")
    @Test
    void average_Test02() {
        assertEquals(1.5, Formatter.average(new int[]{1, 2}), 1e-9,
            "sum / length with two ints throws away the .5 - divide as a double");
    }

    @DisplayName("average: one score is its own average ({7} -> 7.0)")
    @Test
    void average_Test03() {
        assertEquals(7.0, Formatter.average(new int[]{7}), 1e-9);
    }

    @DisplayName("average: {0, 0, 0} -> 0.0")
    @Test
    void average_Test04() {
        assertEquals(0.0, Formatter.average(new int[]{0, 0, 0}), 1e-9);
    }

    @DisplayName("average: {100, 90, 80, 70} -> 85.0")
    @Test
    void average_Test05() {
        assertEquals(85.0, Formatter.average(new int[]{100, 90, 80, 70}), 1e-9);
    }

    @DisplayName("average: {7, 8, 8} -> 7.666..., not 7.0")
    @Test
    void average_Test06() {
        assertEquals(7.6666666667, Formatter.average(new int[]{7, 8, 8}), 1e-6,
            "23 / 3 as ints is 7; as doubles it is 7.666...");
    }

    @DisplayName("average: negatives are fine ({-3, -4} -> -3.5)")
    @Test
    void average_Test07() {
        assertEquals(-3.5, Formatter.average(new int[]{-3, -4}), 1e-9);
    }

    @DisplayName("average: {-5, 5} -> 0.0")
    @Test
    void average_Test08() {
        assertEquals(0.0, Formatter.average(new int[]{-5, 5}), 1e-9);
    }

    @DisplayName("average: {1, 1, 1, 2} -> 1.25")
    @Test
    void average_Test09() {
        assertEquals(1.25, Formatter.average(new int[]{1, 1, 1, 2}), 1e-9,
            "5 / 4 must be 1.25, not 1.0");
    }

    @DisplayName("average: does not modify the array it is given")
    @Test
    void average_Test10() {
        int[] scores = {60, 70, 80};
        Formatter.average(scores);
        assertArrayEquals(new int[]{60, 70, 80}, scores, "average should only read the array");
    }
}
