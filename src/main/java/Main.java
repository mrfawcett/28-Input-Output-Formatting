import java.util.Scanner;

/**
 * PROVIDED - interactive demo. Run this from your IDE to try your Formatter
 * methods with real keyboard input. The autograder never runs it (it cannot
 * type), so nothing here is graded. Change it however you like.
 *
 * Until you finish the methods, the receipt prints blank lines and the
 * average prints 0.0. Watch the columns line up as each method comes alive.
 */
public class Main {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("=== School Store Receipt ===");
        System.out.print("How many different items? ");
        int count = in.nextInt();
        in.nextLine();   // eat the newline left behind by nextInt()

        String receipt = "";
        double total = 0.0;
        for (int i = 1; i <= count; i++) {
            System.out.print("Item " + i + " name: ");
            String item = in.nextLine();
            System.out.print("Quantity: ");
            int qty = in.nextInt();
            System.out.print("Price each: ");
            double price = in.nextDouble();
            in.nextLine();

            receipt += Formatter.receiptLine(item, qty, price) + "\n";
            total += qty * price;
        }
        System.out.println();
        System.out.println(receipt + Formatter.receiptTotal(total));
        System.out.println();

        System.out.println("=== Tip Calculator ===");
        System.out.print("Bill amount: ");
        double bill = in.nextDouble();
        System.out.print("Tip percent (whole number): ");
        int percent = in.nextInt();
        in.nextLine();
        System.out.print(Formatter.tipSummary(bill, percent));
        System.out.println();

        System.out.println("=== Celsius to Fahrenheit ===");
        System.out.println(String.format("%8s %8s", "C", "F"));
        for (int c = -40; c <= 100; c += 20) {
            System.out.println(Formatter.tempRow(c));
        }
        System.out.println();

        System.out.println("=== Scanner on a String ===");
        System.out.print("Type some whole numbers on one line: ");
        String numbers = in.nextLine();
        System.out.println("Sum: " + Formatter.sumOfInts(numbers));
        System.out.print("Type a sentence: ");
        String sentence = in.nextLine();
        System.out.println("First word: \"" + Formatter.firstWord(sentence) + "\"");

        System.out.print("Type five test scores on one line: ");
        String scoreLine = in.nextLine();
        Scanner sc = new Scanner(scoreLine);
        int[] scores = new int[5];
        int n = 0;
        while (n < scores.length && sc.hasNextInt()) {
            scores[n] = sc.nextInt();
            n++;
        }
        if (n == 5) {
            System.out.println(String.format("Average: %.2f", Formatter.average(scores)));
        } else {
            System.out.println("That was " + n + " scores, not 5. Skipping the average.");
        }

        in.close();
    }
}
