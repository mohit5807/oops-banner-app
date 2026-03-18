public class OOPSBANNERUC6 {

    // Method for letter O
    public static String[] getOPattern() {
        return new String[]{
                String.join("", " *** "),
                String.join("", "*   *"),
                String.join("", "*   *"),
                String.join("", "*   *"),
                String.join("", "*   *"),
                String.join("", "*   *"),
                String.join("", " *** ")
        };
    }

    // Method for letter P
    public static String[] getPPattern() {
        return new String[]{
                String.join("", "**** "),
                String.join("", "*   *"),
                String.join("", "*   *"),
                String.join("", "**** "),
                String.join("", "*    "),
                String.join("", "*    "),
                String.join("", "*    ")
        };
    }

    // Method for letter S
    public static String[] getSPattern() {
        return new String[]{
                String.join("", " ****"),
                String.join("", "*    "),
                String.join("", "*    "),
                String.join("", " *** "),
                String.join("", "    *"),
                String.join("", "    *"),
                String.join("", "**** ")
        };
    }

    public static void main(String[] args) {

        // Get patterns
        String[] O = getOPattern();
        String[] P = getPPattern();
        String[] S = getSPattern();

        // Build banner using methods
        String[] banner = new String[7];

        for (int i = 0; i < 7; i++) {
            banner[i] = String.join("   ", O[i], O[i], P[i], S[i]);
        }

        // Print banner
        for (String line : banner) {
            System.out.println(line);
        }
    }
}

