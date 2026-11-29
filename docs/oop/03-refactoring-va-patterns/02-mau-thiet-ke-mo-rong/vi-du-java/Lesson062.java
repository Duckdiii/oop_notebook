import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;

public class Lesson062 {
    record ReportHandler(String code, UnaryOperator<String> render) {}

    static Map<String, ReportHandler> registry(List<ReportHandler> handlers) {
        var result = new HashMap<String, ReportHandler>();
        for (var handler : handlers) {
            if (result.putIfAbsent(handler.code(), handler) != null) {
                throw new IllegalArgumentException("Duplicate report: " + handler.code());
            }
        }
        return Map.copyOf(result);
    }

    static String output(Map<String, ReportHandler> handlers, String code, String value) {
        var handler = handlers.get(code);
        if (handler == null) {
            throw new IllegalArgumentException("Unknown report: " + code);
        }
        return handler.render().apply(value);
    }

    public static void main(String[] args) {
        var text = new ReportHandler("TXT", value -> value);
        var tagged = new ReportHandler("TAG", value -> "[" + value + "]");
        var handlers = registry(List.of(text, tagged));
        check(output(handlers, "TAG", "A").equals("[A]"));
        rejects(IllegalArgumentException.class, () -> registry(List.of(text, text)));
        rejects(IllegalArgumentException.class, () -> output(handlers, "MISSING", "A"));
        System.out.println("Lesson 062: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 062 check failed");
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
