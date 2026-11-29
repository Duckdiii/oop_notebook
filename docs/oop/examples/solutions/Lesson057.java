import java.util.concurrent.atomic.AtomicInteger;

public class Lesson057 {
    interface TicketIds {
        String next();
    }

    record Booking(TicketIds ids) {
        String reserve(int seats) {
            if (seats <= 0) {
                return "ERR:SEATS";
            }
            return "OK:" + ids.next() + ":" + seats;
        }
    }

    public static void main(String[] args) {
        var sequence = new AtomicInteger();
        var booking = new Booking(() -> "T-" + sequence.incrementAndGet());
        check(booking.reserve(2).equals("OK:T-1:2"));
        check(booking.reserve(0).equals("ERR:SEATS"));
        check(booking.reserve(1).equals("OK:T-2:1"));
        System.out.println("Lesson 057: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 057 check failed");
        }
    }
}
