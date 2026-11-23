package example09.examples;

import java.util.Map;
import java.util.Optional;

public class DirectAccessDemoCapitals {
    static Map<String, String> CAPITALS = Map.of(
            "Italy", "Rome", "Japan", "Tokyo");

    static Optional<String> capitalOf(String country) {
        return Optional.ofNullable(CAPITALS.get(country));
    }

    public static void main(String[] args) {
        Optional<String> italy = capitalOf("Italy");
        Optional<String> atlantis = capitalOf("Atlantis");

        // no better than a null check
        if (italy.isPresent()) {
            System.out.println(italy.get()); // Rome
        }
        System.out.println(italy.orElseThrow()); // Rome

        // atlantis.get(); // NoSuchElementException
        // atlantis.orElseThrow(); // NoSuchElementException
        atlantis.orElseThrow();
        atlantis.orElseThrow(() -> new IllegalArgumentException("unknown country"));
    }
}

