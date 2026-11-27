package example10;

import java.util.List;
import java.util.stream.Stream;

public class LimitSkipExample {
    public static void main(String[] args) throws InterruptedException {
        Stream<Integer> naturals = Stream.iterate(1, i -> i + 1);

        // works: limit bounds the stream
        List<Integer> five = naturals
                .skip(3)
                .limit(5)
                .toList();
        System.out.println("skip(3).limit(5) = " + five);   // [4, 5, 6, 7, 8]

        // naturals.skip(3).toList();
        // never returns: skip does not bound anything
    }
}