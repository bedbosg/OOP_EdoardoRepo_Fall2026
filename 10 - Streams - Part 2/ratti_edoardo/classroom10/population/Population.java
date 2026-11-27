package classroom10.population;

import java.util.*;
import java.util.stream.Collectors;

public class Population {

    private static class Person {
        private long id;
        private String name;
        private int age;
        private String city;
        private List<String> hobbies;

        public Person(long id, String name, int age, String city, List<String> hobbies) {
            this.id = id;
            this.name = name;
            this.age = age;
            this.city = city;
            this.hobbies = hobbies;
        }

        public long getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        public String getCity() {
            return city;
        }

        public List<String> getHobbies() {
            return hobbies;
        }

        @Override
        public String toString() {
            return "Person{id='" + id + "', name='" + name + "', age=" + age + ", city='" + city + '\'' + ", hobbies=" + hobbies + '}';
        }
    }

    public static void main(String[] args) {
        final List<Person> people = List.of(
                new Person(1, "John", 16, "New York", List.of("Reading", "Swimming")),
                new Person(2, "Jane", 30, "Los Angeles", List.of("Cooking", "Cycling")),
                new Person(3, "Tom", 40, "New York", List.of("Swimming", "Running")),
                new Person(4, "Emily", 35, "Chicago", List.of("Reading", "Running")),
                new Person(5, "David", 50, "New York", List.of("Cooking", "Chess")),
                new Person(6, "Alice", 25, "Los Angeles", List.of("Cycling", "Painting")),
                new Person(7, "Bob", 40, "Chicago", List.of("Running", "Swimming"))
        );

        // region Part A

        // Get a list of unique hobbies
        List<String> hobbies1 = people.stream()
                //.map(person -> person.getHobbies().stream())
                .map(Person::getHobbies)
                .flatMap(List::stream)
                .distinct()
                .peek(System.out::println)
                .toList();
        List<String> hobbies = new ArrayList<>();
        for (Person person : people) {
            for (String hobby : person.getHobbies()) {
                if (!hobbies.contains(hobby)) {
                    hobbies.add(hobby);
                }
            }
        }
        System.out.println("\nHobbies: " + hobbies);
        int totalAgeStream = people.stream().mapToInt(Person::getAge).sum();
        // Total age
        int totalAge = 0;
        for (Person person : people) {
            totalAge += person.getAge();
        }
        System.out.println("\nTotal ages: " + totalAge);
        System.out.println("\nTotal ages: " + totalAgeStream);

        // People by city
        people.stream()
                .collect(Collectors.groupingBy(Person::getCity))
                .forEach((city, person) -> System.out.println(city + ": " + person));
        System.out.println();
        Map<String, List<Person>> peopleByCity = new HashMap<>();
        for (Person person : people) {
            final String city = person.getCity();
            if (!peopleByCity.containsKey(city)) {
                peopleByCity.put(city, new ArrayList<>());
            }
            peopleByCity.get(city).add(person);
        }

        peopleByCity.forEach((city, persons) -> {
            System.out.println(city + ": " + persons);
        });

        // Get the Oldest person's age in city or -1

        final String city = "Chicago"; // TODO change to Chicago // Was Miami
        int oldestAgeInCityStream =  people.stream()
                .filter(person -> city.equalsIgnoreCase(person.getCity()))
                .mapToInt(Person::getAge)
                .max()
                .orElse(-1);

        int oldestAgeInCity = -1;   // default if no match found
        for (Person person : people) {
            if (city.equalsIgnoreCase(person.getCity())) {
                if (person.getAge() > oldestAgeInCity) {
                    oldestAgeInCity = person.getAge();
                }
            }
        }
        System.out.println("\nOldest person's age in " + city + ": " + oldestAgeInCity);
        System.out.println("\nOldest person's age in " + city + ": " + oldestAgeInCityStream);

        // endregion

        // region Part B

        // First chess player
        System.out.println("\nFirst chess Player");
        Person chessPlayer = null;
        for (Person person : people) {
            if (person.getHobbies().contains("Chess")) {
                chessPlayer = person;
                break;
            }
        }
        if (chessPlayer != null) {
            System.out.println("Found chess player: " + chessPlayer.getName());
        } else {
            System.out.println("No chess players found");
        }
        people.stream()
                .filter(person -> person.getHobbies().contains("Chess"))
                .findFirst()
                .ifPresentOrElse(
                        chess -> System.out.println("Found chess player: " + chess.getName()),
                        () -> System.out.println("No chess players found"));


        // Number of people older than 30
        long olderThan30 = 0;
        for (Person person : people) {
            if (person.getAge() > 30) {
                olderThan30++;
            }
        }
        System.out.println("\nNumber of people older than 30: " +
                people.stream()
                    .filter(person -> person.getAge() > 30)
                            .count());
        System.out.println("\nNumber of people older than 30: " + olderThan30);

        // Print people, ordered from the youngest to the oldest, and alphabetically
        System.out.println("\nPeople, ordered from the youngest to the oldest, and alphabetically");
        List<Person> sortedPeople = new ArrayList<>(people);
        sortedPeople.sort(Comparator.comparing(Person::getAge)
                .thenComparing(Person::getName));
        for (Person person : sortedPeople) {
            System.out.println(person);
        }
        System.out.println();
        people.stream()
                .sorted(Comparator.comparing(Person::getAge)
                .thenComparing(Person::getName))
                .forEach(System.out::println);

        // Print 2nd and 3rd youngest person
        System.out.println("\n2nd and 3rd youngest person");
        List<Person> sortedPeople2 = new ArrayList<>(people);
        sortedPeople2.sort(Comparator.comparing(Person::getAge));
        int count = 0;
        for (Person person : sortedPeople2) {
            if (count >= 2 && count < 4) {
                System.out.println(person);
            }
            count++;
        }
        people.stream()
                .sorted(Comparator.comparing(Person::getAge)
                .thenComparing(Person::getName))
                .skip(2)
                .limit(2)
                .forEach(System.out::println);

        // Check no minors
        boolean noMinor = true;
        for (Person person : people) {
            if (person.getAge() < 18) {
                noMinor = false;
                break;
            }
        }
        System.out.println("\nNo minors? " + noMinor);
        System.out.println("\nNo minors? " + people.stream()
                .map(Person::getAge).noneMatch(age -> age < 18));
        // endregion
    }
}

