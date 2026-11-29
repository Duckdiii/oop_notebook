import java.util.Map;

public class Lesson079 {
    static String oldResponse(Map<String, String> request) {
        return "Order " + request.get("id");
    }

    static String newResponse(Map<String, String> request) {
        String prefix = request.getOrDefault("label", "Order");
        return prefix + " " + request.get("id");
    }

    public static void main(String[] args) {
        var legacy = Map.of("id", "A");
        check(newResponse(legacy).equals(oldResponse(legacy)));
        check(newResponse(Map.of("id", "A", "label", "Order")).equals(oldResponse(legacy)));
        check(newResponse(Map.of("id", "A", "label", "Invoice")).equals("Invoice A"));
        System.out.println("Lesson 079: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 079 check failed");
        }
    }
}
