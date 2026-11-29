import java.util.Map;
import java.util.Optional;

public class Lesson052 {
    interface OrderReader {
        Optional<String> find(String id);
    }

    interface OrderWriter {
        void save(String id, String description);
    }

    record OrderScreen(OrderReader reader) {
        String show(String id) {
            return reader.find(id).orElse("Not found");
        }
    }

    public static void main(String[] args) {
        var items = Map.of("A", "Keyboard");
        var screen = new OrderScreen(id -> Optional.ofNullable(items.get(id)));
        check(screen.show("A").equals("Keyboard"));
        check(screen.show("B").equals("Not found"));
        System.out.println("Lesson 052: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 052 check failed");
        }
    }
}
