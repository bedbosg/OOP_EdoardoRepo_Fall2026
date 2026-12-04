package example11.examples;

import java.util.ArrayList;
import java.util.List;

// shallowly immutable
record Moons(String planet, List<String> names) {
}

record SafeMoons(String planet, List<String> names) {
    SafeMoons {
        names = List.copyOf(names);
    }
}

public class Records {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("Io");

        Moons moons = new Moons("Jupiter", list);
        SafeMoons safe = new SafeMoons("Jupiter", list);
        list.add("Europa");

        System.out.println(moons.names());   // [Io, Europa]
        System.out.println(safe.names());    // [Io]
    }
}
