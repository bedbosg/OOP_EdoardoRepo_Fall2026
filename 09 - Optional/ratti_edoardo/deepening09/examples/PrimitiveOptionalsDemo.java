package deepening09.examples;

import java.util.*;
import java.util.stream.Collectors;

public class PrimitiveOptionalsDemo {

    // Pencils per student in an exact share; no leftovers allowed.
    static OptionalInt equalShare(int pencils, int students) {
        if (pencils < 0 || students <= 0 || pencils % students != 0) {
            return OptionalInt.empty();
        }
        return OptionalInt.of(pencils / students);
    }

    // Rectangular floor area in mm²; dimensions must be positive.
    static OptionalLong floorArea(int widthMm, int lengthMm) {
        if (widthMm <= 0 || lengthMm <= 0) {
            return OptionalLong.empty();
        }
        return OptionalLong.of((long) widthMm * lengthMm);
    }

    // Unit price in CHF per litre; the volume must be positive.
    static OptionalDouble pricePerLitre(double price, double litres) {
        if (price < 0 || litres <= 0) {
            return OptionalDouble.empty();
        }
        return OptionalDouble.of(price / litres);
    }

    public static void main(String[] args) {
        // Present, empty, and present zero
        System.out.println(equalShare(12, 4).orElseThrow()); // 3
        System.out.println(equalShare(10, 4).isEmpty());     // true
        System.out.println(equalShare(0, 4).orElseThrow());  // 0

        // Other numerical types
        System.out.println(floorArea(70_000, 50_000).orElseThrow()); // 3500000000
        System.out.println(pricePerLitre(8.40, 2.0).orElseThrow());  // 4.2

        // Generic and primitive-specific optionals
        Optional<Integer> boxedShare = Optional.of(12 / 4);
        OptionalInt primitiveShare = OptionalInt.of(12 / 4);
        System.out.println(boxedShare.get());          // 3
        System.out.println(primitiveShare.getAsInt()); // 3

        // Optional.map() on a single value
        Optional<Integer> twoRounds = boxedShare.map(share -> share * 2);
        System.out.println(twoRounds.orElseThrow()); // 6

        // A zero fallback hides the difference between empty and zero
        System.out.println(equalShare(10, 4).orElse(0)); // 0
        System.out.println(equalShare(0, 4).orElse(0));  // 0

        // Exact shares of 12 pencils for several group sizes
        List<Integer> shares = List.of(3, 4, 5, 0).stream()
                .map(students -> equalShare(12, students))
                .filter(OptionalInt::isPresent)
                .map(OptionalInt::getAsInt)
                .collect(Collectors.toList());
        System.out.println(shares); // [4, 3]
    }
}