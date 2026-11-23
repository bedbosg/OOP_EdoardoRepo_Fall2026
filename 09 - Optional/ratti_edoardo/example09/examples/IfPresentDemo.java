package example09.examples;

public class IfPresentDemo {
    public static void main(String[] args) {
        Moon ganymede = new Moon("Ganymede", "Galileo");
        Moon ourMoon = new Moon("Moon", null);
        ganymede.getDiscoverer()
                .ifPresent(System.out::println); // Galileo

        ourMoon.getDiscoverer()
                .ifPresent(System.out::println); // nothing
    }
}
