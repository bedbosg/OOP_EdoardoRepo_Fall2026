package example11.examples;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class LoopAndPipelineExample {
    private static class Planet {
        private final String name;
        private final double mass;

        public Planet(String name, double mass) {
            this.name = name;
            this.mass = mass;
        }

        public String getName() {
            return name;
        }

        public double getMass() {
            return mass;
        }
    }

    public static void main(String[] args) {
        List<Planet> planets = List.of(
                new Planet("Earth", 5.97),
                new Planet("Neptune", 102.4),
                new Planet("Jupiter", 1898.2),
                new Planet("Uranus", 86.8),
                new Planet("Saturn", 568.3)
        );
        // Imperative
        List<Planet> heavy = new ArrayList<>();
        for (Planet p : planets) {
            if (p.getMass() > 100) {
                heavy.add(p);
            }
        }
        heavy.sort(Comparator.comparing(Planet::getMass).reversed());

        List<String> names = new ArrayList<>();
        for (Planet p : heavy) {
            names.add(p.getName());
        }
        // prints [Jupiter, Saturn, Neptune]
        System.out.println(names);


        // Declarative
        List<String> namesV2 = planets.stream()
                .filter(p -> p.getMass() > 100)
                .sorted(Comparator.comparing(Planet::getMass)
                        .reversed())
                .map(Planet::getName)
                .toList();
        // prints [Jupiter, Saturn, Neptune]
        System.out.println(namesV2);
    }
}
