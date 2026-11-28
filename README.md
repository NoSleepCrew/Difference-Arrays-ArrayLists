# Difference-Arrays-ArrayLists

CSC262 Module 3 Discussion — Arrays vs ArrayLists in Java

## How to run

```text
javac src/DifferenceArraysArrayLists.java
java -cp src DifferenceArraysArrayLists
```

Or open this folder in your IDE (NetBeans / IntelliJ / VS Code), set `DifferenceArraysArrayLists` as the main class, then Run.

## Discussion post

In Java, an **array** and an **ArrayList** both store a sequence of related values, but they are built for different situations. An array is a fixed-length collection of elements that all share the same type. After you create it—for example with `new int[10]` or with an initializer list—you cannot change how many slots it has. You reach each value with an index that starts at 0, using the familiar `values[i]` syntax, and you ask for capacity with `values.length` (no parentheses). Arrays are a good fit when you know the size ahead of time, or when you intentionally allocate a maximum capacity and keep a separate “how many are filled” counter for a partially filled array (Horstmann, 2017).

An **ArrayList** is a dynamic list from the `java.util` package. It also stores elements in order and supports indexed access, but its size can grow or shrink as you call methods such as `add`, `remove`, and `add(index, value)`. Instead of `length`, you use `size()`. Instead of brackets, you typically use `get` and `set`. Because an ArrayList holds objects, you cannot write `ArrayList<double>`; you use a wrapper type such as `Double` or `Integer`, and Java’s auto-boxing makes that feel natural when you add primitive values (Horstmann, 2017).

Conceptually, the biggest difference is **flexibility versus simplicity**. Arrays give you a simple, fixed structure and can store primitives directly, which is efficient and easy to loop through with a classic `for` or an enhanced `for`. The tradeoff is that inserting or deleting in the middle forces you to shift elements yourself and watch bounds carefully. ArrayLists hide that shifting behind methods and resize when needed, which makes growing collections and mid-list edits much easier—at the cost of a little overhead and the requirement to use wrapper types for numbers. In short: choose an array when the length is known and stable; choose an ArrayList when the collection must change size or when insert/remove convenience matters more than a fixed layout.

This repository’s sample program, `DifferenceArraysArrayLists.java`, prints side-by-side demos of fixed vs dynamic size, `[]` vs `get`/`set`, manual array shifting vs `add`/`remove`, and `double[]` vs `ArrayList<Double>`.

## References

Horstmann, C. S. (2017). *Big Java: Late objects* (2nd ed.). John Wiley & Sons.
