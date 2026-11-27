package deepening10.examples;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class AdvancedCollectors {
    record Student(String name, String course, int points, List<String> languages) {
    }

    record CourseReport(long total, long passes, double passRate) {
    }

    public static void main(String[] args) {
        List<Student> students = List.of(
                new Student("Anna", "OOP", 82, List.of("Java", "Python")),
                new Student("Luca", "OOP", 55, List.of("Java")),
                new Student("Sara", "Algorithms", 91, List.of("C", "Java")),
                new Student("Marco", "Algorithms", 67, List.of("Python")),
                new Student("Elena", "Databases", 48, List.of("SQL", "Java")));

        Predicate<Student> passed = s -> s.points() >= 60;

        System.out.println("1. counting()");

        Map<String, Long> countByCourse = students.stream()
                .collect(Collectors.groupingBy(
                        Student::course,
                        Collectors.counting()));

        Map<String, Map<Boolean, Long>> outcomesByCourse = students.stream()
                .collect(Collectors.groupingBy(
                        Student::course,
                        Collectors.partitioningBy(passed, Collectors.counting())));

        System.out.println("Students per course: " + countByCourse);
        System.out.println("Pass/fail counts per course (true = passed): " + outcomesByCourse);

        System.out.println();
        System.out.println("2. summarizingInt()");

        Map<String, IntSummaryStatistics> pointsByCourse = students.stream()
                .collect(Collectors.groupingBy(
                        Student::course,
                        Collectors.summarizingInt(Student::points)));

        double oopAverage = pointsByCourse.get("OOP").getAverage(); // 68.5

        System.out.println("Score summaries per course: " + pointsByCourse);
        System.out.println("OOP average: " + oopAverage);

        System.out.println();
        System.out.println("3. mapping()");

        Map<String, String> rosterByCourse = students.stream()
                .collect(Collectors.groupingBy(
                        Student::course,
                        Collectors.mapping(
                                Student::name,
                                Collectors.joining(", ", "[", "]"))));

        System.out.println("Roster per course: " + rosterByCourse);

        System.out.println();
        System.out.println("4. filtering()");

        Map<String, Long> passesByCourse = students.stream()
                .collect(Collectors.groupingBy(
                        Student::course,
                        Collectors.filtering(passed, Collectors.counting())));

        Map<String, Long> passesAfterStreamFilter = students.stream()
                .filter(passed)
                .collect(Collectors.groupingBy(
                        Student::course,
                        Collectors.counting()));

        Comparator<Student> byPoints = Comparator.comparingInt(Student::points);

        Map<String, Optional<Student>> bestPassingStudent = students.stream()
                .collect(Collectors.groupingBy(
                        Student::course,
                        Collectors.filtering(passed, Collectors.maxBy(byPoints))));

        System.out.println("Pass counts with downstream filtering: " + passesByCourse);
        System.out.println("Pass counts with stream filtering: " + passesAfterStreamFilter);
        System.out.println("Best passing student per course:");
        bestPassingStudent.forEach((course, student) -> System.out.println("  " + course + " = " + student.map(Student::name)));

        System.out.println();
        System.out.println("5. flatMapping()");

        Map<String, Set<String>> passingLanguagesByCourse = students.stream()
                .collect(Collectors.groupingBy(
                        Student::course,
                        Collectors.filtering(
                                passed,
                                Collectors.flatMapping(
                                        s -> s.languages().stream(),
                                        Collectors.toSet()))));

        System.out.println("Languages of passing students per course: " + passingLanguagesByCourse);

        System.out.println();
        System.out.println("6.1 teeing()");

        Map<String, CourseReport> reportByCourse = students.stream()
                .collect(Collectors.groupingBy(
                        Student::course,
                        Collectors.teeing(
                                Collectors.counting(),
                                Collectors.filtering(passed, Collectors.counting()),
                                (total, passes) -> new CourseReport(total, passes, (double) passes / total))));

        reportByCourse.forEach((course, summary) -> System.out.printf("  %s = %s%n", course, summary));

        System.out.println();
        System.out.println("6.2 reducing()");

        Map<String, Integer> totalPointsByCourse = students.stream()
                .collect(Collectors.groupingBy(
                        Student::course,
                        Collectors.reducing(0, Student::points, Integer::sum)));

        System.out.println("Total points per course: " + totalPointsByCourse);

        System.out.println();
        System.out.println("6.3 collectingAndThen()");

        Map<String, Optional<String>> bestPassingNameByCourse = students.stream()
                .collect(Collectors.groupingBy(
                        Student::course,
                        Collectors.collectingAndThen(
                                Collectors.filtering(passed, Collectors.maxBy(byPoints)),
                                best -> best.map(Student::name))));

        System.out.println("Best passing names per course:");
        bestPassingNameByCourse.forEach((course, optStudentName) -> System.out.printf(" %s = %s%n", course, optStudentName.orElse("---")));
    }
}
