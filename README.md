# Difference-Arrays-ArrayLists

CSC262 Module 3 discussion: arrays and ArrayLists

## Run

```text
javac src/DifferenceArraysArrayLists.java
java -cp src DifferenceArraysArrayLists
```

In NetBeans or another IDE, open the project, set `DifferenceArraysArrayLists` as the main class, and run it.

## Discussion post

In Java, an array and an ArrayList both store a group of related values, but they work a little differently. An array has a fixed length. Once you create it with something like `new int[10]` or an initializer list, you cannot change how many slots it has. You use indexes starting at 0 with `values[i]`, and you get the capacity from `values.length` (no parentheses). Arrays work well when you already know the size, or when you make a larger array than you need and keep another variable for how many elements are actually filled (Horstmann, 2017).

An ArrayList is part of `java.util`. It also keeps items in order and lets you use an index, but the size can change when you call methods like `add`, `remove`, or `add(index, value)`. You use `size()` instead of `length`, and `get` / `set` instead of brackets. ArrayList stores objects, so you cannot write `ArrayList<double>`. You use a wrapper type such as `Double` or `Integer`. Java can auto-box a primitive when you add it (Horstmann, 2017).

The main idea is that arrays are simpler and fixed, while ArrayLists are more flexible. Arrays can hold primitives directly and are easy to loop through, but inserting or deleting in the middle means shifting elements yourself and watching the bounds. ArrayList methods do that shifting for you and can grow when needed. That is convenient, but you pay a little overhead and have to use wrappers for numbers. I would use an array when the length is known and stays the same. I would use an ArrayList when I need the list to grow or when inserts and removes are going to happen often.

The program in this repo (`DifferenceArraysArrayLists.java`) shows those points with short examples: fixed vs growing size, `[]` vs `get`/`set`, shifting vs `add`/`remove`, and `double[]` vs `ArrayList<Double>`.

## References

Horstmann, C. S. (2017). *Big Java: Late objects* (2nd ed.). John Wiley & Sons.
