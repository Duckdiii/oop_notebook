public class Lesson013 {
    record Temperature(double celsius) {
        static Temperature fromCelsius(double value) {
            return new Temperature(value);
        }

        static Temperature fromFahrenheit(double value) {
            return fromCelsius((value - 32) * 5 / 9);
        }
    }

    public static void main(String[] args) {
        check(Temperature.fromCelsius(0).equals(Temperature.fromFahrenheit(32)));
        check(Temperature.fromCelsius(-40).equals(Temperature.fromFahrenheit(-40)));
        System.out.println("Lesson 013: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 013 check failed");
        }
    }
}
