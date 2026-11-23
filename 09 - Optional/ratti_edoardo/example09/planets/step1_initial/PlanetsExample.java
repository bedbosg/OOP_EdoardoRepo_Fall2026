package example09.planets.step1_initial;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

        String getDiscoverer() {
            return discoverer;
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

        Moon getLargestMoon() {
            return largestMoon;
        }
    }

    private static class Catalogue {
        private final Map<String, Planet> planets = new HashMap<>();

        void add(Planet planet) {
            planets.put(planet.getName(), planet);
        }

        Planet getPlanet(String name) {
            return planets.get(name);      // null if not catalogued
        }

        public static Catalogue create() {
            final Catalogue catalogue = new Catalogue();
            catalogue.add(new Planet("Jupiter", 1898.0, new Moon("Ganymede", "Galileo")));
            catalogue.add(new Planet("Earth", 5.97, new Moon("Moon", null)));   // discoverer unknown
            catalogue.add(new Planet("Mercury", 0.330, null));                  // no moon
            // Pluto is intentionally not in the catalogue
            return catalogue;
        }
    }

    private static final Catalogue catalogue = Catalogue.create();

    private static String discovererOf(String name) {
        Planet planet = catalogue.getPlanet(name);
        if (planet != null) {
            Moon moon = planet.getLargestMoon();
            if (moon != null) {
                String discoverer = moon.getDiscoverer();
                if (discoverer != null) {
                    return discoverer;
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