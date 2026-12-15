## ex1 — `Matcher`

* **Code smells:**
  * *Long method:* `match()` did three different jobs in one method (clipping values, checking array lengths, and checking delta).
  * *Comments:* Inline comments only explained what each block of code was doing.
* **Bugs fixed:**
  * `match()` modified the input `actual` array in place and looped over it even when array lengths did not match.
* **What was changed (Techniques):**
  * *Guard Clause / Reorder Statements:* Moved the length check to the start of `match()`.
  * *Extract Method:* Extracted `isWithinDelta()` and `clipping()` so the code is easy to read without comments.
  * *Remove Side Effect & Comments:* Clipped values on the fly with `Math.min()` in a single loop instead of changing `actual`, removed the redundant comments and empty constructor.
  * *Tests (`MatcherTest`):* Replaced `assertTrue(!...)` with `assertFalse(...)` and added a check that `actual` is not modified.

---

## ex2 — `Configuration`

* **Code smells:**
  * *Duplicated code:* Reading a property, checking for `null`, parsing `int`, checking `> 0`, and checking `% interval` were repeated across `interval`, `duration`, and `departure`.
  * *Long method:* `load()` did all reading, parsing, validation, and field updates in one method while reusing the same temp variables.
  * *Exposed fields:* `interval`, `duration`, and `departure` were `public`.
* **Bugs fixed:**
  * Fields were updated before all checks passed, leaving partial state on error.
  * Invalid numbers threw an unchecked `NumberFormatException` instead of `ConfigurationException`.
* **What was changed (Techniques):**
  * *Encapsulate Field:* Made fields `private` and added getters (`getInterval()`, `getDuration()`, `getDeparture()`).
  * *Extract Method:* Extracted `readPositiveInt()` and `readMultipleOfInterval()` to remove duplication.
  * *Atomic Assignment & Exception Handling:* Assigned fields only after all checks pass, and caught `NumberFormatException` to throw `ConfigurationException`.
  * *Tests (`ConfigurationTest`):* Updated to use getters, replaced deprecated `StringBufferInputStream` with `ByteArrayInputStream`, and added tests for missing and non-numeric values.

---

## ex3 — `Expression`

* **Code smells:**
  * *Primitive obsession:* Node type and operation were stored as a raw `char op` (`'c'`, `'+'`, `'-'`, `'*'`, `'/'`), so invalid operators failed only at runtime.
  * *Temporary field:* `constant` was only used for constants, while `left` and `right` were only used for binary operations.
  * *Switch statement:* `evaluate()` used a `switch (op)` instead of polymorphism.
* **What was changed (Techniques):**
  * *Replace Type Code with Subclasses:* Turned `Expression` into an interface and created `Constant`, abstract `BinaryExpression`, and subclasses `Addition`, `Subtraction`, `Multiplication`, `Division`.
  * *Replace Conditional with Polymorphism:* Removed `switch (op)` by giving each class its own `evaluate()` / `apply()` logic.
  * *Template Method / Validation:* Put shared `left`/`right` fields, null checks, and `evaluate()` in `BinaryExpression`.
  * *Tests (`ExpressionTest`):* Updated to use the new classes and fixed `assertEquals(expected, actual)` argument order.

---

## ex4 — `Person` & Clients

* **Code smells:**
  * *Data class:* `Person` only held public fields (`last`, `first`, `middle`) with no methods.
  * *Feature envy & Inappropriate intimacy:* `Client1`–`Client4` accessed `Person`'s public fields directly and did all formatting themselves.
  * *Duplicated code & Shotgun surgery:* Formatting `"last, first [middle]"` and checking `middle != null` were repeated across multiple client classes.
* **What was changed (Techniques):**
  * *Encapsulate Field:* Made `Person` fields `private final` and added getters (`getFirst()`, `getMiddle()`, `getLast()`).
  * *Move Method:* Moved name formatting into `Person` (`formatFullName()`, `formatLastFirst()`, `toString()`).
  * *Extract Method:* Added `hasMiddleName()` to check both `null` and empty strings in one place.
  * *Delegate:* Updated `Client1`–`Client4` to call `Person` methods while keeping their public signatures intact (`PersonClientsTest` unchanged).

---

## ex5 — `CsvWriter`

* **Code smells:**
  * *Divergent change:* `CsvWriter` mixed two separate responsibilities — CSV formatting rules (commas and quotes) and writing output directly to `System.out`.
  * *Comments (in tests):* `CsvWriterTest` only showed expected output in comments with no assertions.
* **What was changed (Techniques):**
  * *Extract Class:* Created `CsvFormatter` (`formatLine()`, `formatField()`, `needsQuoting()`, `formatQuoted()`) to handle CSV formatting separately from I/O, using `StringBuilder` and `String.replace()` instead of character-by-character printing.
  * *Dependency Injection:* Updated `CsvWriter` to accept `Writer` / `PrintWriter` and `CsvFormatter` in constructors, while keeping the default `CsvWriter()` writing to `System.out`.
  * *Tests (`CsvWriterTest`):* Used `StringWriter` and `assertEquals` to automatically check the output.

---

## ex6 — `TicTacToe`

* **Code smells:**
  * *Duplicated code:* Checking three matching cells was repeated four times in `winner()`, and scanning for empty cells was repeated twice in `suggestMove()`.
  * *Long method:* `winner()` and `suggestMove()` mixed multiple steps in one block.
  * *Comments:* Comments in `winner()` only restated what the code blocks did.
  * *Primitive obsession & Exposed state:* Magic values (`9`, `'-'`, `-1`, indices) were scattered in code, and `public StringBuffer board` exposed mutable state even though `makeMove()` returns a new `TicTacToe`.
* **What was changed (Techniques):**
  * *Encapsulate Field:* Replaced `public StringBuffer board` with `private final String board` and added `getBoard()`.
  * *Replace Magic Values with Constants:* Added `EMPTY`, `BOARD_SIZE`, `NO_MOVE`, and `WINNING_LINES` to check all 8 winning lines in one loop.
  * *Extract Method & Validation:* Extracted `findWinningMove()`, `findFirstAvailableMove()` (using `board.indexOf(EMPTY)`), `isWinningLine()`, `isCellEmpty()`, `validateBoard()`, and `validatePosition()`, and removed redundant comments (`TicTacToeTest` unchanged).