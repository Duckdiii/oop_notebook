import java.time.LocalDate;

public class Lesson048 {
    abstract static class Plan {
        private final LocalDate endsBefore;

        Plan(LocalDate endsBefore) {
            this.endsBefore = endsBefore;
        }

        final boolean activeOn(LocalDate date) {
            return date.isBefore(endsBefore);
        }

        abstract int monthlyPrice();
    }

    static final class Basic extends Plan {
        Basic(LocalDate end) {
            super(end);
        }

        int monthlyPrice() {
            return 20;
        }
    }

    static final class Premium extends Plan {
        Premium(LocalDate end) {
            super(end);
        }

        int monthlyPrice() {
            return 50;
        }
    }

    public static void main(String[] args) {
        var end = LocalDate.of(2026, 2, 1);
        Plan basic = new Basic(end);
        Plan premium = new Premium(end);
        check(basic.activeOn(end.minusDays(1)) && premium.activeOn(end.minusDays(1)));
        check(!basic.activeOn(end) && !premium.activeOn(end));
        check(basic.monthlyPrice() + premium.monthlyPrice() == 70);
        System.out.println("Lesson 048: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 048 check failed");
        }
    }
}
