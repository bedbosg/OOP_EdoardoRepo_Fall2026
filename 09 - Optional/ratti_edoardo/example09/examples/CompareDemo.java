package example09.examples;

public class CompareDemo {
    static String searchArchive() {
        System.out.println("searching the archive");
        return "unknown";
    }

    public static void main(String[] args) {
        Moon ganymede = new Moon("Ganymede", "Galileo");

        String a = ganymede.getDiscoverer()
                .orElse(searchArchive());
        // prints: searching the archive

        String b = ganymede.getDiscoverer()
                .orElseGet(CompareDemo::searchArchive);
        // prints nothing
        System.out.println(a + " " + b); // Galileo Galileo
    }
}
