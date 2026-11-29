public class Lesson021 {
    record Address(String street) {}

    static final class Profile {
        Address address;

        Profile(Address address) {
            this.address = address;
        }
    }

    record Order(Address deliveryAddress) {}

    public static void main(String[] args) {
        var profile = new Profile(new Address("1 Pine Street"));
        var order = new Order(profile.address);
        profile.address = new Address("2 Oak Street");
        check(order.deliveryAddress().equals(new Address("1 Pine Street")));
        check(!order.deliveryAddress().equals(profile.address));
        System.out.println("Lesson 021: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 021 check failed");
        }
    }
}
