public class OOPSBANNERUC7 {

    /**
     * Inner Static Class to store character and its pattern
     */
    static class CharacterPattern {
        private char character;
        private String[] pattern;

        /**
         * Constructor to initialize character and pattern
         * @param character character symbol
         * @param pattern 7-line banner pattern
         */
        public CharacterPattern(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        /**
         * Getter for character
         * @return character
         */
        public char getCharacter() {
            return character;
        }

        /**
         * Getter for pattern
         * @return pattern array
         */
        public String[] getPattern() {
            return pattern;
        }
    }

    // Utility methods to create patterns

    public static String[] getOPattern() {
        return new String[]{
                " *** ",
                "*   *",
                "*   *",
                "*   *",
                "*   *",
                "*   *",
                " *** "
        };
    }

    public static String[] getPPattern() {
        return new String[]{
                "**** ",
                "*   *",
                "*   *",
                "**** ",
                "*    ",
                "*    ",
                "*    "
        };
    }

    public static String[] getSPattern() {
        return new String[]{
                " ****",
                "*    ",
                "*    ",
                " *** ",
                "    *",
                "    *",
                "**** "
        };
    }

    public static void main(String[] args) {

        // Create objects for each character
        CharacterPattern o = new CharacterPattern('O', getOPattern());
        CharacterPattern p = new CharacterPattern('P', getPPattern());
        CharacterPattern s = new CharacterPattern('S', getSPattern());

        // Store in array (OOPS)
        CharacterPattern[] letters = {o, o, p, s};

        // Build and print banner
        for (int i = 0; i < 7; i++) {
            StringBuilder line = new StringBuilder();

            for (CharacterPattern cp : letters) {
                line.append(cp.getPattern()[i]).append("   ");
            }

            System.out.println(line);
        }
    }
}

