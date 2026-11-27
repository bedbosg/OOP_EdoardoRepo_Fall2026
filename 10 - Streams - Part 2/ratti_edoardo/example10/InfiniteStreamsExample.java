package example10;

import java.util.stream.Stream;

public class InfiniteStreamsExample {
    public static void main(String[] args) {
        // each value from the previous one
        Stream<Integer> evens =
                Stream.iterate(2, i -> i + 2);

        // each value independent
        Stream<Double> randoms =
                Stream.generate(Math::random);

        // nothing has been computed yet
        // the sources are lazy
    }
}
