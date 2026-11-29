public class Lesson005 {
    record Person(String name) {
        String greeting() {
            return "Hello, " + name + "!";
        }
    }

    public static void main(String[] args) {
        check(new Person("An").greeting().equals("Hello, An!"));
        check(new Person("Binh").greeting().equals("Hello, Binh!"));
        System.out.println("Lesson 005: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 005 check failed");
        }
    }
}
