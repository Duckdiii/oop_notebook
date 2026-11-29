public class Lesson094 {
    enum ShippingStatus { IN_TRANSIT, DELIVERED }

    sealed interface Mapping permits Mapped, UnknownCode {}

    record Mapped(ShippingStatus status) implements Mapping {}

    record UnknownCode(String provider, String code) implements Mapping {}

    static Mapping fromCourier(String code) {
        return switch (code) {
            case "ON_ROUTE" -> new Mapped(ShippingStatus.IN_TRANSIT);
            case "DROP_OK" -> new Mapped(ShippingStatus.DELIVERED);
            default -> new UnknownCode("courier", code);
        };
    }

    public static void main(String[] args) {
        check(fromCourier("ON_ROUTE").equals(new Mapped(ShippingStatus.IN_TRANSIT)));
        check(fromCourier("DROP_OK").equals(new Mapped(ShippingStatus.DELIVERED)));
        check(fromCourier("WHAT").equals(new UnknownCode("courier", "WHAT")));
        System.out.println("Lesson 094: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 094 check failed");
        }
    }
}
