import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SpellChecker {
    private final Set<String> dictionary;

    public SpellChecker(String... words) {
        dictionary = new HashSet<>();
        for (String word : words) {
            dictionary.add(word.toLowerCase());
        }
    }

    public boolean isCorrect(String word) {
        return dictionary.contains(word.toLowerCase());
    }

    public List<String> findMisspelled(String text) {
        return Arrays.stream(text.split("\\s+"))
                .map(word -> word.replaceAll("[^a-zA-Z]", ""))
                .filter(word -> !word.isEmpty())
                .filter(word -> !isCorrect(word))
                .toList();
    }
}
