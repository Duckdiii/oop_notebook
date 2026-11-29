import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.LongSupplier;

public class Lesson067 {
    record Ticket(Instant expiresAt) {
        boolean valid(Clock wallClock) {
            return wallClock.instant().isBefore(expiresAt);
        }
    }

    static long elapsedNanos(LongSupplier ticks, Runnable action) {
        long start = ticks.getAsLong();
        action.run();
        return ticks.getAsLong() - start;
    }

    public static void main(String[] args) {
        var end = Instant.parse("2026-03-01T00:00:00Z");
        var ticket = new Ticket(end);
        check(ticket.valid(Clock.fixed(end.minusSeconds(1), ZoneOffset.UTC)));
        check(!ticket.valid(Clock.fixed(end, ZoneOffset.UTC)));
        var ticks = new AtomicLong(100);
        check(elapsedNanos(ticks::get, () -> ticks.addAndGet(25)) == 25);
        check(elapsedNanos(System::nanoTime, () -> {}) >= 0);
        System.out.println("Lesson 067: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 067 check failed");
        }
    }
}
