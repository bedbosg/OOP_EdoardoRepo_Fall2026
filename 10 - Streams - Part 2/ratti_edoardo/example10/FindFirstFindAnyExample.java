package example10;

import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

public class FindFirstFindAnyExample {
    public static void main(String[] args) {
        EmployeeRepository repository = new EmployeeRepository();

        Integer[] ids = {4, 9, 2, 3, 1};   // 9 does not exist

        // terminal, short-circuiting, returns Optional<T>
        Optional<Employee> found = Stream.of(ids)
                .map(repository::findById)
                .filter(Objects::nonNull)
                .filter(e -> e.getSalary() > 100000)
                .findFirst();

        // handle the absence explicitly
        found.ifPresentOrElse(
                e -> System.out.println(e.getName()),
                () -> System.out.println("none found")
        );

        // same query with a threshold nobody reaches: every id is looked up
        System.out.println();
        Stream.of(ids)
                .map(repository::findById)
                .filter(Objects::nonNull)
                .filter(e -> e.getSalary() > 500000)
                .findFirst()
                .ifPresentOrElse(
                        e -> System.out.println(e.getName()),
                        () -> System.out.println("none found")
                );
    }
}

class Employee {
    private final int id;
    private final String name;
    private final int salary;

    Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    int getId() {
        return id;
    }

    String getName() {
        return name;
    }

    int getSalary() {
        return salary;
    }
}

class EmployeeRepository {
    private final Map<Integer, Employee> employees = Map.of(
            1, new Employee(1, "Ada", 120000),
            2, new Employee(2, "Alan", 135000),
            3, new Employee(3, "Grace", 95000),
            4, new Employee(4, "Linus", 80000));

    // returns null when the id is unknown, like many legacy lookups
    Employee findById(int id) {
        System.out.println("  lookup " + id);
        return employees.get(id);
    }
}