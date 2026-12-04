package example11.examples;

import java.util.List;

class EvenNumberSum {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(11, 22, 33, 44, 55);
        int factor = 2;
        int result = numbers.stream()
                .filter(number -> number % 2 == 0)
                .mapToInt(number -> number * factor)
                .sum();

        System.out.println(result);   // 132
    }
}