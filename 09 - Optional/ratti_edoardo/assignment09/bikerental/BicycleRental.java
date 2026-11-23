package assignment09.bikerental;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BicycleRental {
    private static class Rental {
        private final int id;
        private final String bike;
        private final LocalDateTime start;
        private final LocalDateTime end;

        public Rental(int id, String bike, LocalDateTime start, LocalDateTime end) {
            this.id = id;
            this.bike = bike;
            this.start = start;
            this.end = end;
        }

        public int getId() {
            return id;
        }

        public String getBike() {
            return bike;
        }

        public LocalDateTime getStart() {
            return start;
        }

        LocalDateTime getEnd() {
            return end;
        }

        Duration getDuration() {
            if (end == null) {
                return null;
            }
            return Duration.between(start, end);
        }

        Integer getFee() {
            Duration duration = getDuration();
            if (duration == null) {
                return null;
            }
            return feeFor(duration);
        }

        boolean lastedAtLeast(long minutes) {
            Duration duration = getDuration();
            if (duration != null) {
                return duration.toMinutes() >= minutes;
            }
            return false;
        }

        int chargeUntil(LocalDateTime time) {
            return feeFor(Duration.between(start, time));
        }

        // CHF 2 for every started half hour
        private static int feeFor(Duration duration) {
            long halfHours = (duration.toMinutes() + 29) / 30;
            return Math.toIntExact(halfHours * 2);
        }

        @Override
        public String toString() {
            return id + " " + bike;
        }
    }

    private static final List<Rental> rentals = List.of(
            new Rental(101, "Bike-A",
                    LocalDateTime.of(2026, 11, 10, 9, 0),
                    LocalDateTime.of(2026, 11, 10, 10, 20)),
            new Rental(102, "Bike-B",
                    LocalDateTime.of(2026, 11, 10, 10, 0),
                    LocalDateTime.of(2026, 11, 10, 10, 25)),
            new Rental(103, "Bike-C",
                    LocalDateTime.of(2026, 11, 10, 11, 0),
                    null),
            new Rental(104, "Bike-A",
                    LocalDateTime.of(2026, 11, 10, 10, 40),
                    LocalDateTime.of(2026, 11, 10, 11, 50)),
            new Rental(105, "Bike-D",
                    LocalDateTime.of(2026, 11, 10, 11, 30),
                    null),
            new Rental(106, "Bike-B",
                    LocalDateTime.of(2026, 11, 10, 11, 0),
                    LocalDateTime.of(2026, 11, 10, 11, 45))
    );

    private static Rental findRental(int id) {
        for (Rental rental : rentals) {
            if (rental.getId() == id) {
                return rental;
            }
        }
        return null;
    }

    private static Integer calculateFee(int id) {
        Rental rental = findRental(id);
        if (rental != null) {
            return rental.getFee();
        }
        return null;
    }

    private static int getCurrentCharge(int id, LocalDateTime now) {
        Rental rental = findRental(id);
        if (rental == null) {
            throw new IllegalArgumentException("Unknown rental: " + id);
        }

        Integer fee = rental.getFee();
        if (fee != null) {
            return fee;
        }
        return rental.chargeUntil(now);
    }

    private static void printSummary(int id) {
        Integer fee = calculateFee(id);
        if (fee != null) {
            System.out.printf("Rental %d: CHF %d%n", id, fee);
        } else {
            System.out.printf("Rental %d: not completed%n", id);
        }
    }

    private static List<String> bikesInUse() {
        List<String> bikes = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getEnd() == null) {
                bikes.add(rental.getBike());
            }
        }
        return bikes;
    }

    private static List<Rental> findLongRentals(long minimumMinutes) {
        List<Rental> result = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.lastedAtLeast(minimumMinutes)) {
                result.add(rental);
            }
        }
        return result;
    }

    private static List<Integer> completedFees() {
        List<Integer> fees = new ArrayList<>();
        for (Rental rental : rentals) {
            Integer fee = rental.getFee();
            if (fee != null) {
                fees.add(fee);
            }
        }
        return fees;
    }

    private static int collectedRevenue() {
        int total = 0;
        for (Rental rental : rentals) {
            Integer fee = rental.getFee();
            if (fee != null) {
                total += fee;
            }
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println("Rental fees:");
        System.out.println(calculateFee(101));
        System.out.println(calculateFee(103));

        System.out.println("\nCurrent charge:");
        LocalDateTime now = LocalDateTime.of(2026, 11, 10, 12, 0);
        System.out.println(getCurrentCharge(101, now));
        System.out.println(getCurrentCharge(103, now));

        System.out.println("\nRental summaries:");
        printSummary(101);
        printSummary(103);

        System.out.println("\nBikes in use:");
        System.out.println(bikesInUse());

        System.out.println("\nLong rentals (at least 60 minutes):");
        System.out.println(findLongRentals(60));

        System.out.println("\nFees of completed rentals:");
        System.out.println(completedFees());

        System.out.println("\nCollected revenue:");
        System.out.printf("CHF %d%n", collectedRevenue());
    }
}