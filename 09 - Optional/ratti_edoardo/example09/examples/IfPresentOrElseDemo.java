package example09.examples;

public class IfPresentOrElseDemo {
    public static void main(String[] args) {
        Catalogue catalogue = Catalogue.create();
        catalogue.getPlanet("Jupiter").ifPresentOrElse(
                p -> System.out.println(p.getName()),
                () -> System.out.println("no such planet"));
        // Jupiter
        catalogue.getPlanet("Pluto").ifPresentOrElse(
                p -> System.out.println(p.getName()),
                () -> System.out.println("no such planet"));
        // no such planet
    }
}
