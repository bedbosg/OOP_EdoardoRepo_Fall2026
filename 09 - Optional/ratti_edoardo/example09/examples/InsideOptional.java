package example09.examples;

import java.util.Map;
import java.util.Optional;

public class InsideOptional {
    static Map<String, String> CAPITALS = Map.of("Italy", "Rome", "Switzerland", "Bern");

    static Optional<String> capitalOf(String country) {
        return Optional.ofNullable(CAPITALS.get(country));
    }

    public static void main(String[] args) {
        Optional<String> italy = capitalOf("Italy");
        Optional<String> atlantis = capitalOf("Atlantis");

        System.out.println(italy.isPresent());     // true
        System.out.println(italy.isEmpty());       // false

        System.out.println(atlantis.isPresent());  // false
        System.out.println(atlantis.isEmpty());    // true

        System.out.println(italy);                 // Optional[Rome]
        System.out.println(atlantis);              // Optional.empty
    }
}