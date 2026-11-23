package example09.examples;

public class OrElseDemo {
    public static void main(String[] args) {
        Moon ganymede = new Moon("Ganymede", "Galileo");
        Moon ourMoon = new Moon("Moon", null);

        String a = ganymede.getDiscoverer()
                .orElse("unknown");
        System.out.println(a); // Galileo

        String b = ourMoon.getDiscoverer()
                .orElse("unknown");
        System.out.println(b); // unknown

        // does not compile: 42 is not a String
        // ganymede.getDiscoverer().orElse(42);
    }
}

