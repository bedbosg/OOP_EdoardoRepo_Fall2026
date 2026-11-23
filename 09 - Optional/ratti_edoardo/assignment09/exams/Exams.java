package assignment09.exams;

import java.util.List;

public class Exams {
    private static final class Submission {
        private final String student;
        private final String subject;
        private final Double grade;

        Submission(String student, String subject, Double grade) {
            this.student = student;
            this.subject = subject;
            this.grade = grade;
        }

        String student() {
            return student;
        }

        String subject() {
            return subject;
        }

        Double grade() {
            return grade;
        }
    }

    private static final List<Submission> submissions = List.of(
            new Submission("Alice", "Java", 5.5),
            new Submission("Bob", "Java", 3.5),
            new Submission("Charlie", "Java", null)
    );

    private static Submission findSubmission(String student) {
        for (Submission submission : submissions) {
            if (submission.student().equals(student)) {
                return submission;
            }
        }
        return null;
    }

    private static Double getGrade(String student) {
        Submission submission = findSubmission(student);
        if (submission != null) {
            return submission.grade();
        }
        return null;
    }

    private static Submission findPassedExam(String student) {
        Submission submission = findSubmission(student);
        if (submission != null) {
            Double grade = submission.grade();
            if (grade != null && grade >= 4.0) {
                return submission;
            }
        }
        return null;
    }

    private static String getGradeDescription(String student) {
        Double grade = getGrade(student);
        if (grade != null) {
            return String.format("Grade: %.1f", grade);
        }
        return "Grade unavailable";
    }

    private static void printResult(String student) {
        Submission submission = findPassedExam(student);
        if (submission != null) {
            System.out.println(student + " passed the exam.");
        } else {
            System.out.println(student + " has no passing result.");
        }
    }

    public static void main(String[] args) {
        System.out.println("Grades:");
        System.out.println(getGrade("Alice"));
        System.out.println(getGrade("Charlie"));
        System.out.println(getGrade("David"));

        System.out.println("\nPassed exams:");
        System.out.println(findPassedExam("Alice") != null);
        System.out.println(findPassedExam("Bob") != null);
        System.out.println(findPassedExam("Charlie") != null);

        System.out.println("\nGrade descriptions:");
        System.out.println(getGradeDescription("Alice"));
        System.out.println(getGradeDescription("Charlie"));

        System.out.println("\nExam results:");
        printResult("Alice");
        printResult("Bob");
        printResult("Charlie");
    }
}
