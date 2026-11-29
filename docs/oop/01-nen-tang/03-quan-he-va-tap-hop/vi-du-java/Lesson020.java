import java.util.HashMap;
import java.util.Map;

public class Lesson020 {
    record Line(int quantity, long unitPrice) {
        Line {
            if (quantity <= 0 || unitPrice < 0) {
                throw new IllegalArgumentException("Invalid line");
            }
        }
    }

    static final class Cart {
        private final Map<String, Line> lines = new HashMap<>();

        void add(String sku, Line line) {
            lines.merge(sku, line, (previous, next) -> {
                if (previous.unitPrice() != next.unitPrice()) {
                    throw new IllegalArgumentException("Conflicting price");
                }
                return new Line(Math.addExact(previous.quantity(), next.quantity()), previous.unitPrice());
            });
        }
    }

    public static void main(String[] args) {
        var cart = new Cart();
        cart.add("K", new Line(2, 40));
        cart.add("K", new Line(3, 40));
        rejects(IllegalArgumentException.class, () -> cart.add("K", new Line(1, 45)));
        check(cart.lines.get("K").equals(new Line(5, 40)));
        System.out.println("Lesson 020: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 020 check failed");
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
