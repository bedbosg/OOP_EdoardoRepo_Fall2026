package example09.examples;

import java.util.Optional;

public class OrDemo {
    public static void main(String[] args) {
        Catalogue catalogue = Catalogue.create();

        Optional<Planet> p = catalogue.getPlanet("Pluto")
                .or(() -> catalogue.getPlanet("Earth"));
        System.out.println(p); // Optional[Earth]

        // the result is still an Optional: the chain goes on
        String name = catalogue.getPlanet("Pluto")
                .or(() -> catalogue.getPlanet("Earth"))
                .map(Planet::getName)
                .orElse("none");
        System.out.println(name); // Earth
    }
}
