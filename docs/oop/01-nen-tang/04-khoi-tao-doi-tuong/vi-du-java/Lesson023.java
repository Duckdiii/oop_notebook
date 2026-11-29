public class Lesson023 {
    static String normalize(String input) {
        return input.replaceAll("(?U)\\s+", " ").strip();
    }

    public static void main(String[] args) {
        check(normalize("  some\t words\n").equals("some words"));
        check(normalize("").isEmpty());
        check(normalize(normalize("  some words  ")).equals("some words"));
        System.out.println("Lesson 023: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 023 check failed");
        }
    }
}
