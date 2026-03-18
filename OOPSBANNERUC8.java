import java.util.HashMap;
import java.util.Map;

public class OOPSBANNERUC8 {

    /**
     * Utility method to create character pattern map
     * @return Map of Character and its pattern
     */
    public static Map<Character, String[]> getCharacterPatterns() {

        Map<Character, String[]> map = new HashMap<>();

        // O pattern
        map.put('O', new String[]{
                " *** ",
                "*   *",
                "*   *",
                "*   *",
                "*   *",
                "*   *",
                " *** "
        });

        // P pattern
        map.put('P', new String[]{
                "**** ",
                "*   *",
                "*   *",
                "**** ",
                "*    ",
                "*    ",
                "*    "
        });

        // S pattern
        map.put('S', new String[]{
                " ****",
                "*    ",
                "*    ",
                " *** ",
                "    *",
                "    *",
                "**** "
        });

        return map;
    }

    /**
     * Method to display banner word
     * @param word input word (e.g., OOPS)
     * @param patterns map containing character patterns
     */
    public static void printBanner(String word, Map<Character, String[]> patterns) {

        for (int i = 0; i < 7; i++) {
            StringBuilder line = new StringBuilder();

            for (char ch : word.toCharArray()) {
                String[] pattern = patterns.get(ch);
                line.append(pattern[i]).append("   ");
            }

            System.out.println(line);
        }
    }

    public static void main(String[] args) {

        // Step 1: Get patterns
        Map<Character, String[]> patterns = getCharacterPatterns();

        // Step 2: Word to print
        String word = "OOPS";

        // Step 3: Print banner
        printBanner(word, patterns);
    }
}

