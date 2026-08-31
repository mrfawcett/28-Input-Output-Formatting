# Input, Output & Formatting

**Unit 1 — Programming Fundamentals & Debugging** · Pairs with lecture 1.4 Input, Output & Formatting

The school store prints receipts, and the columns never line up. A bagel is
1.25, a hoodie is 24.99, and when you glue them together with `+` and
`println` the decimal points wander all over the page. Lecture 1.4 gave you
two tools for this: `String.format` to lay text out in columns, and `Scanner`
to pull numbers back out of a line of text. This assignment uses both, and it
walks straight through the bug you saw in class — *"why did my average come
out 0?"* — three separate times.

One design note. `Scanner` on `System.in` cannot be autograded (the grader
has no keyboard). So every method here takes a `String` and returns a
`String` or a number. `new Scanner(line)` reads a `String` exactly the way
`new Scanner(System.in)` reads the keyboard — same `nextInt()`, same
`hasNextInt()`, same `next()`. `Main.java` is an interactive version you can
run yourself.

---

## What you are given

| File | Status | Purpose |
|---|---|---|
| `src/main/java/Formatter.java` | **you complete this** | seven static methods, all formatting or parsing |
| `src/main/java/Main.java` | provided | an interactive receipt / tip / temperature demo that calls your methods — run it, it is not graded |
| `src/test/java/*Test.java` | provided | the autograder's tests — read them |
| `pom.xml`, `grading.json` | provided | build and grading setup — do not edit |

## Format-string cheat sheet

`String.format(pattern, value1, value2, ...)` returns a `String`. Each `%`
placeholder in the pattern is replaced by the next value, in order.

| Placeholder | Means | `String.format(...)` | Result |
|---|---|---|---|
| `%d` | whole number | `"%d", 42` | `42` |
| `%5d` | whole number, right-aligned in 5 columns | `"%5d", 42` | `   42` |
| `%f` | decimal number (6 decimals by default) | `"%f", 3.5` | `3.500000` |
| `%.2f` | decimal number, 2 decimals | `"%.2f", 3.5` | `3.50` |
| `%8.2f` | 2 decimals, right-aligned in 8 columns | `"%8.2f", 3.5` | `    3.50` |
| `%.1f` | 1 decimal | `"%.1f", 98.6` | `98.6` |
| `%s` | a String | `"%s", "Tea"` | `Tea` |
| `%12s` | String, right-aligned in 12 columns | `"%12s", "Tea"` | `         Tea` |
| `%-12s` | String, **left**-aligned in 12 columns | `"%-12s", "Tea"` | `Tea         ` |
| `%n` | newline | | |
| `%%` | a literal percent sign | | |

Three rules that catch people:

- **The width is a minimum.** `%-12s` pads a short name out to 12 but never
  cuts a long one. `%5d` with `123456` prints all six digits.
- **`%d` wants an int, `%f` wants a double.** `String.format("%d", 3.5)`
  throws an exception at runtime. So does `"%f"` with an `int`.
- **`%.2f` rounds.** `24.999` prints as `25.00`. You do not need `Math.round`.

## Scanner on a String

```java
Scanner sc = new Scanner("3 4 5");
int sum = 0;
while (sc.hasNextInt()) {     // is there another whole number?
    sum += sc.nextInt();      // read it and move past it
}
// sum is 12
```

`hasNextInt()` looks ahead without consuming anything. `nextInt()` reads the
next whole number, skipping any whitespace in front of it. `next()` reads the
next *word* (anything up to the next whitespace). When the String runs out,
`hasNextInt()` is `false` and `nextInt()` throws — that is why you check first.

---

## What to write

| Method | Points | What it does |
|---|---|---|
| `String receiptLine(String item, int qty, double price)` | 12 | One receipt line, three aligned columns. |
| `String receiptTotal(double total)` | 8 | The `TOTAL` line, same width as a receipt line. |
| `double average(int[] scores)` | **20** | The real average, decimals and all. |
| `String tempRow(int celsius)` | **20** | One row of a Celsius/Fahrenheit table. |
| `int sumOfInts(String line)` | **20** | Adds every whole number in the line using a Scanner. |
| `String firstWord(String line)` | 8 | The first word in the line. |
| `String tipSummary(double bill, int percent)` | 12 | Three right-aligned lines: subtotal, tip, total. |

### receiptLine — exact pattern `"%-12s %5d %8.2f"`

Item name left-aligned in 12, a space, quantity right-aligned in 5, a space,
price right-aligned in 8 with 2 decimals. Every normal line is 27 characters.

```
receiptLine("Coffee", 2, 3.5)   ->  "Coffee           2     3.50"
receiptLine("Notebook", 12, 2.0) -> "Notebook        12     2.00"
                                     |<-- 12 -->| |<5>| |<- 8 ->|
```

A name longer than 12 characters is **not** cut off — `%-12s` is a minimum.
`receiptLine("Extra Large Pizza", 1, 18.5)` is `"Extra Large Pizza     1    18.50"`.

### receiptTotal — exact pattern `"%-12s %14.2f"` with `"TOTAL"` as the first value

`12 + 1 + 14 = 27`, the same width as `receiptLine`, so the decimal point
lands at the same index (24, counting from 0) and the receipt lines up.

```
receiptTotal(7.0)     ->  "TOTAL                  7.00"
receiptTotal(1234.5)  ->  "TOTAL               1234.50"
```

### average — the "why is it 0?" bug

Add the scores into an `int`. Then divide **as a double**. `sum / scores.length`
with two ints throws away everything after the decimal point *before* it is
stored in your `double`. Either cast — `(double) sum / scores.length` — or
accumulate into a `double` in the first place.

```
average({90, 80})  ->  85.0
average({1, 2})    ->  1.5      int division gives 1.0
average({7, 8, 8}) ->  7.666…   int division gives 7.0
```

Precondition: `scores.length >= 1`. You do not need to handle an empty array.

### tempRow — exact pattern `"%8d %8.1f"`

Fahrenheit is `C × 9 / 5 + 32`. In Java, `9 / 5` is `1`. Write `9.0 / 5`
(or `celsius * 9.0 / 5`). The order matters: `celsius * 9 / 5` with all ints
also loses the fraction, even if you convert afterward.

```
tempRow(100)  ->  "     100    212.0"
tempRow(37)   ->  "      37     98.6"      int division gives 98.0
tempRow(-1)   ->  "      -1     30.2"      int division gives 31.0
tempRow(-40)  ->  "     -40    -40.0"
```

Notice that `0`, `100`, `25` and `-40` come out right even with the bug.
Test with `37` or `1` — that is how you catch it.

### sumOfInts — the Scanner loop

`new Scanner(line)`, then `while (sc.hasNextInt())`. Precondition: the line
contains only whole numbers separated by whitespace, possibly none at all.

```
sumOfInts("3 4 5")     ->  12
sumOfInts("10 -2")     ->  8
sumOfInts("")          ->  0
sumOfInts("  7   8  ") ->  15
```

The trap here is not integer division; it is the empty line. If you split on
spaces and call `Integer.parseInt` on each piece, `""` and `"     "` blow up.
`hasNextInt()` simply returns `false` and your loop never runs.

### firstWord — one `next()`

`new Scanner(line).next()`. Precondition: the line has at least one word.

```
firstWord("hello world")  ->  "hello"
firstWord("   Go Bears")  ->  "Go"        leading spaces skipped
firstWord("single")       ->  "single"    no space anywhere
firstWord("Hello, world") ->  "Hello,"    punctuation is part of the word
```

`line.substring(0, line.indexOf(" "))` fails on two of those four. Work out which.

### tipSummary — exact pattern `"Subtotal: %8.2f%nTip: %13.2f%nTotal: %11.2f%n"`

Tip is `bill * percent / 100.0`. Total is `bill + tip`. Three lines, each
ending in `%n`, each 18 characters wide so the decimal points stack:

```
tipSummary(40.0, 15)  ->  Subtotal:    40.00
                          Tip:          6.00
                          Total:       46.00
```

Why those widths: `"Subtotal: "` is 10 characters, so the number gets 8;
`"Tip: "` is 5, so the number gets 13; `"Total: "` is 7, so the number gets 11.
`10 + 8 = 5 + 13 = 7 + 11 = 18`. When you design your own tables, this is the
arithmetic you do.

`percent` is an `int`. `percent / 100` is `0` for every percent under 100,
which makes every tip `0.00`. Divide by `100.0`.

Use `%n`, not `\n`, inside a format pattern. `%n` prints the correct newline
for whatever computer runs the code. (The tests accept either, but get in
the habit.)

---

## Examples

A full receipt, built from your methods:

```
Bagel            1     1.25
Coffee           2     3.50
Notebook        12     2.00
TOTAL                 32.25
```

A temperature table, one `tempRow` per line:

```
     -40    -40.0
       0     32.0
      37     98.6
     100    212.0
```

And a line typed by a user, handed to a Scanner:

```
sumOfInts("88 92 79 95")  ->  354
firstWord("88 92 79 95")  ->  "88"
```

## Running the tests

`mvn test` runs everything; `mvn test -Dtest=TempRowTest` runs one rubric line.

| Test class | Rubric line | Points |
|---|---|---|
| `ReceiptLineTest` | receiptLine | 12 |
| `ReceiptTotalTest` | receiptTotal | 8 |
| `AverageTest` | average | 20 |
| `TempRowTest` | tempRow | 20 |
| `SumOfIntsTest` | sumOfInts | 20 |
| `FirstWordTest` | firstWord | 8 |
| `TipSummaryTest` | tipSummary | 12 |

The autograder awards a rubric line only when **every** test in that class
passes. A `tempRow` that is right for 100 but wrong for 37 earns 0 of 20.

When a formatting test fails, the message shows the expected String and
yours side by side. Count the spaces. Nine times out of ten the width is off
by one or the decimals are wrong.

## Suggested order

1. `receiptLine` — one `String.format` call. Run `ReceiptLineTest`. Get the
   three widths right and you understand the whole assignment.
2. `receiptTotal` — same idea, two placeholders. Check that it is 27 wide.
3. `average` — write it, then test it with `{1, 2}` before you run the
   tests. If you see `1.0`, you found the bug the lecture warned you about.
4. `tempRow` — compute Fahrenheit into a `double` variable *first*, print
   it for 37, and only then wrap it in `String.format`.
5. `sumOfInts` — the `hasNextInt()` loop from the cheat sheet. Test `""`.
6. `firstWord` — one line.
7. `tipSummary` — three placeholders and `%n`. Then run `Main` and buy
   yourself a hoodie.

## Rules of the road

- AP Java subset only: `String.format`, `Scanner`, `String` methods,
  arithmetic, loops and `if`. No `StringBuilder`, no `Arrays`, no
  `String.split` (you have a Scanner — use it), no streams.
- Do not change method headers or provided code.
- Do not touch `src/test`, `pom.xml`, `grading.json`, or `.github`. The
  autograder checks that they are byte-identical to the template before it
  runs a single test; if they differ it stops and awards nothing, and the
  change shows up in the roster.
- `Main.java` is yours to play with. Nothing in it is graded, and breaking it
  costs you nothing — but keep it compiling or `mvn test` will not run.
