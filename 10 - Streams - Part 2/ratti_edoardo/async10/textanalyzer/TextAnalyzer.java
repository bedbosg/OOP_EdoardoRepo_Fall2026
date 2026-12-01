package async10.textanalyzer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class TextAnalyzer {

    public static void main(String[] args) {
        final String filePathString = "07 - Lambda Expressions/ratti_edoardo/assignment07/exercise01/file.txt"; // TODO - change to an existing textual file

        final List<String> words = readWordsFromFile(filePathString).orElseThrow();

        long evenLengthWordsCount = words.stream()
                .filter(word -> word.length() % 2 == 0)
                .count();
        System.out.println("\nNumber of words with even length: " + evenLengthWordsCount);
        // Group words by length (without duplicates)
        System.out.println("\nGroup words by length (without duplicates)");
        Map<Integer, Set<String>> wordsByLength = words.stream()
                .collect(Collectors.groupingBy(String::length, Collectors.toSet()));
        wordsByLength.forEach((length, wordsOfLength) -> System.out.println(length + ": " + wordsOfLength));
        // Group words by length (without duplicates) alternative
        System.out.println("\nGroup words by length (without duplicates) alternative");
        Map<Integer, List<String>> wordByLength = words.stream()
                .distinct()
                .collect(Collectors.groupingBy(String::length));
        wordByLength.forEach((length, wordsOfLength) -> System.out.printf("%d : %s %n", length, wordsOfLength));

        // Extract common predicate
        Predicate<String> startsWithVowel = (word) -> !word.isBlank() && "aeiou".contains("" + word.toLowerCase().charAt(0));

        // Group words starting with a vowel vs. not starting with a vowel
        System.out.println("\nGroup words starting with a vowel vs. not starting with a vowel");
        Map<Boolean,List<String>> groupedByVowelStart = words.stream()
                .collect(Collectors.partitioningBy(startsWithVowel));
        System.out.println("Starting with vowel   : " + groupedByVowelStart.get(true));
        System.out.println("Starting without vowel: " + groupedByVowelStart.get(false));

        // Count of words starting with a vowel vs. not starting with a vowel
        System.out.println("\nCount of words starting with a vowel vs. not starting with a vowel");
        Map<Boolean, Long> countsByVowelStart = words.stream()
                .collect(Collectors.partitioningBy(startsWithVowel, Collectors.counting()));
        System.out.println("# Starting with vowel   : " + countsByVowelStart.get(true));
        System.out.println("# Starting without vowel: " + countsByVowelStart.get(false));

        // Count the frequency of each character
        System.out.println("\nCount the frequency of each character");
        Map<Character, Long> charFrequency = words.stream()
                .flatMap(word -> word.chars().mapToObj(c -> (char)c))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        charFrequency.forEach((character, count) -> System.out.println(character + ": " + count));

        // Generate statistics on word lengths
        System.out.println("\nGenerate statistics on word lengths");
        System.out.println(words.stream()
                        .collect(Collectors.summarizingInt(String::length)));
    }

    private static Optional<List<String>> readWordsFromFile(String filePathString) {
        final Path path = Paths.get(filePathString);
        if (!path.toFile().exists()) {
            System.err.printf("Couldn't find file '%s'%n", path);
            return Optional.empty();
        }

        try {
            List<String> words = Arrays.stream(new String(Files.readAllBytes(path)).split("\\s+"))
                    .map(word -> word.replaceAll("[^a-zA-Z0-9]", ""))
                    .filter(Predicate.not(String::isEmpty))
                    .toList();
            return Optional.of(words);
        } catch (IOException e) {
            System.err.printf("Error while reading file '%s'. Error: %s%n", filePathString, e.getMessage());
            return Optional.empty();
        }
    }
}
