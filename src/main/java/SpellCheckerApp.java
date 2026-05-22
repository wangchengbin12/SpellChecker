import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SpellCheckerApp {
    private static final Logger logger = LoggerFactory.getLogger(SpellCheckerApp.class);

    public static void main(String[] args) {
        logger.info("Starting SpellChecker");

        SpellChecker checker = new SpellChecker(
                "hello", "world", "java", "spell", "checker", "the", "is", "a", "test"
        );

        String text;
        if (args.length > 0) {
            text = String.join(" ", args);
            logger.info("Checking text from arguments");
        } else {
            text = "hello world this is a tset";
            logger.info("Checking default sample text");
        }

        logger.info("Input: {}", text);

        var misspelled = checker.findMisspelled(text);
        if (misspelled.isEmpty()) {
            logger.info("No misspelled words found");
        } else {
            logger.warn("Misspelled words: {}", misspelled);
        }

        logger.info("SpellChecker finished");
    }
}
