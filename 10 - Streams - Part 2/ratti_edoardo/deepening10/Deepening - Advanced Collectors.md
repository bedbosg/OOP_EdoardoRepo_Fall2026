# Deepening — Advanced Collectors

#### Object Oriented Programming - Prof. Tiziano Leidi - Bachelor in Computer Science - SUPSI

---

A **downstream collector** is a collector passed as an argument to another collector. With `Collectors.groupingBy(classifier, downstream)`, the classifier assigns each element to a group, and the downstream collector determines the value stored for that group. The one-argument form of `Collectors.groupingBy()` stores a list of elements for each group. A downstream collector can produce a count, a summary, or any other result the group needs.

`Collectors.partitioningBy(predicate, downstream)` also accepts a downstream collector. It splits the elements into `true` and `false` partitions and applies the collector to each. Both keys are present even when one partition is empty. A grouping, by contrast, creates keys as its classifier encounters them.

A downstream collector can itself contain another collector. For example, one collector can extract names, then give those names to a collector that joins them into a string. Read the nesting from the outside in to follow where each element goes.

## Example data

The examples use five students across three courses. A student passes with at least 60 points.

```java
record Student(String name, String course, int points, List<String> languages) {}

List<Student> students = List.of(
        new Student("Anna",  "OOP",        82, List.of("Java", "Python")),
        new Student("Luca",  "OOP",        55, List.of("Java")),
        new Student("Sara",  "Algorithms", 91, List.of("C", "Java")),
        new Student("Marco", "Algorithms", 67, List.of("Python")),
        new Student("Elena", "Databases",  48, List.of("SQL", "Java")));

Predicate<Student> passed = s -> s.points() >= 60;
```

The tables display results in a fixed order for readability. `Collectors.groupingBy()` and `Collectors.toSet()` make no guarantee about iteration order.

## 1. `counting()` — count elements in each group

`Collectors.counting()` returns the number of elements it receives as a `Long`. Use it when the result needs the size of each group.

To count course enrollments, use `Student::course` as the classifier.

```java
Map<String, Long> countByCourse = students.stream()
        .collect(Collectors.groupingBy(
                Student::course,
                Collectors.counting()));
```

OOP and Algorithms each map to `2L`. Databases maps to `1L`.

To count passes and failures separately, put `Collectors.partitioningBy()` inside the grouping. Each course now maps to a Boolean-keyed map, and `Collectors.counting()` supplies the value for each partition.

```java
Map<String, Map<Boolean, Long>> outcomesByCourse = students.stream()
        .collect(Collectors.groupingBy(
                Student::course,
                Collectors.partitioningBy(passed, Collectors.counting())));
```

| Course     | `true` (passed) | `false` (failed) |
|------------|----------------:|-----------------:|
| Algorithms |               2 |                0 |
| Databases  |               0 |                1 |
| OOP        |               1 |                1 |

For example, `outcomesByCourse.get("Databases").get(true)` returns `0L` because the pass partition exists and is empty.

## 2. `summarizingInt()` — compute several statistics together

`Collectors.summarizingInt(mapper)` extracts an integer from each element and collects the count, sum, minimum, maximum, and average. Its result is an `IntSummaryStatistics` object.

To report score statistics per course, use `Student::points` as the mapper.

```java
Map<String, IntSummaryStatistics> pointsByCourse = students.stream()
        .collect(Collectors.groupingBy(
                Student::course,
                Collectors.summarizingInt(Student::points)));

double oopAverage = pointsByCourse.get("OOP").getAverage(); // 68.5
```

| Course     | Count |  Sum |  Min | Max | Average |
|------------|------:|-----:|-----:|----:|--------:|
| Algorithms |     2 |  158 |   67 |  91 |   79.0  |
| Databases  |     1 |   48 |   48 |  48 |    48.0 |
| OOP        |     2 |  137 |   55 |  82 |    68.5 |

To calculate the average across all students from these summaries, divide the combined sum by the combined count, `343.0 / 5 = 68.6`. Averaging the course averages would give each course equal weight, even though course sizes differ.

## 3. `mapping()` — transform each element before collecting it

`Collectors.mapping(mapper, downstream)` applies a function to each element and forwards the result to another collector. Use it when grouping needs the original object and the group result needs one of its properties.

To build a roster, group whole students by course, map each student to their name, and join the names into one string per course.

```java
Map<String, String> rosterByCourse = students.stream()
        .collect(Collectors.groupingBy(
                Student::course,
                Collectors.mapping(
                        Student::name,
                        Collectors.joining(", ", "[", "]"))));
```

OOP maps to the string `"[Anna, Luca]"`. Within each roster, names follow encounter order. Replacing `Collectors.joining()` with `Collectors.toList()` would collect a list of names per course.

## 4. `filtering()` — select elements within each group

`Collectors.filtering(predicate, downstream)` forwards only matching elements to another collector. As a downstream collector of `Collectors.groupingBy()`, it applies the predicate after classification, so a group can remain present even when none of its elements pass the predicate.

To count passing students per course, keep the course grouping and filter the input to each count.

```java
Map<String, Long> passesByCourse = students.stream()
        .collect(Collectors.groupingBy(
                Student::course,
                Collectors.filtering(passed, Collectors.counting())));
```

Databases maps to `0L` because Elena establishes the group and contributes nothing to the count. Applying `Stream.filter(passed)` before grouping would remove Elena before the classifier runs, so the Databases key would be absent.

The same filter can feed `Collectors.maxBy()` to find the highest-scoring passing student in each course.

```java
Comparator<Student> byPoints = Comparator.comparingInt(Student::points);

Map<String, Optional<Student>> bestPassingStudent = students.stream()
        .collect(Collectors.groupingBy(
                Student::course,
                Collectors.filtering(passed, Collectors.maxBy(byPoints))));
```

Algorithms contains Sara, OOP contains Anna, and Databases maps to `Optional.empty()`. Both examples keep the Databases key. The value represents an empty downstream input as either zero or an empty optional, depending on the collector.

## 5. `flatMapping()` — forward zero or more values per element

`Collectors.flatMapping(mapper, downstream)` maps each element to a stream and forwards the individual elements of that stream to another collector. Use it when one input can contribute several values.

To collect the distinct languages listed by passing students, select those students and flatten their language lists into a set per course.

```java
Map<String, Set<String>> passingLanguagesByCourse = students.stream()
        .collect(Collectors.groupingBy(
                Student::course,
                Collectors.filtering(
                        passed,
                        Collectors.flatMapping(
                                s -> s.languages().stream(),
                                Collectors.toSet()))));
```

| Course     | Distinct languages  |
|------------|---------------------|
| Algorithms | `[C, Java, Python]` |
| Databases  | `[]`                |
| OOP        | `[Java, Python]`    |

Sara contributes `C` and `Java` individually. A student with an empty language list contributes zero languages. `Collectors.toSet()` keeps each distinct language once per course. Using `Collectors.mapping(Student::languages, Collectors.toList())` at the same position would keep each student's list as a single element and produce a `List<List<String>>` per course.

## 6. Additional Downstream Collectors

`Collectors.teeing(first, second, merger)` feeds each input element to both collectors. Once both finish, the merger 
combines their results into a single value. It is useful when two calculations must operate on the same group of elements.

`Collectors.reducing(identity, mapper, operation)` transforms each input into a value and combines those values using 
an associative operation. The identity provides the starting value and the result for an empty input. It is useful for 
custom aggregations within each group.

`Collectors.collectingAndThen(downstream, finisher)` applies a finishing function after the downstream collector 
produces its result. Within `groupingBy()`, this transformation occurs separately for each group. It is useful for 
adapting or finalizing collected values.

> These are not the only downstream operations available. Further downstream collectors and their applications exist 
> beyond those covered in this deepening and are left for independent study.
