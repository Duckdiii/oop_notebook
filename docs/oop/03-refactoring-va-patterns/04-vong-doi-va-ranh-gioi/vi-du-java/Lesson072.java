import java.time.LocalDate;
import java.util.Objects;

public class Lesson072 {
    record Plan(LocalDate endsOn, LocalDate reminderOn) {
        Plan {
            Objects.requireNonNull(endsOn);
            if (reminderOn != null && reminderOn.isAfter(endsOn)) {
                throw new IllegalArgumentException("Reminder after end");
            }
        }
    }

    static final class Builder {
        private final LocalDate endsOn;
        private LocalDate reminderOn;

        Builder(LocalDate endsOn) {
            this.endsOn = endsOn;
        }

        Builder reminder(LocalDate date) {
            reminderOn = date;
            return this;
        }

        Plan build() {
            return new Plan(endsOn, reminderOn);
        }
    }

    public static void main(String[] args) {
        var end = LocalDate.of(2026, 9, 5);
        var builder = new Builder(end);
        check(builder.build().reminderOn() == null);
        check(builder.reminder(end).build().reminderOn().equals(end));
        rejects(IllegalArgumentException.class, () -> builder.reminder(end.plusDays(1)).build());
        System.out.println("Lesson 072: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 072 check failed");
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
