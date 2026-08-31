import java.util.Scanner;

/** READ FIRST
 * The school store prints receipts, and the columns never line up. A bagel
 * costs 1.25, a hoodie costs 24.99, and when you print them with + and
 * println the decimal points wander all over the page. This assignment fixes
 * that with String.format, then uses Scanner to read numbers back out of a
 * line of text.
 *
 * Two tools, both from lecture 1.4:
 *
 *   String.format(pattern, values...)  builds a String from a pattern.
 *       %d        a whole number            %5d      right-aligned, width 5
 *       %f        a decimal number          %8.2f    width 8, 2 decimals
 *       %s        a String                  %-12s    LEFT-aligned, width 12
 *       %n        a newline (use this, not \n, inside a format pattern)
 *
 *   new Scanner(someString)  reads tokens out of a String the same way
 *       new Scanner(System.in) reads them from the keyboard:
 *       sc.hasNextInt()  is there another whole number?
 *       sc.nextInt()     read it
 *       sc.next()        read the next word
 *
 * You cannot autograde System.in, so every method here takes a String and
 * returns a String or a number. Main.java is an interactive demo you can
 * run yourself; the autograder never touches it.
 *
 * THE TRAP THAT RUNS THROUGH THIS WHOLE ASSIGNMENT: int / int is an int.
 *     7 / 2        is 3, not 3.5
 *     9 / 5        is 1, not 1.8
 *     sum / count  drops the decimals when both are int
 * Make one side a double (9.0 / 5, or (double) sum / count) BEFORE you divide.
 *
 * Stay inside the AP Java subset: String.format, Scanner, String methods,
 * arithmetic, loops. No StringBuilder, no Arrays, no streams.
 */
public class Formatter {

    /** COMPLETE THIS METHOD
     * Precondition: item is not null; qty >= 0; price >= 0
     * Returns one receipt line: the item name left-aligned in 12 columns,
     * a space, the quantity right-aligned in 5 columns, a space, and the
     * price right-aligned in 8 columns with exactly 2 decimals.
     *
     *     receiptLine("Coffee", 2, 3.5)  ->  "Coffee           2     3.50"
     *                                        |<-- 12 -->| |<5>| |<- 8 ->|
     *
     * Hint: this is ONE call to String.format with three placeholders.
     */
    public static String receiptLine(String item, int qty, double price) {
        // Insert your code below

        return "";
    }

    /** COMPLETE THIS METHOD
     * Precondition: total >= 0
     * Returns the last line of the receipt: the word TOTAL left-aligned in
     * 12 columns, a space, then the total right-aligned in 14 columns with
     * 2 decimals. It is 27 characters wide, the same as receiptLine, so the
     * decimal points line up.
     *
     *     receiptTotal(7.0)  ->  "TOTAL                  7.00"
     */
    public static String receiptTotal(double total) {
        // Insert your code below

        return "";
    }

    /** COMPLETE THIS METHOD
     * Precondition: scores.length >= 1
     * Returns the average of the scores as a double, decimals included.
     *
     *     average({90, 80})  ->  85.0
     *     average({1, 2})    ->  1.5      (NOT 1.0)
     *
     * Hint: add the scores up in an int, then divide as a double. If your
     * answer for {1, 2} is 1.0, you divided as ints.
     */
    public static double average(int[] scores) {
        // Insert your code below

        return 0.0;
    }

    /** COMPLETE THIS METHOD
     * Returns one row of a Celsius-to-Fahrenheit table: the Celsius value
     * right-aligned in 8 columns, a space, then the Fahrenheit value
     * right-aligned in 8 columns with exactly 1 decimal.
     *
     *     F = C * 9 / 5 + 32
     *
     *     tempRow(100)  ->  "     100    212.0"
     *     tempRow(37)   ->  "      37     98.6"    (NOT 98.0)
     *
     * Hint: 9 / 5 is 1 in Java. Write 9.0 / 5.
     */
    public static String tempRow(int celsius) {
        // Insert your code below

        return "";
    }

    /** COMPLETE THIS METHOD
     * Precondition: line contains only whole numbers separated by spaces
     *               (it may contain no numbers at all)
     * Returns the sum of every whole number in the line.
     *
     *     sumOfInts("3 4 5")   ->  12
     *     sumOfInts("10 -2")   ->  8
     *     sumOfInts("")        ->  0
     *
     * Hint: new Scanner(line), then  while (sc.hasNextInt()) { ... nextInt() }
     */
    public static int sumOfInts(String line) {
        // Insert your code below

        return 0;
    }

    /** COMPLETE THIS METHOD
     * Precondition: line contains at least one word
     * Returns the first word in the line. Leading spaces do not count.
     *
     *     firstWord("hello world")   ->  "hello"
     *     firstWord("   Go Bears")   ->  "Go"
     *
     * Hint: a Scanner's next() skips whitespace for you.
     */
    public static String firstWord(String line) {
        // Insert your code below

        return "";
    }

    /** COMPLETE THIS METHOD
     * Precondition: bill >= 0; 0 <= percent <= 100
     * Returns three lines, each ending in a newline, with all three numbers
     * right-aligned so the decimal points line up:
     *
     *     tipSummary(40.0, 15)  ->  "Subtotal:    40.00\n"
     *                               "Tip:          6.00\n"
     *                               "Total:       46.00\n"
     *
     * The exact pattern is
     *     "Subtotal: %8.2f%nTip: %13.2f%nTotal: %11.2f%n"
     * (each line is 18 characters wide). Tip is bill * percent / 100;
     * total is bill + tip.
     *
     * Hint: percent / 100 is an int. Divide by 100.0.
     */
    public static String tipSummary(double bill, int percent) {
        // Insert your code below

        return "";
    }
}
