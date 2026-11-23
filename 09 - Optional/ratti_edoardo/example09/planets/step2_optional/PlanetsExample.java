package example09.planets.step2_optional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class PlanetsExample {

    private static class Moon {
        private final String name;
        private final String discoverer;   // may be null

        Moon(String name, String discoverer) {
            this.name = name;
            this.discoverer = discoverer;
        }

        String getName() {
            return name;
        }

        Optional<String> getDiscoverer() {
            return Optional.ofNullable(discoverer);
        }
    }

    private static class Planet {
        private final String name;
        private final double mass;         // in 10^24 kg
        private final Moon largestMoon;    // may be null

        Planet(String name, double mass, Moon largestMoon) {
            this.name = name;
            this.mass = mass;
            this.largestMoon = largestMoon;
        }

        String getName() {
            return name;
        }

        double getMass() {
            return mass;
        }

        Optional<Moon> getLargestMoon() {
            return Optional.ofNullable(largestMoon);
        }
    }

    private static class Catalogue {
        private final Map<String, Planet> planets = new HashMap<>();

        void add(Planet planet) {
            planets.put(planet.getName(), planet);
        }

        Optional<Planet> getPlanet(String name) {
            return Optional.ofNullable(planets.get(name));
        }

        public static Catalogue create() {
            final Catalogue catalogue = new Catalogue();
            catalogue.add(new Planet("Jupiter", 1898.0, new Moon("Ganymede", "Galileo")));
            catalogue.add(new Planet("Earth", 5.97, new Moon("Moon", null)));   // discoverer unknown
            catalogue.add(new Planet("Mercury", 0.330, null));                      // no moon
            // Pluto is intentionally not in the catalogue
            return catalogue;
        }
    }

    private static final Catalogue catalogue = Catalogue.create();

    private static String discovererOf(String name) {
        Optional<Planet> planet = catalogue.getPlanet(name);
        if (planet.isPresent()) {
            Optional<Moon> moon = planet.get().getLargestMoon();
            if (moon.isPresent()) {
                Optional<String> discoverer = moon.get().getDiscoverer();
                if (discoverer.isPresent()) {
                    return discoverer.get();
                }
            }
        }
        return "unknown";
    }

    public static void main(String[] args) {
        for (String name : List.of("Jupiter", "Earth", "Mercury", "Pluto")) {
            System.out.printf("discovererOf('%s') -> %s%n", name, discovererOf(name));
        }
    }
}