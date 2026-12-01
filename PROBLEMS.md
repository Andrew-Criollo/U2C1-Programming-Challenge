# Programming Challenge: Problems

Write each method below in `src/main/java/Solution.java`. Every method
**returns** its answer. You do not need to print anything but can do so for debugging purposes.

The official tests call your methods directly and check what they
return.

Do not change any method's name or parameters, or the tests won't be able to
call it.

You can use the Java reference sheet (See Google Classroom)

Run `mvn clean test` at any time to see which tests pass.

## Testing your code with a main method

You may add a `main` method to `Solution.java` to try out your methods
yourself. It is **for your own testing only** - the official tests never run
it, and it does not affect your grade. Create a `Solution` object, call your
methods, and print what they return:

```java
public static void main(String[] args) {
    Solution s = new Solution();
    System.out.println(s.everyOtherChar("Computer"));   // should print Cmue
    System.out.println(s.halvingSteps(30));             // should print 4
    System.out.print(s.rightTriangle(3, "*"));          // should print a triangle
}
```

Put the `main` method inside the `Solution` class, next to the other methods.
Do not create a separate class or file - `Solution.java` is the only file
that gets graded.

## Problem 1: Every Other Character (for loop)

```java
public String everyOtherChar(String str)
```

Use a **for loop** to build and return a String made of every other
character in `str`, starting with the first character (index 0).

If one of those characters is a space, skip it - do not add it to the
result.

```java
s.everyOtherChar("Computer");   // returns "Cmue"
s.everyOtherChar("ab cd");      // returns "ad"  (index 2 is a space, so it's skipped)
```

## Problem 2: Halving Steps (while loop)

```java
public int halvingSteps(int num)
```

Use a **while loop** to count how many times `num` can be halved (divided by
2 using int division) until it gets down to 1. Return that count.

If `num` is already 1 or less, it can't be halved, so return `0`.

```java
s.halvingSteps(30);   // returns 4   (30 -> 15 -> 7 -> 3 -> 1)
s.halvingSteps(45);   // returns 5   (45 -> 22 -> 11 -> 5 -> 2 -> 1)
```

## Problem 3: Factorial (for or while loop)

```java
public double factorial(int num)
```

Use a loop (for or while - your choice) to calculate and return `num!`
(num factorial): `num * (num - 1) * ... * 2 * 1`. `num` will be between 0
and 170.

- `0!` is `1`.
- Factorials get big fast, so store the result in a `double`, not an `int`.
- Do not use a built-in factorial method - you must use a loop. If you do use built-in method, you will receive a 0% for the programming challenge.

```java
s.factorial(5);   // returns 120.0   (5 * 4 * 3 * 2 * 1)
s.factorial(0);   // returns 1.0
```

## Problem 4: Right Triangle (nested loops)

```java
public String rightTriangle(int rows, String symbol)
```

Use **nested loops** to build and return a right triangle made of `symbol`.
The triangle has `rows` rows: row 1 has 1 symbol, row 2 has 2 symbols, and so
on. Every row ends with `"\n"` (a new line), including the last one.

```java
s.rightTriangle(3, "*");   // returns "*\n**\n***\n"
```

`"\n"` is the new line character, so if you printed that String it would
look like this:

```
*
**
***
```
