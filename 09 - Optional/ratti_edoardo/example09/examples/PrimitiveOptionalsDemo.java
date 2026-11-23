package example09.examples;

import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.stream.IntStream;

public class PrimitiveOptionalsDemo {
    public static void main(String[] args) {
        // OptionalInt
        OptionalInt max = IntStream.of(1, 2, 3).max();
        System.out.println(max.getAsInt()); // 3

        // OptionalDouble
        OptionalDouble avg = IntStream.of(1, 2, 3).average();
        System.out.println(avg.isPresent());   // true
        System.out.println(avg.getAsDouble()); // 2.0

        // Empty primitive Optional
        OptionalDouble none = IntStream.empty().average();
        System.out.println(none); // OptionalDouble.empty
        System.out.println(none.orElse(0.0)); // 0.0
    }
}

