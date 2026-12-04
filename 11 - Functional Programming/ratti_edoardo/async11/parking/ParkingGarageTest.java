package async11.parking;

import java.util.List;
import java.util.Optional;


public class ParkingGarageTest {
    private static class ParkingSpot {

        public enum Size {Small, Medium, Large}

        private String id;
        private boolean occupied;
        private Size size;

        public ParkingSpot(String id, Size size, boolean occupied) {
            this.id = id;
            this.size = size;
            this.occupied = occupied;
        }

        public String getId() {
            return id;
        }

        public Size getSize() {
            return size;
        }

        public boolean isOccupied() {
            return occupied;
        }

        public void setOccupied(boolean occupied) {
            this.occupied = occupied;
        }

        public void setSize(Size size) {
            this.size = size;
        }

        @Override
        public String toString() {
            return String.format("Spot[%s, %s, %s]", id, size, occupied ? "OCCUPIED" : "FREE");
        }
    }

    private static class ParkingGarage {

        private List<ParkingSpot> spots;

        public ParkingGarage(List<ParkingSpot> spots) {
            this.spots = spots;
        }

        public List<ParkingSpot> getSpots() {
            return spots;
        }

        public long totalFreeSpots() {
            long count = 0;
            for (ParkingSpot spot : spots) {
                if (!spot.isOccupied()) {
                    count++;
                }
            }
            return count;
        }

        public long freeSpotsBySize(ParkingSpot.Size size) {
            long count = 0;
            for (ParkingSpot spot : spots) {
                if (!spot.isOccupied() && spot.getSize() == size) {
                    count++;
                }
            }
            return count;
        }

        public Optional<String> firstFreeSpotId(ParkingSpot.Size desiredSize) {
            for (ParkingSpot spot : spots) {
                if (!spot.isOccupied() && spot.getSize() == desiredSize) {
                    return Optional.of(spot.getId());
                }
            }
            return Optional.empty();
        }

        public void occupySpot(String spotId) {
            for (ParkingSpot spot : spots) {
                if (spot.getId().equals(spotId)) {
                    spot.setOccupied(true);
                }
            }
        }

        public void freeSpot(String spotId) {
            for (ParkingSpot spot : spots) {
                if (spot.getId().equals(spotId)) {
                    spot.setOccupied(false);
                }
            }
        }

        @Override
        public String toString() {
            return spots.toString();
        }
    }

    public static void main(String[] args) {
        ParkingSpot s1 = new ParkingSpot("S-01", ParkingSpot.Size.Small, false);
        ParkingSpot s2 = new ParkingSpot("S-02", ParkingSpot.Size.Medium, false);
        ParkingSpot s3 = new ParkingSpot("S-03", ParkingSpot.Size.Large, true);
        ParkingSpot s4 = new ParkingSpot("S-04", ParkingSpot.Size.Large, false);

        ParkingGarage garage = new ParkingGarage(List.of(s1, s2, s3, s4));

        System.out.println("Initial: " + garage);
        System.out.println("Initial free spots: " + garage.totalFreeSpots());
        System.out.println("Free large spots: " + garage.freeSpotsBySize(ParkingSpot.Size.Large));

        // Find the first free medium and occupy it
        garage.firstFreeSpotId(ParkingSpot.Size.Medium)
                .ifPresentOrElse(garage::occupySpot, () -> System.out.println("Couldn't find a desired parking spot"));

        System.out.println("After occupying first free MEDIUM: " + garage);
        System.out.println("Free spots now: " + garage.totalFreeSpots());

        // Free a specific spot
        garage.freeSpot("S-03");
        System.out.println("After freeing S-03: " + garage);

        // Getting the internal list
        List<ParkingSpot> garageSpots = garage.getSpots();
        System.out.println("Garage spots: " + garageSpots);
    }
}