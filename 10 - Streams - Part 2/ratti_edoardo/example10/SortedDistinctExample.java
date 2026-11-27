package example10;

import java.util.Comparator;
import java.util.List;

public class SortedDistinctExample {
    public static void main(String[] args) {
        List<String> names = List.of("Ada", "Bob", "Ada", "Cy");

        System.out.println(names.stream().sorted().toList());
        //  [Ada, Ada, Bob, Cy]      natural order

        System.out.println(names.stream().distinct().toList());
        //  [Ada, Bob, Cy]


        System.out.println(names.stream()
                .sorted(Comparator.comparing(String::length))
                .toList());

        // never returns on an infinite stream:
        // Stream.iterate(1, i -> i + 1).sorted()
    }
}
