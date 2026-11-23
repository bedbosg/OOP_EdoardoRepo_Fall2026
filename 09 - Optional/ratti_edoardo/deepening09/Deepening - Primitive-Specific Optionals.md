# Primitive-Specific Optionals
#### Object Oriented Programming - Prof. Tiziano Leidi - Bachelor in Computer Science - SUPSI

---

A method sometimes has no valid numerical result. For example, can 12 pencils be shared equally among 4 students without leftovers? Each student gets 3 pencils. With 10 pencils, there is no exact share. With 0 pencils, the exact share is 0.

Returning `0` for 10 pencils would be misleading, because `0` is also the valid result for 0 pencils. Returning a sentinel value such as `-1` avoids that collision, but the return type `int` does not reveal the convention. Every caller must know that `-1` means "no result", and a caller who forgets can use it as if it were a real number of pencils. A method that returns `OptionalInt` can distinguish an empty result from a present result of zero, and its return type announces that the result may be absent.

## Primitive-specific optional classes

Java provides three classes in `java.util` for calculations that may yield a primitive value.

| Class            | Value when present | Example                               |
|------------------|--------------------|---------------------------------------|
| `OptionalInt`    | `int`              | Pencils per student in an exact share |
| `OptionalLong`   | `long`             | Floor area in square millimetres      |
| `OptionalDouble` | `double`           | Price per litre                       |

Use `of(value)` to create a present result and `empty()` when the calculation has no result.

```java
static OptionalInt equalShare(int pencils, int students) {
    if (pencils < 0 || students <= 0 || pencils % students != 0) {
        return OptionalInt.empty();
    }
    return OptionalInt.of(pencils / students);
}
```

```java
equalShare(12, 4).orElseThrow(); // 3
equalShare(10, 4).isEmpty();     // true
equalShare(0, 4).orElseThrow();  // 0
```

The same pattern works for other numerical types. A hall measuring 70,000 by 50,000 mm has an area of 3,500,000,000 mm², which requires a `long` for this integer calculation. Cast one factor to `long` before multiplying so the multiplication itself uses `long` arithmetic.

```java
static OptionalLong floorArea(int widthMm, int lengthMm) {
    if (widthMm <= 0 || lengthMm <= 0) {
        return OptionalLong.empty();
    }
    return OptionalLong.of((long) widthMm * lengthMm);
}
```

A 2-litre bottle costing CHF 8.40 has a unit price of CHF 4.20 per litre. This example assumes finite inputs. The method returns an empty result if the price is negative or the volume is zero or negative.

```java
static OptionalDouble pricePerLitre(double price, double litres) {
    if (price < 0 || litres <= 0) {
        return OptionalDouble.empty();
    }
    return OptionalDouble.of(price / litres);
}
```

## Generics and primitive types

Java generics accept reference types as type arguments. `Optional<int>` therefore fails to compile. `Optional<Integer>` uses the wrapper class `Integer`, so Java boxes the result of `12 / 4` when passing it to `Optional.of()`. `OptionalInt.of()` takes an `int` directly.

```java
Optional<Integer> boxedShare = Optional.of(12 / 4);
OptionalInt primitiveShare = OptionalInt.of(12 / 4);
```

The specialized classes provide this same way to express absence with a primitive value. `OptionalLong` and `OptionalDouble` avoid boxing their values into `Long` and `Double`.

Java has no primitive-specific optional for `boolean`, `char`, `byte`, `short`, or `float`, so there is no `OptionalBoolean` or `OptionalChar`. A possibly absent value of one of these types uses the generic class, for example `Optional<Boolean>` or `Optional<Character>`.

## Advantages and limitations

A method that returns `Optional<Integer>` or `OptionalInt` makes it explicit that the result may be absent. A caller can check for a value with `isPresent()`, supply a meaningful default with `orElse(...)`, or use `orElseThrow()` when absence is an error. Calling `getAsInt()` on an empty optional throws `NoSuchElementException`, so the caller must check for a value first or use one of these alternatives.

A default must have a clear meaning in the problem. `equalShare(10, 4).orElse(0)` gives the same number as `equalShare(0, 4).orElse(0)`. Keep the optional while the difference matters.

An optional is not a substitute for input validation. `equalShare()` still checks its arguments. The optional only tells the caller that no valid result exists.

A primitive-specific optional is still an object. The boxing it avoids is the conversion of its contained value to a wrapper. This can reduce overhead in numerical code, but a primitive-specific optional is not automatically faster in every program.

| Operation                                                  | `Optional<Integer>`       | `OptionalInt`              |
|------------------------------------------------------------|---------------------------|----------------------------|
| Read a present value                                       | `get()` returns `Integer` | `getAsInt()` returns `int` |
| Transform a present value with `map()`                     | Available                 | —                          |
| Keep a present value conditionally with `filter()`         | Available                 | —                          |
| Apply a function that returns an optional with `flatMap()` | Available                 | —                          |
| Supply another optional with `or()`                        | Available                 | —                          |

The same transformation methods are absent from `OptionalLong` and `OptionalDouble`. The generic API is useful when the caller needs to chain operations on a single optional. For example, multiplying the share by 2 gives the total number of pencils each student receives across two rounds. An empty share stays empty.

```java
Optional<Integer> twoRounds = boxedShare.map(share -> share * 2);
```

This `map()` belongs to `Optional` and acts on a single `Optional<Integer>`. It is not the `map()` of a stream, which the next example uses.

---

## Guided example — Finding exact shares with a stream

How many pencils would each student receive if 12 pencils were divided among 3, 4, 5, or 0 students? Keep only the exact shares.

```java
List<Integer> shares = List.of(3, 4, 5, 0).stream()
        .map(students -> equalShare(12, students))  // Stream<OptionalInt>
        .filter(OptionalInt::isPresent)             // Stream<OptionalInt>
        .map(OptionalInt::getAsInt)                 // Stream<Integer>
        .toList();                                  // List<Integer>

System.out.println(shares);                         // [4, 3]
```

1. The first `map()` calculates one optional per group size. Groups of 3 and 4 give shares of 4 and 3. A group of 5 would leave leftovers, and a group of 0 is invalid.
2. `filter()` keeps the two present results. It must come before extraction, because `getAsInt()` on an empty optional throws `NoSuchElementException`.
3. The second `map()` is `Stream.map()`, not `Optional.map()`. It applies `getAsInt()` to each `OptionalInt` that passed the filter. `Stream.map()` produces a stream of objects, so Java boxes the extracted values into `Integer`.
4. `toList()` gathers the resulting values into a list.

```