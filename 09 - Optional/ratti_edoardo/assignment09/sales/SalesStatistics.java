package assignment09.sales;

import java.util.List;

public class SalesStatistics {
    record Employee(String name, String department, int sales) {
    }

    private static void reportAverageSales(List<Employee> employees, String department) {
        int total = 0;
        int count = 0;

        for (Employee e : employees) {
            if (e.department().equals(department)) {
                total += e.sales();
                count++;
            }
        }

        if (count == 0) {
            System.out.printf("'%s' department didn't register any sales%n", department);
        } else {
            double average = (double) total / count;
            System.out.printf("'%s' department registered %.2f sales in average%n", department, average);
        }
    }

    private static void reportHighestSale(List<Employee> employees, String department) {
        int highest = 0;
        boolean found = false;

        for (Employee e : employees) {
            if (e.department().equals(department)) {
                if (!found || e.sales() > highest) {
                    highest = e.sales();
                    found = true;
                }
            }
        }

        if (found) {
            System.out.printf("Highest sale in '%s': %d%n", department, highest);
        } else {
            System.out.printf("No sales found in '%s'%n", department);
        }
    }

    private static void reportLowestSale(List<Employee> employees, String department) {
        int lowest = 0;
        boolean found = false;

        for (Employee e : employees) {
            if (e.department().equals(department)) {
                if (!found || e.sales() < lowest) {
                    lowest = e.sales();
                    found = true;
                }
            }
        }

        if (found) {
            System.out.printf("Lowest sale in '%s': %d%n", department, lowest);
        } else {
            System.out.printf("No sales found in '%s'%n", department);
        }
    }

    private static void reportAverageLargeSales(List<Employee> employees, String department, int threshold) {
        int total = 0;
        int count = 0;

        for (Employee e : employees) {
            if (e.department().equals(department) && e.sales() > threshold) {
                total += e.sales();
                count++;
            }
        }

        if (count == 0) {
            System.out.printf("No sales above %d in '%s'%n", threshold, department);
        } else {
            double average = (double) total / count;
            System.out.printf("Average large sale in '%s': %.2f%n", department, average);
        }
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
