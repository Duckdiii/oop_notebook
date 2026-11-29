import java.util.ArrayList;
import java.util.List;

public class Lesson073 {
    record Shipment(String address, List<String> items) {
        Shipment {
            items = List.copyOf(items);
        }

        Shipment withAddress(String replacement) {
            return new Shipment(replacement, items);
        }
    }

    public static void main(String[] args) {
        var items = new ArrayList<>(List.of("book"));
        var original = new Shipment("Address A", items);
        var moved = original.withAddress("Address B");
        items.add("pen");
        check(original.address().equals("Address A") && moved.address().equals("Address B"));
        check(original.items().equals(List.of("book")) && moved.items().equals(original.items()));
        System.out.println("Lesson 073: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 073 check failed");
        }
    }
}
