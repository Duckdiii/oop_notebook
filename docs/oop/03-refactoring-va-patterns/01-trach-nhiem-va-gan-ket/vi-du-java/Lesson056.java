import java.util.List;

public class Lesson056 {
    record Invoice(List<Long> lines) {
        long total() {
            return lines.stream().mapToLong(Long::longValue).reduce(0, Math::addExact);
        }
    }

    static String legacyText(List<Long> lines) {
        return "Total: " + lines.stream().mapToLong(Long::longValue).sum();
    }

    static String render(Invoice invoice, String label) {
        return label + ": " + invoice.total();
    }

    public static void main(String[] args) {
        var lines = List.of(30L, 40L);
        var invoice = new Invoice(lines);
        check(render(invoice, "Total").equals(legacyText(lines)));
        check(render(invoice, "Amount").equals("Amount: 70"));
        check(invoice.total() == 70);
        System.out.println("Lesson 056: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 056 check failed");
        }
    }
}
