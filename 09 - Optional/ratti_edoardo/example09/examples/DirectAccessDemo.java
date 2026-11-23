package example09.examples;

import java.util.Optional;

public class DirectAccessDemo {
    public static void main(String[] args) {
        Catalogue catalogue = Catalogue.create();

        Optional<Planet> jupiter = catalogue
                .getPlanet("Jupiter");
        Optional<Planet> pluto = catalogue.getPlanet("Pluto");

        // no better than a null check
        if (jupiter.isPresent()) {
            Planet p1 = jupiter.get();
            System.out.println(p1.getName()); // Jupiter
        }

        Planet p2 = jupiter.orElseThrow(); // Jupiter
        // on an empty Optional, both if these throw
        // an NoSuchElementException
        // Planet p3 = pluto.get();
        // Planet p4 = pluto.orElseThrow();
    }
}
