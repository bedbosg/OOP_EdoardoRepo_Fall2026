package example09.examples;

public class OrElseGetDemo {
    static String searchArchive() {
        System.out.println("searching the archive");
        return "not recorded";
    }

    public static void main(String[] args) {
        Moon ourMoon = new Moon("Moon", null);

        // the Supplier runs only if no value is present
        String a = ourMoon.getDiscoverer()
                .orElseGet(() -> "not recorded");
        System.out.println(a); // not recorded

        // a method reference is also a Supplier
        String b = ourMoon.getDiscoverer()
                .orElseGet(OrElseGetDemo::searchArchive);
        System.out.println(b);
        // searching the archive, then: not recorded
    }
}
