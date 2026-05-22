import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SpellCheckerTest {

    private SpellChecker spellChecker;

    @BeforeEach
    void setUp() {
        spellChecker = new SpellChecker();
    }

    @Test
    void editDistance_identicalWords_isZero() {
        assertEquals(0, spellChecker.editDistance("cat", "cat"));
    }

    @Test
    void editDistance_emptyStrings_isZero() {
        assertEquals(0, spellChecker.editDistance("", ""));
    }

    @Test
    void editDistance_oneReplacement() {
        assertEquals(1, spellChecker.editDistance("cot", "cat"));
        assertEquals(1, spellChecker.editDistance("cot", "cut"));
    }

    @Test
    void editDistance_oneDeletion() {
        assertEquals(1, spellChecker.editDistance("cats", "cat"));
    }

    @Test
    void editDistance_oneInsertion() {
        assertEquals(1, spellChecker.editDistance("cat", "cats"));
    }

    @Test
    void editDistance_completelyDifferent() {
        assertEquals(3, spellChecker.editDistance("cat", "dog"));
    }

    @Test
    void spellCheck_exampleFromSpec() {
        List<String> dictionary = List.of("cat", "bat", "rat", "cart", "cut", "dog");
        List<String> inputs = List.of("cot", "dat", "cats");
        int maxEditDistance = 1;

        Map<String, List<String>> results =
                spellChecker.spellCheck(dictionary, inputs, maxEditDistance);

        assertEquals(List.of("cat", "cut"), results.get("cot"));
        assertEquals(List.of("cat", "bat", "rat"), results.get("dat"));
        assertEquals(List.of("cat"), results.get("cats"));
    }

    @Test
    void spellCheck_noMatches_returnsEmptyList() {
        List<String> dictionary = List.of("cat", "dog");
        List<String> inputs = List.of("xyz");

        Map<String, List<String>> results = spellChecker.spellCheck(dictionary, inputs, 1);

        assertTrue(results.get("xyz").isEmpty());
    }

    @Test
    void spellCheck_maxEditDistanceZero_onlyExactMatches() {
        List<String> dictionary = List.of("cat", "cot");
        List<String> inputs = List.of("cat", "cot");

        Map<String, List<String>> results = spellChecker.spellCheck(dictionary, inputs, 0);

        assertEquals(List.of("cat"), results.get("cat"));
        assertEquals(List.of("cot"), results.get("cot"));
    }

    @Test
    void spellCheck_caseSensitive() {
        List<String> dictionary = List.of("Cat", "cat");
        List<String> inputs = List.of("cat");

        Map<String, List<String>> results = spellChecker.spellCheck(dictionary, inputs, 0);

        assertEquals(List.of("cat"), results.get("cat"));
    }

    @Test
    void spellCheck_preservesDictionaryOrder() {
        List<String> dictionary = List.of("dog", "cat", "bat");
        List<String> inputs = List.of("dat");

        Map<String, List<String>> results = spellChecker.spellCheck(dictionary, inputs, 1);

        assertEquals(List.of("cat", "bat"), results.get("dat"));
    }

    @Test
    void spellCheck_multipleInputs_preservesInputOrder() {
        List<String> dictionary = List.of("cat");
        List<String> inputs = List.of("z", "cot", "q");

        Map<String, List<String>> results = spellChecker.spellCheck(dictionary, inputs, 1);

        assertEquals(List.of("z", "cot", "q"), List.copyOf(results.keySet()));
    }
}
