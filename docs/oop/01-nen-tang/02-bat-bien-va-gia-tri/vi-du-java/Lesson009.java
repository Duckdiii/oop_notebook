import java.util.HashSet;

public class Lesson009 {
    record Money(long amount, String currency) {}

    public static void main(String[] args) {
        var first = new Money(50_000, "VND");
        var second = new Money(50_000, "VND");
        var distinct = new HashSet<Money>();
        distinct.add(first);
        distinct.add(second);
        check(first != second && first.equals(second));
        check(distinct.size() == 1);
        System.out.println("Lesson 009: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 009 check failed");
        }
    }
}
