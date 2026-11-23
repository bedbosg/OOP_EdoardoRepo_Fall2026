package example09.examples;

public class OrElseNullDemo {
    public static void main(String[] args) {
        Moon ourMoon = new Moon("Moon", null);

        // back to a possible null
        String d = ourMoon.getDiscoverer().orElse(null);

        // the problem has returned
        System.out.println(d.length());
        // NullPointerException
    }
}
