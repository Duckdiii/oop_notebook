import java.util.concurrent.atomic.AtomicInteger;

public class Lesson043 {
    enum Delivery { SENT, TIMEOUT, BAD_ADDRESS }

    interface Channel {
        Delivery send(String address);
    }

    static Delivery send(String address, Channel primary, Channel fallback) {
        Delivery result = primary.send(address);
        return result == Delivery.TIMEOUT ? fallback.send(address) : result;
    }

    public static void main(String[] args) {
        var attempts = new AtomicInteger();
        Channel fallback = address -> {
            attempts.incrementAndGet();
            return Delivery.SENT;
        };
        check(send("test", address -> Delivery.TIMEOUT, fallback) == Delivery.SENT);
        check(send("invalid", address -> Delivery.BAD_ADDRESS, fallback) == Delivery.BAD_ADDRESS);
        check(attempts.get() == 1);
        System.out.println("Lesson 043: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 043 check failed");
        }
    }
}
