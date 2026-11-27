package assignment10.eventstream;

import java.util.List;
import java.util.stream.Stream;

public class EventStreams {

    record Event(String type, int value) {
    }

    private static final List<Event> PATTERN = List.of(
            new Event("DATA", 3),
            new Event("DATA", 12),
            new Event("START", 0),
            new Event("DATA", 8),
            new Event("DATA", 13),
            new Event("DATA", 5),
            new Event("DATA", 21),
            new Event("STOP", 0),
            new Event("DATA", 30),
            new Event("DATA", 4),
            new Event("START", 0),
            new Event("DATA", 7),
            new Event("DATA", 22),
            new Event("DATA", 11),
            new Event("DATA", 25),
            new Event("STOP", 0)
    );

    private static Stream<Event> events() {
        return Stream.iterate(0, i -> (i + 1) % PATTERN.size())
                .map(PATTERN::get);
    }

    public static void main(String[] args) {
        // TODO Implement the queries here
        // events()...
    }
}
