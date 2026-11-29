import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.function.Supplier;

public class Lesson051 {
    record Order(String id, LocalDate createdOn) {}

    record OrderCreator(Clock clock, Supplier<String> ids) {
        Order create() {
            return new Order(ids.get(), LocalDate.now(clock));
        }
    }

    public static void main(String[] args) {
        var moment = Instant.parse("2026-01-01T20:00:00Z");
        var utc = Clock.fixed(moment, ZoneOffset.UTC);
        var local = Clock.fixed(moment, ZoneOffset.ofHours(7));
        check(new OrderCreator(utc, () -> "A").create().equals(new Order("A", LocalDate.of(2026, 1, 1))));
        check(new OrderCreator(local, () -> "B").create().equals(new Order("B", LocalDate.of(2026, 1, 2))));
        System.out.println("Lesson 051: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 051 check failed");
        }
    }
}
