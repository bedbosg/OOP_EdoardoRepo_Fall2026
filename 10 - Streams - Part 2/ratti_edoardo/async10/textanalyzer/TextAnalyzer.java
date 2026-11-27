package async10.textanalyzer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public class TextAnalyzer {

    public static void main(String[] args) {
        final String filePathString = "path/to/file"; // TODO - change to an existing textual file

        final List<String> words = readWordsFromFile(filePathString).orElseThrow();

        // TODO implement stream operations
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
