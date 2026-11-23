package example09.examples;

import java.util.Optional;

public class OptionalCreation {
    public static void main(String[] args) {
        // of: the value must not be null
        Optional<String> a = Optional.of("Jupiter");
        System.out.println(a);   // Optional[Jupiter]


        // ofNullable: null gives an empty Optional
        String missing = null;
        Optional<String> b = Optional.ofNullable(missing);
        System.out.println(b);   // Optional.empty


        // empty: explicitly no value
        Optional<String> c = Optional.empty();
        System.out.println(c);   // Optional.empty


        // of(null) fails immediately
        Optional<String> d = Optional.of(missing);
        // NullPointerException

    }
}
