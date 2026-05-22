import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class SpellChecker {

    /**
     * For each input word, returns all dictionary words whose edit distance
     * from the input is less than or equal to {@code maxEditDistance}.
     * Matching is case-sensitive. Dictionary order is preserved in each result list.
     */
    public Map<String, List<String>> spellCheck(
            List<String> dictionary,
            List<String> inputWords,
            int maxEditDistance) {
        Map<String, List<String>> result = new LinkedHashMap<>();

        for (String input : inputWords) {
            List<String> matches = new ArrayList<>();
            for (String dictWord : dictionary) {
                if (editDistance(input, dictWord) <= maxEditDistance) {
                    matches.add(dictWord);
                }
            }
            result.put(input, matches);
        }

        return result;
    }

    /**
     * Minimum edit distance (Levenshtein) using insert, delete, and replace.
     */
    public int editDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 0; i <= m; i++) {
            dp[i][0] = i;
        }
        for (int j = 0; j <= n; j++) {
            dp[0][j] = j;
        }

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    int replace = dp[i - 1][j - 1] + 1;
                    int delete = dp[i - 1][j] + 1;
                    int insert = dp[i][j - 1] + 1;
                    dp[i][j] = Math.min(replace, Math.min(delete, insert));
                }
            }
        }

        return dp[m][n];
    }
}
