package example09.examples;

public class FilterDemo {
    public static void main(String[] args) {
        Catalogue catalogue = Catalogue.create();
        catalogue.getPlanet("Earth")
                .filter(p -> p.getMass() > 100)
                .ifPresent(p ->
                        System.out.println(p.getName()));
        // nothing: Earth fails the test

        catalogue.getPlanet("Jupiter")
                .filter(p -> p.getMass() > 100)
                .ifPresent(p ->
                        System.out.println(p.getName()));
        // Jupiter
    }
}
