package classroom09.trainstation;

import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public class TrainStation {
    private static class DepartureInformation {
        private final LocalTime time;
        private final String train;
        private final String destination;
        private final String platform;
        private final Integer delayMinutes;

        DepartureInformation(LocalTime time, String train, String destination, String platform, Integer delayMinutes) {
            this.time = time;
            this.train = train;
            this.destination = destination;
            this.platform = platform;
            this.delayMinutes = delayMinutes;
        }

        public String getTrain() {
            return train;
        }

        public String getDestination() {
            return destination;
        }

        public Optional<String> getPlatform() {
            return Optional.ofNullable(platform);
        }

        public Integer getDelayMinutes() {
            return delayMinutes;
        }

        @Override
        public String toString() {
            return time + " " + train + " to " + destination;
        }
    }

    private final List<DepartureInformation> departures = List.of(
            new DepartureInformation(LocalTime.of(17, 2), "IC 21", "Basel SBB", "3", 3),
            new DepartureInformation(LocalTime.of(17, 10), "EC 15", "Milano Centrale", null, 12),
            new DepartureInformation(LocalTime.of(17, 15), "S 10", "Bellinzona", "2", 0),
            new DepartureInformation(LocalTime.of(17, 20), "S 50", "Mendrisio", "4", null)
    );

    // region Part A
    private Optional<DepartureInformation> getNextDepartureTo(String destination) {
        return departures.stream().filter(departure -> departure.getDestination().equals(destination)).findFirst();
    }
    private String platformFor(String destination) {
        return getNextDepartureTo(destination).
                flatMap(DepartureInformation::getPlatform)
                .orElse("-");
    }
    // endregion

    // region Part B

    private Optional<DepartureInformation> findDepartureByTrain(String train) {
        return departures.stream().filter(departureInformation -> departureInformation.getTrain().equals(train)).findFirst();
    }

    private String delayOfTrain(String train) {
        return findDepartureByTrain(train).map(DepartureInformation::getDelayMinutes).map(delay -> "+" + delay + " min").orElse("no information");
    }
    // endregion

    private void simulate() {
        // region Part A
        // Departure board with platforms
        System.out.println("Departure board:");
        for (DepartureInformation departure : departures) {
            Optional<String> optionalPlatform = departure.getPlatform();
            String platformText = optionalPlatform.map(platform->"platform " + platform).orElse("platform not yet assigned");
            System.out.println(departure + ", " + platformText);
        }

        // Next departures
        System.out.println("\nNext departures:");
        for (String destination : List.of("Bellinzona", "Chiasso", "Basel SBB")) {
            Optional<DepartureInformation> optionalNext = getNextDepartureTo(destination);
            if (optionalNext.isPresent()) {
                System.out.println(destination + ": " + optionalNext);
            } else {
                System.out.println(destination + ": no direct train");
            }
        }

        // Platform lookup, see platformFor()
        System.out.println("\nPlatform lookup:");
        for (String destination : List.of("Basel SBB", "Milano Centrale", "Chiasso")) {
            System.out.println(destination + ": " + platformFor(destination));
        }
        // endregion

        // region Part B
        // Delay announcements, only for delays above 5 minutes
        System.out.println("\nDelay announcements:");
        for (DepartureInformation departure : departures) {
            Integer delay = departure.getDelayMinutes();
            if (delay != null && delay > 5) {
                System.out.println("Attention: " + departure.getTrain() + " is delayed by " + delay + " minutes");
            }
        }

        // Delay column
        System.out.println("\nDelay column:");
        for (DepartureInformation departure : departures) {
            Integer delay = departure.getDelayMinutes();
            String delayText;
            if (delay != null) {
                delayText = "+" + delay + " min";
            } else {
                delayText = "no live data";
            }
            System.out.println(departure.getTrain() + ": " + delayText);
        }

        // Train search
        System.out.println("\nTrain search:");
        for (String train : List.of("IC 21", "S 50", "IR 99")) {
            Optional<DepartureInformation> departure = findDepartureByTrain(train);
            if (departure.isPresent()) {
                System.out.println(train + ": " + departure);
            } else {
                System.out.println(train + ": does not leave from this station");
            }
        }

        // Delay lookup, see delayOfTrain()
        System.out.println("\nDelay lookup:");
        for (String train : List.of("IC 21", "S 50", "IR 99")) {
            System.out.println(train + ": " + delayOfTrain(train));
        }
        // endregion
    }

    public static void main(String[] args) {
        new TrainStation().simulate();
    }
}