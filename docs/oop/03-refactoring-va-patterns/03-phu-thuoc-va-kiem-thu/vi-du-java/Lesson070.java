import java.util.ArrayList;
import java.util.List;

public class Lesson070 {
    interface Output {
        void send(String value);
    }

    static String legacy(String id) {
        return "Order;" + id;
    }

    static void export(String id, Output output) {
        output.send("Order;" + id);
    }

    public static void main(String[] args) {
        String expected = "Order;ABC";
        check(legacy("ABC").equals(expected));
        var output = new ArrayList<String>();
        export("ABC", output::add);
        check(output.equals(List.of(expected)));
        System.out.println("Lesson 070: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 070 check failed");
        }
    }
}
