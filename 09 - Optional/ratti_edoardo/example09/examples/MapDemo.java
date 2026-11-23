package example09.examples;

import java.util.Optional;

public class MapDemo {
    public static void main(String[] args) {
        Catalogue catalogue = Catalogue.create();
        Optional<String> a = catalogue.getPlanet("Jupiter")
                .map(Planet::getName);
        System.out.println(a); // Optional[Jupiter]
        Optional<Double> b = catalogue.getPlanet("Pluto")
                .map(Planet::getMass);
        System.out.println(b); // Optional.empty
        // a Function returning null gives an empty Optional
        Optional<String> c = catalogue.getPlanet("Earth")
                .map(p -> p.getLargestMoon().orElse(null))
                .map(m -> m.getDiscoverer().orElse(null));
        System.out.println(c);
    }
}
