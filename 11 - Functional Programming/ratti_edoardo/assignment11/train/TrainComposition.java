package assignment11.train;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

enum WagonClass {
    FIRST, SECOND
}

class Wagon {
    private String id;
    private WagonClass wagonClass;
    private int seats;
    private boolean restaurant;
    private List<Integer> reservedSeats;

    public Wagon(String id, WagonClass wagonClass, int seats, boolean restaurant, List<Integer> reservedSeats) {
        this.id = id;
        this.wagonClass = wagonClass;
        this.seats = seats;
        this.restaurant = restaurant;
        this.reservedSeats = reservedSeats;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public WagonClass getWagonClass() {
        return wagonClass;
    }

    public void setWagonClass(WagonClass wagonClass) {
        this.wagonClass = wagonClass;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public boolean isRestaurant() {
        return restaurant;
    }

    public void setRestaurant(boolean restaurant) {
        this.restaurant = restaurant;
    }

    public List<Integer> getReservedSeats() {
        return reservedSeats;
    }

    public void setReservedSeats(List<Integer> reservedSeats) {
        this.reservedSeats = reservedSeats;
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

    private String number;
    private String destination;
    private LocalDateTime departure;
    private List<Wagon> wagons;

    public Train(String number, String destination, LocalDateTime departure, List<Wagon> wagons) {
        this.number = number;
        this.destination = destination;
        this.departure = departure;
        this.wagons = wagons;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public LocalDateTime getDeparture() {
        return departure;
    }

    public void setDeparture(LocalDateTime departure) {
        this.departure = departure;
    }

    public List<Wagon> getWagons() {
        return wagons;
    }

    public void setWagons(List<Wagon> wagons) {
        this.wagons = wagons;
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
