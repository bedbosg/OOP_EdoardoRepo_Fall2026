package assignment11.climbing;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ClimbingGym {

    private final String name;
    private final List<Route> routes;

    public ClimbingGym(String name, List<Route> routes) {
        this.name = name;
        this.routes = new ArrayList<>(routes);
    }

    public List<String> easyRoutes() {
        return routes.stream()
                .filter(r -> r.getGrade() >= 1 && r.getGrade() <= 3)
                .map(Route::getId)
                .toList();
    }

    public List<String> mediumRoutes() {
        return routes.stream()
                .filter(r -> r.getGrade() >= 4 && r.getGrade() <= 5)
                .map(Route::getId)
                .toList();
    }

    public List<String> hardRoutes() {
        return routes.stream()
                .filter(r -> r.getGrade() >= 6 && r.getGrade() <= 8)
                .map(Route::getId)
                .toList();
    }

    public List<String> climbers() {
        return routes.stream()
                .flatMap(r -> r.getAscents().stream())
                .distinct()
                .toList();
    }

    public Map<String, Integer> ascentsPerClimber() {
        Map<String, Integer> counts = new HashMap<>();
        routes.stream()
                .flatMap(r -> r.getAscents().stream())
                .forEach(name -> counts.merge(name, 1, Integer::sum));
        return counts;
    }

    // Routes are reset (removed and set again) after 6 weeks
    public List<String> routesToReset() {
        LocalDate limit = LocalDate.now().minusWeeks(6);
        return routes.stream()
                .filter(r -> r.getSetDate().isBefore(limit))
                .map(Route::getId)
                .toList();
    }

    public ClimbingGym logAscent(String routeId, String climber) {
        routes.stream()
                .filter(r -> r.getId().equals(routeId))
                .findFirst()
                .ifPresent(r -> r.getAscents().add(climber));
        return this;
    }

    private static final class Route {

        private final String id;
        private final int grade;
        private final String setter;
        private final LocalDate setDate;
        private final List<String> ascents;

        public Route(String id, int grade, String setter, LocalDate setDate, List<String> ascents) {
            this.id = id;
            this.grade = grade;
            this.setter = setter;
            this.setDate = setDate;
            this.ascents = new ArrayList<>(ascents);
        }

        public String getId() {
            return id;
        }

        public int getGrade() {
            return grade;
        }

        public LocalDate getSetDate() {
            return setDate;
        }

        public List<String> getAscents() {
            return ascents;
        }

        @Override
        public String toString() {
            return String.format("%-3s grade %d  set by %-6s on %s  ascents: %d", id, grade, setter, setDate, ascents.size());
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Climbing gym " + name + "\n");
        for (Route route : routes) {
            sb.append("  ").append(route).append('\n');
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        ClimbingGym cave = createGym();
        System.out.println(cave);

        System.out.println("Easy routes:         " + cave.easyRoutes());
        System.out.println("Medium routes:       " + cave.mediumRoutes());
        System.out.println("Hard routes:         " + cave.hardRoutes());
        System.out.println("Climbers:            " + cave.climbers());
        System.out.println("Ascents per climber: " + cave.ascentsPerClimber());
        System.out.println("Routes to reset:     " + cave.routesToReset());
        System.out.println();

        // Lea climbs R8: logging the ascent produces the gym after the session
        ClimbingGym afterSession = cave.logAscent("R8", "Lea");

        System.out.println("Ascents per climber before the session: " + cave.ascentsPerClimber());
        System.out.println("Ascents per climber after the session:  " + afterSession.ascentsPerClimber());
        System.out.println();

        System.out.println("Before the session: " + cave);
        System.out.println("After the session:  " + afterSession);
    }

    // DO NOT MODIFY the code below

    private static ClimbingGym createGym() {
        List<Route> routes = new ArrayList<>();
        routes.add(new Route("R1", 2, "Marco", LocalDate.of(2026, 9, 14), List.of("Lea", "Tom", "Giulia", "Nina", "Sara")));
        routes.add(new Route("R2", 3, "Marco", LocalDate.of(2026, 11, 2), List.of("Lea", "Tom", "Nina")));
        routes.add(new Route("R3", 4, "Sofia", LocalDate.of(2026, 10, 5), List.of("Lea", "Giulia", "Tom", "Sara")));
        routes.add(new Route("R4", 5, "Sofia", LocalDate.of(2026, 11, 16), List.of("Tom")));
        routes.add(new Route("R5", 5, "Marco", LocalDate.of(2026, 10, 19), List.of("Lea", "Nina")));
        routes.add(new Route("R6", 6, "Luca", LocalDate.of(2026, 9, 28), List.of("Tom", "Lea", "Giulia", "Nina")));
        routes.add(new Route("R7", 7, "Luca", LocalDate.of(2026, 11, 23), List.of("Giulia")));
        routes.add(new Route("R8", 8, "Sofia", LocalDate.of(2026, 11, 9), List.of()));
        return new ClimbingGym("Cave", routes);
    }
}