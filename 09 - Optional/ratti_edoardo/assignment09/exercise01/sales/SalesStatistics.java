package assignment09.exercise01.sales;

import java.util.List;

public class SalesStatistics {
    record Employee(String name, String department, int sales) {
    }

    private static void reportAverageSales(List<Employee> employees, String department) {
        employees.stream().filter(employee -> employee.department().equals(department))
                .mapToInt(Employee::sales)
                .average()
                .ifPresentOrElse(
                        average -> System.out.printf("'%s' department registered %.2f sales in average%n", department, average),
                        () -> System.out.printf("'%s' department didn't register any sales%n", department));
    }

    private static void reportHighestSale(List<Employee> employees, String department) {
        employees.stream()
                .filter(employee -> employee.department().equals(department))
                .mapToInt(Employee::sales)
                .max()
                .ifPresentOrElse(
                        highest -> System.out.printf("Highest sale in '%s': %d%n", department, highest),
                        () -> System.out.printf("No sales found in '%s'%n", department));
    }

    private static void reportLowestSale(List<Employee> employees, String department) {
        employees.stream()
                .filter(employee -> employee.department().equals(department))
                .mapToInt(Employee::sales).min()
                .ifPresentOrElse(
                        lowest -> System.out.printf("Lowest sale in '%s': %d%n", department, lowest),
                        () -> System.out.printf("No sales found in '%s'%n", department));

    }

    private static void reportAverageLargeSales(List<Employee> employees, String department, int threshold) {
        employees.stream()
                .filter(employee -> employee.department().equals(department))
                .filter(employee -> employee.sales() > threshold)
                .mapToInt(Employee::sales)
                .average()
                .ifPresentOrElse(
                        average -> System.out.printf("Average large sale in '%s': %.2f%n", department, average),
                        () -> System.out.printf("No sales above %d in '%s'%n", threshold, department)
                );
    }

    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee("Alice", "IT", 1200),
                new Employee("Bob", "Sales", 2000),
                new Employee("Carol", "Sales", 3000),
                new Employee("David", "HR", 1500),
                new Employee("Eve", "IT", 800),
                new Employee("Frank", "HR", 2200)
        );

        reportAverageSales(employees, "IT");
        reportAverageSales(employees, "Sales");
        reportAverageSales(employees, "Marketing");

        reportHighestSale(employees, "Sales");
        reportHighestSale(employees, "Marketing");

        reportLowestSale(employees, "HR");
        reportLowestSale(employees, "Marketing");

        reportAverageLargeSales(employees, "Sales", 2500);
        reportAverageLargeSales(employees, "IT", 2000);
    }
}
