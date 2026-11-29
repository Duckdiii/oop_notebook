import java.util.function.IntSupplier;

public class Lesson077 {
    enum BookingResult { ACCEPTED, SOLD_OUT }

    record Booking(IntSupplier availableSeats) {
        BookingResult checkAvailability() {
            return availableSeats.getAsInt() > 0 ? BookingResult.ACCEPTED : BookingResult.SOLD_OUT;
        }
    }

    public static void main(String[] args) {
        check(new Booking(() -> 1).checkAvailability() == BookingResult.ACCEPTED);
        check(new Booking(() -> 0).checkAvailability() == BookingResult.SOLD_OUT);
        var unavailable = new Booking(() -> { throw new IllegalStateException("Storage offline"); });
        rejects(IllegalStateException.class, unavailable::checkAvailability);
        System.out.println("Lesson 077: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 077 check failed");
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
