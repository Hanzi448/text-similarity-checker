import java.util.Scanner;

public class TextSimilarityChecker {
    /**
     * Builds the DP table for LCS of two word arrays.
     * dp[i][j] = length of LCS of words1[0..i-1] and words2[0..j-1]
     *
     * Time Complexity:  O(m * n)
     * Space Complexity: O(m * n)
     *
     * @param words1 tokenized words from text 1
     * @param words2 tokenized words from text 2
     * @return filled DP table
     */
    public static int[][] buildLCSTable(String[] words1, String[] words2) {
        int m = words1.length;
        int n = words2.length;

        // Initialize table with zeros (base case: empty string has LCS = 0)
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (words1[i - 1].equalsIgnoreCase(words2[j - 1])) {
                    // Words match → extend the LCS
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    // Words don't match → take best from left or above
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp;
    }

    /**
     * Backtracks through the DP table to collect the actual
     * common words that form the LCS.
     *
     * @param dp     the filled DP table
     * @param words1 tokenized words from text 1
     * @param words2 tokenized words from text 2
     * @return array of common words in order
     */
    public static String[] backtrackLCS(int[][] dp, String[] words1, String[] words2) {
        int m = words1.length;
        int n = words2.length;

        // Use a temporary array to store results (max size = LCS length)
        int lcsLength = dp[m][n];
        String[] lcs = new String[lcsLength];
        int idx = lcsLength - 1;

        int i = m, j = n;
        while (i > 0 && j > 0) {
            if (words1[i - 1].equalsIgnoreCase(words2[j - 1])) {
                // This word is part of the LCS
                lcs[idx--] = words1[i - 1].toLowerCase();
                i--;
                j--;
            } else if (dp[i - 1][j] > dp[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }
        return lcs;
    }

    /**
     * Computes similarity as:
     *   (2 * LCS_length) / (len(text1) + len(text2)) * 100
     *
     * This is similar to Dice Coefficient — gives a balanced score.
     *
     * @param lcsLength length of the LCS
     * @param len1      word count of text 1
     * @param len2      word count of text 2
     * @return similarity percentage (0.0 – 100.0)
     */
    public static double calculateSimilarity(int lcsLength, int len1, int len2) {
        if (len1 == 0 && len2 == 0) return 100.0; // both empty → identical
        if (len1 == 0 || len2 == 0) return 0.0;   // one empty → no similarity
        return (2.0 * lcsLength / (len1 + len2)) * 100.0;
    }

    /**
     * Marks words in the original text that appear in the LCS
     * by wrapping them with [[ ]] brackets so the user can
     * visually identify the common subsequence.
     *
     * @param words     tokenized words of one text
     * @param lcsWords  the common LCS words
     * @return highlighted string showing matched words in [[ ]]
     */
    public static String highlightMatches(String[] words, String[] lcsWords) {
        // Use a pointer to walk through lcsWords in order
        int lcsPointer = 0;
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            if (lcsPointer < lcsWords.length
                    && word.equalsIgnoreCase(lcsWords[lcsPointer])) {
                // This word is part of the common subsequence
                result.append("[[").append(word).append("]] ");
                lcsPointer++;
            } else {
                result.append(word).append(" ");
            }
        }
        return result.toString().trim();
    }

    /**
     * Splits text into lowercase words, stripping punctuation.
     *
     * @param text raw input text
     * @return array of clean word tokens
     */
    public static String[] tokenize(String text) {
        // Remove punctuation, split on whitespace
        String cleaned = text.replaceAll("[^a-zA-Z0-9\\s]", "").trim();
        if (cleaned.isEmpty()) return new String[0];
        return cleaned.split("\\s+");
    }

    /**
     * Prints the DP table to the console.
     * Useful for understanding the algorithm step by step.
     * Only printed when word count is small (≤ 10 words each).
     */
    public static void printDPTable(int[][] dp, String[] words1, String[] words2) {
        System.out.println("\n  DP TABLE (rows = Text1 words, cols = Text2 words):");
        System.out.print("        ");
        System.out.printf("%-8s", "ε"); // empty string base case
        for (String w : words2) System.out.printf("%-8s", w);
        System.out.println();

        for (int i = 0; i <= words1.length; i++) {
            if (i == 0) System.out.printf("%-8s", "ε");
            else        System.out.printf("%-8s", words1[i - 1]);

            for (int j = 0; j <= words2.length; j++) {
                System.out.printf("%-8d", dp[i][j]);
            }
            System.out.println();
        }
    }

    /**
     * Returns a verdict string based on the similarity percentage.
     *
     * @param similarity percentage value
     * @return verdict label
     */
    public static String getVerdict(double similarity) {
        if (similarity >= 80.0) return "HIGH PLAGIARISM DETECTED";
        if (similarity >= 50.0) return "MODERATE SIMILARITY — Review Needed";
        if (similarity >= 20.0) return "LOW SIMILARITY — Likely Original";
        return "VERY LOW / NO SIMILARITY — Original";
    }

    public static void divider() {
        int n = 65;
        StringBuilder sb = new StringBuilder(n);
        for (int i = 0; i < n; i++) sb.append('=');
        System.out.println(sb.toString());
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        divider();
        System.out.println("   TEXT SIMILARITY CHECKER — LCS Based Plagiarism Detector");
        System.out.println("   HITMS | Algorithm Design & Analysis Project");
        divider();

        // ── Input ──
        System.out.println("\nEnter Text 1 (student assignment):");
        System.out.print("> ");
        String text1 = scanner.nextLine();

        System.out.println("\nEnter Text 2 (reference / original document):");
        System.out.print("> ");
        String text2 = scanner.nextLine();

        // ── Tokenize ──
        String[] words1 = tokenize(text1);
        String[] words2 = tokenize(text2);

        System.out.println();
        divider();
        System.out.println("  PROCESSING...");
        divider();

        // ── Edge case: empty input ──
        if (words1.length == 0 || words2.length == 0) {
            System.out.println("  One or both texts are empty. Cannot compute similarity.");
            scanner.close();
            return;
        }

        // ── Build LCS DP Table ──
        int[][] dp = buildLCSTable(words1, words2);

        // ── Show DP table only for small inputs ──
        if (words1.length <= 10 && words2.length <= 10) {
            printDPTable(dp, words1, words2);
        }

        // ── Backtrack to find LCS words ──
        String[] lcsWords = backtrackLCS(dp, words1, words2);
        int lcsLength = lcsWords.length;

        // ── Similarity Score ──
        double similarity = calculateSimilarity(lcsLength, words1.length, words2.length);

        // ── Highlight matches ──
        String highlighted1 = highlightMatches(words1, lcsWords);
        String highlighted2 = highlightMatches(words2, lcsWords);

        // ── Results ──
        System.out.println();
        divider();
        System.out.println("  RESULTS");
        divider();

        System.out.println("  Text 1 Word Count : " + words1.length);
        System.out.println("  Text 2 Word Count : " + words2.length);
        System.out.println("  LCS Length        : " + lcsLength + " common words");
        System.out.printf ("  Similarity Score  : %.2f%%%n", similarity);
        System.out.println("  Verdict           : " + getVerdict(similarity));

        System.out.println();
        divider();
        System.out.println("  COMMON WORDS (LCS)");
        divider();
        StringBuilder lcsDisplay = new StringBuilder();
        for (String w : lcsWords) lcsDisplay.append(w).append(" ");
        System.out.println("  " + lcsDisplay.toString().trim());

        System.out.println();
        divider();
        System.out.println("  HIGHLIGHTED TEXT 1  (common words wrapped in [[ ]])");
        divider();
        // Word-wrap at 60 chars for readability
        String[] h1words = highlighted1.split(" ");
        StringBuilder line1 = new StringBuilder("  ");
        for (String w : h1words) {
            if (line1.length() + w.length() > 63) {
                System.out.println(line1);
                line1 = new StringBuilder("  ");
            }
            line1.append(w).append(" ");
        }
        System.out.println(line1);

        System.out.println();
        divider();
        System.out.println("  HIGHLIGHTED TEXT 2  (common words wrapped in [[ ]])");
        divider();
        String[] h2words = highlighted2.split(" ");
        StringBuilder line2 = new StringBuilder("  ");
        for (String w : h2words) {
            if (line2.length() + w.length() > 63) {
                System.out.println(line2);
                line2 = new StringBuilder("  ");
            }
            line2.append(w).append(" ");
        }
        System.out.println(line2);

        System.out.println();
        divider();
        System.out.println("  END OF REPORT");
        divider();

        scanner.close();
    }
}
