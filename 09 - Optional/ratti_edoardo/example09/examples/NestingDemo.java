package example09.examples;

import java.util.Optional;

public class NestingDemo {
    public static void main(String[] args) {
        Catalogue catalogue = Catalogue.create();
        Optional<Planet> jupiter =
                catalogue.getPlanet("Jupiter");

        // getLargestMoon already returns an Optional
        Optional<Optional<Moon>> nested =
                jupiter.map(Planet::getLargestMoon);
        System.out.println(nested);
        // Optional[Optional[Ganymede]]

        // each further step has to reach one level deeper
        Optional<Optional<Optional<String>>> worse = nested
                .map(o -> o.map(Moon::getDiscoverer));
        System.out.println(worse);
        // Optional[Optional[Optional[Galileo]]]
    }
}