package example09.examples;

public class ChosenExceptionDemo {
    public static void main(String[] args) {
        Catalogue catalogue = Catalogue.create();
        String name = "Pluto";
        // a constructor reference is a Supplier
        Planet p = catalogue.getPlanet(name)
                .orElseThrow(IllegalArgumentException::new);
        // a lambda can add a message
        Planet q = catalogue.getPlanet(name)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "no such planet: " + name));
    }
}

