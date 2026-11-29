import java.time.Instant;

public class Lesson010 {
    record Ticket(Instant expiresAt) {
        boolean validAt(Instant now) {
            return now.isBefore(expiresAt);
        }
    }

    public static void main(String[] args) {
        var expiry = Instant.parse("2026-01-01T10:00:00Z");
        var ticket = new Ticket(expiry);
        check(ticket.validAt(expiry.minusNanos(1)));
        check(!ticket.validAt(expiry) && !ticket.validAt(expiry.plusNanos(1)));
        System.out.println("Lesson 010: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 010 check failed");
        }
    }
}
