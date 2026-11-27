package example10;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class CountMinMaxExample {
    public static void main(String[] args) {
        SolarSystem solarSystem = new SolarSystem();
        final List<Planet> planets = solarSystem.getPlanets();

        // count: a reduction to a long
        long n = planets.stream().count();
        System.out.println("count    : " + n);

        // min and max return Optional<T>
        Optional<Planet> smallest = planets.stream()
                .min(Comparator.comparing(Planet::getMass));

        // unwrapping is the caller's responsibility
        System.out.print("smallest : ");
        smallest.ifPresent(System.out::println);

        // on an empty stream there is no minimum: the Optional is empty
        Optional<Planet> none = Stream.<Planet>empty()
                .min(Comparator.comparing(Planet::getMass));
        System.out.println("empty    : " + none);

        // chaining comparators
        Optional<Planet> pick = planets.stream()
                .max(Comparator.comparing(Planet::getMass)
                        .thenComparing(Planet::getName));
        System.out.println("largest  : " + pick.orElseThrow());
    }
}

enum AtmosphereType {NONE, CARBON_DIOXIDE, NITROGEN_OXYGEN, HYDROGEN_HELIUM, HYDROGEN_HELIUM_METHANE}

class Satellite {
    private final String name;

    Satellite(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }
}

class Planet {
    private final String name;
    private final double mass;          // in 10^24 kg
    private final boolean gasGiant;
    private final boolean rings;
    private final AtmosphereType atmosphereType;
    private final List<Satellite> satellites;

    Planet(String name, double mass, boolean gasGiant, boolean rings, AtmosphereType atmosphereType,
           String... satelliteNames) {
        this.name = name;
        this.mass = mass;
        this.gasGiant = gasGiant;
        this.rings = rings;
        this.atmosphereType = atmosphereType;
        this.satellites = Stream.of(satelliteNames).map(Satellite::new).toList();
    }

    String getName() {
        return name;
    }

    double getMass() {
        return mass;
    }

    boolean isGasGiant() {
        return gasGiant;
    }

    boolean hasRings() {
        return rings;
    }

    AtmosphereType getAtmosphereType() {
        return atmosphereType;
    }

    List<Satellite> getSatellites() {
        return satellites;
    }

    @Override
    public String toString() {
        return name + " (" + mass + " x 10^24 kg)";
    }
}

class SolarSystem {
    // only the largest moons, to keep the output readable
    private final List<Planet> planets = List.of(
            new Planet("Mercury", 0.330, false, false, AtmosphereType.NONE),
            new Planet("Venus", 4.87, false, false, AtmosphereType.CARBON_DIOXIDE),
            new Planet("Earth", 5.97, false, false, AtmosphereType.NITROGEN_OXYGEN, "Moon"),
            new Planet("Mars", 0.642, false, false, AtmosphereType.CARBON_DIOXIDE, "Phobos", "Deimos"),
            new Planet("Jupiter", 1898, true, true, AtmosphereType.HYDROGEN_HELIUM,
                    "Io", "Europa", "Ganymede", "Callisto"),
            new Planet("Saturn", 568, true, true, AtmosphereType.HYDROGEN_HELIUM, "Titan", "Enceladus"),
            new Planet("Uranus", 86.8, false, true, AtmosphereType.HYDROGEN_HELIUM_METHANE,
                    "Titania", "Oberon"),
            new Planet("Neptune", 102, false, true, AtmosphereType.HYDROGEN_HELIUM_METHANE, "Triton"));

    List<Planet> getPlanets() {
        return planets;
    }
}