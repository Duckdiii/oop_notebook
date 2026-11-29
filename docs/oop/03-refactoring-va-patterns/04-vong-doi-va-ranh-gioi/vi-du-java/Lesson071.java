import java.util.ArrayList;
import java.util.List;

public class Lesson071 {
    static final class Order {
        private final List<Long> lines = new ArrayList<>();
        private final long limit;
        private long total;

        Order(long limit) {
            this.limit = limit;
        }

        void addLine(long amount) {
            if (amount <= 0 || amount > limit - total) {
                throw new IllegalArgumentException("Invalid amount for this order");
            }
            lines.add(amount);
            total += amount;
        }

        List<Long> lines() {
            return List.copyOf(lines);
        }
    }

    public static void main(String[] args) {
        var order = new Order(100);
        order.addLine(65);
        rejects(IllegalArgumentException.class, () -> order.addLine(36));
        check(order.lines().equals(List.of(65L)) && order.total == 65);
        order.addLine(35);
        check(order.total == 100);
        System.out.println("Lesson 071: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 071 check failed");
        }
    }

    private static void rejects(Class<? extends RuntimeException> expected, Runnable action) {
        try {
            action.run();
        } catch (RuntimeException error) {
            if (expected.isInstance(error)) {
                return;
            }
            throw error;
        }
        throw new AssertionError("Expected " + expected.getSimpleName());
    }
}
