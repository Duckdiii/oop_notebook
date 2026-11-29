public class Lesson053 {
    record OrderSnapshot(String id, String status) {
        boolean sameOrderAs(OrderSnapshot other) {
            return id.equals(other.id);
        }
    }

    record Address(String street, String city) {}

    public static void main(String[] args) {
        var draft = new OrderSnapshot("A", "draft");
        var shipped = new OrderSnapshot("A", "shipped");
        check(draft.sameOrderAs(shipped) && !draft.equals(shipped));
        check(!draft.sameOrderAs(new OrderSnapshot("B", "draft")));
        check(new Address("Maple", "Hue").equals(new Address("Maple", "Hue")));
        System.out.println("Lesson 053: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 053 check failed");
        }
    }
}
