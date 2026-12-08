package assignment11.exercise01.train;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

enum WagonClass {
    FIRST, SECOND
}

class Wagon {
    private final String id;
    private final WagonClass wagonClass;
    private final int seats;
    private final boolean restaurant;
    private final List<Integer> reservedSeats;

    public Wagon(String id, WagonClass wagonClass, int seats, boolean restaurant, List<Integer> reservedSeats) {
        this.id = id;
        this.wagonClass = wagonClass;
        this.seats = seats;
        this.restaurant = restaurant;
        this.reservedSeats = List.copyOf(reservedSeats);
    }
    public List<Integer> occupySeat(int seatNumber){
        List<Integer> updated = new ArrayList<>(reservedSeats);
        if(!updated.contains(seatNumber) || seatNumber > seats){
            updated.add(seatNumber);
        }
        return updated;
    }
    public String getId() {
        return id;
    }

    public WagonClass getWagonClass() {
        return wagonClass;
    }

    public int getSeats() {
        return seats;
    }

    public boolean isRestaurant() {
        return restaurant;
    }
    public List<Integer> getReservedSeats() {
        return reservedSeats;
    }

    @Override
    public String toString() {
        return String.format("%-3s %s %3d seats %3d reserved%s",
                id, wagonClass == WagonClass.FIRST ? "1st" : "2nd",
                seats, reservedSeats.size(),
                restaurant ? "  restaurant" : "");
    }
}

class Train {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    private final String number;
    private final String destination;
    private final LocalDateTime departure;
    private final List<Wagon> wagons;

    public Train(String number, String destination, LocalDateTime departure, List<Wagon> wagons) {
        this.number = number;
        this.destination = destination;
        this.departure = departure;
        this.wagons = List.copyOf(wagons);
    }
    public int totalSeats(){
        return wagons.stream()
                .mapToInt(Wagon::getSeats)
                .sum();
    }
    public boolean hasRestaurant(){
        return wagons.stream()
                .anyMatch(Wagon::isRestaurant);

    }
    public Optional<Wagon> findWagonWithFreeSeats(WagonClass wagonClass, int freeSeats){
        return wagons.stream()
                .filter(wagon -> wagon.getWagonClass().equals(wagonClass))
                .filter(wagon -> wagon.getSeats() - wagon.getReservedSeats().size() >= freeSeats)
                .findFirst();
    }
    public Train clearReservations(){
        return new Train(number,destination, departure, wagons.stream()
                .map(wagon -> new Wagon(
                        wagon.getId(),
                        wagon.getWagonClass(),
                        wagon.getSeats(),
                        wagon.isRestaurant(),
                        List.of()))
                .toList());
    }
    public Train reserveSeat(String wagonId, int seatNumber){
        return new Train(number,destination, departure, wagons.stream()
                .map(wagon -> new Wagon(
                        wagon.getId(),
                        wagon.getWagonClass(),
                        wagon.getSeats(),
                        wagon.isRestaurant(),
                        wagon.getId().equals(wagonId)
                                ? wagon.occupySeat(seatNumber)
                                : wagon.getReservedSeats()
                    )
                )
                .toList());
    }
    public String getNumber() {
        return number;
    }

    public String getDestination() {
        return destination;
    }

    public LocalDateTime getDeparture() {
        return departure;
    }

    public List<Wagon> getWagons() {
        return wagons;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(number).append(" to ").append(destination)
                .append(", departure ").append(departure.format(FORMAT)).append('\n');
        for (Wagon wagon : wagons) {
            sb.append("  ").append(wagon).append('\n');
        }
        return sb.toString();
    }
}

public class TrainComposition {
    public static void main(String[] args) {
        Train ic708 = createIC708();
        Train ir2317 = createIR2317();

        System.out.println("=== Initial dataset ===\n");
        System.out.println(ic708);
        System.out.println(ir2317);
    }

    // DON'T MODIFIY - Dataset creation
    private static Train createIC708() {
        List<Wagon> wagons = new ArrayList<>();
        wagons.add(new Wagon("A1", WagonClass.FIRST, 48, false, new ArrayList<>(List.of(1, 2, 7, 8, 15))));
        wagons.add(new Wagon("A2", WagonClass.FIRST, 48, false, new ArrayList<>(List.of(3, 4, 22))));
        wagons.add(new Wagon("WR", WagonClass.SECOND, 0, true, new ArrayList<>()));
        wagons.add(new Wagon("B1", WagonClass.SECOND, 80, false, new ArrayList<>(List.of(10, 11, 12, 30, 31, 55))));
        wagons.add(new Wagon("B2", WagonClass.SECOND, 80, false, new ArrayList<>(List.of(1, 2, 3, 4))));
        wagons.add(new Wagon("B3", WagonClass.SECOND, 64, false, new ArrayList<>()));
        return new Train("IC 708", "Brig", LocalDateTime.of(2026, 12, 14, 7, 2), wagons);
    }

    private static Train createIR2317() {
        List<Wagon> wagons = new ArrayList<>();
        wagons.add(new Wagon("A1", WagonClass.FIRST, 56, false, new ArrayList<>(List.of(3, 4, 17))));
        wagons.add(new Wagon("B1", WagonClass.SECOND, 96, false, new ArrayList<>(List.of(10, 11, 12, 40))));
        wagons.add(new Wagon("B2", WagonClass.SECOND, 96, false, new ArrayList<>()));
        wagons.add(new Wagon("B3", WagonClass.SECOND, 72, false, new ArrayList<>(List.of(5))));
        return new Train("IR 2317", "Luzern", LocalDateTime.of(2026, 12, 14, 7, 35), wagons);
    }
}
