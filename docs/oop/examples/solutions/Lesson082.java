public class Lesson082 {
    record AddressLabel(String street, String city) {}

    record PickupSite(String id, AddressLabel address) {
        boolean sameSite(PickupSite other) {
            return id.equals(other.id);
        }

        PickupSite relocate(AddressLabel newAddress) {
            return new PickupSite(id, newAddress);
        }
    }

    public static void main(String[] args) {
        var label = new AddressLabel("Pine", "Hue");
        check(label.equals(new AddressLabel("Pine", "Hue")));
        var siteA = new PickupSite("A", label);
        var siteB = new PickupSite("B", label);
        check(!siteA.sameSite(siteB));
        check(siteA.sameSite(siteA.relocate(new AddressLabel("Oak", "Hue"))));
        System.out.println("Lesson 082: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 082 check failed");
        }
    }
}
