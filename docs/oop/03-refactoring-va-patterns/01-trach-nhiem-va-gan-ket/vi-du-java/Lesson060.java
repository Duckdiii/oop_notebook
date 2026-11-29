public class Lesson060 {
    interface DeliveryOrder {
        String deliveryZone();
    }

    record Address(String zone) {}

    record AddressOrder(Address address) implements DeliveryOrder {
        public String deliveryZone() {
            return address.zone();
        }
    }

    record ZoneOrder(String deliveryZone) implements DeliveryOrder {}

    static int quote(DeliveryOrder order) {
        return order.deliveryZone().equals("LOCAL") ? 10 : 25;
    }

    public static void main(String[] args) {
        check(quote(new AddressOrder(new Address("LOCAL"))) == 10);
        check(quote(new ZoneOrder("LOCAL")) == 10);
        check(quote(new ZoneOrder("REMOTE")) == 25);
        System.out.println("Lesson 060: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 060 check failed");
        }
    }
}
