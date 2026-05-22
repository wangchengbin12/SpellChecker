import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SpellCheckerApp {
    private static final Logger logger = LoggerFactory.getLogger(SpellCheckerApp.class);

    public static void main(String[] args) {
        logger.info("Starting SpellChecker");

        SpellChecker checker = new SpellChecker();

        List<String> dictionary = List.of("cat", "bat", "rat", "cart", "cut", "dog");
        List<String> inputs = List.of("cot", "dat", "cats");
        int maxEditDistance = 1;

        Map<String, List<String>> results = checker.spellCheck(dictionary, inputs, maxEditDistance);

        for (Map.Entry<String, List<String>> entry : results.entrySet()) {
            if (entry.getValue().isEmpty()) {
                logger.info("{} -> []", entry.getKey());
            } else {
                logger.info("{} -> {}", entry.getKey(), entry.getValue());
            }
        }

        logger.info("SpellChecker finished");
    }
}
