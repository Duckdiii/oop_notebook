public class Lesson004 {
    static final class Counter {
        private int value;

        void increment() {
            value = Math.incrementExact(value);
        }

        void reset() {
            value = 0;
        }

        int value() {
            return value;
        }
    }

    public static void main(String[] args) {
        var first = new Counter();
        var second = new Counter();
        first.increment();
        check(first.value() == 1 && second.value() == 0);
        first.reset();
        check(first.value() == 0);
        System.out.println("Lesson 004: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 004 check failed");
        }
    }
}
