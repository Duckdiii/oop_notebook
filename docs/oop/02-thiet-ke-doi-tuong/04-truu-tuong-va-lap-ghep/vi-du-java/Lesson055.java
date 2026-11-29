import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.LongUnaryOperator;

public class Lesson055 {
    record Order(String id, List<Long> lines, Instant placedAt, long payable, boolean confirmed) {
        Order {
            lines = List.copyOf(lines);
        }

        Order addLine(long amount) {
            if (confirmed) {
                throw new IllegalStateException("Confirmed orders cannot be edited");
            }
            if (amount <= 0) {
                throw new IllegalArgumentException("Amount must be positive");
            }
            var next = new ArrayList<>(lines);
            next.add(amount);
            return new Order(id, next, placedAt, 0, false);
        }

        Order confirm(LongUnaryOperator pricePolicy) {
            if (confirmed) {
                throw new IllegalStateException("Already confirmed");
            }
            if (lines.isEmpty()) {
                throw new IllegalArgumentException("Order must have at least one line");
            }
            long total = lines.stream().mapToLong(Long::longValue).reduce(0, Math::addExact);
            long payable = pricePolicy.applyAsLong(total);
            if (payable < 0 || payable > total) {
                throw new IllegalArgumentException("Invalid price");
            }
            return new Order(id, lines, placedAt, payable, true);
        }
    }

    interface Repository {
        void save(Order order);
    }

    record Checkout(Repository repository, LongUnaryOperator pricePolicy, Clock clock) {
        Order place(String id, List<Long> lines) {
            var draft = new Order(id, List.of(), clock.instant(), 0, false);
            for (long amount : lines) {
                draft = draft.addLine(amount);
            }
            Order order = draft.confirm(pricePolicy);
            repository.save(order);
            return order;
        }
    }

    public static void main(String[] args) {
        var orders = new HashMap<String, Order>();
        var now = Instant.parse("2026-01-01T00:00:00Z");
        var checkout = new Checkout(order -> orders.put(order.id(), order),
                total -> total - total / 10, Clock.fixed(now, ZoneOffset.UTC));
        rejects(IllegalArgumentException.class, () -> checkout.place("empty", List.of()));
        var order = checkout.place("A", List.of(200L, 100L));
        check(order.payable() == 270 && order.placedAt().equals(now) && order.confirmed());
        rejects(IllegalStateException.class, () -> order.addLine(1));
        check(orders.equals(Map.of("A", order)));
        System.out.println("Lesson 055: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 055 check failed");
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
