import java.util.List;

public class Lesson014 {
    record Line(int quantity, long unitPrice) {
        Line {
            if (quantity <= 0 || unitPrice < 0) {
                throw new IllegalArgumentException("Invalid line");
            }
        }

        long total() {
            return Math.multiplyExact(quantity, unitPrice);
        }
    }

    record Invoice(List<Line> lines) {
        Invoice {
            lines = List.copyOf(lines);
        }

        long total() {
            return lines.stream().mapToLong(Line::total).reduce(0, Math::addExact);
        }
    }

    public static void main(String[] args) {
        var invoice = new Invoice(List.of(new Line(3, 10), new Line(2, 20)));
        check(invoice.total() == 70);
        rejects(IllegalArgumentException.class, () -> new Line(-1, 10));
        System.out.println("Lesson 014: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 014 check failed");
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
