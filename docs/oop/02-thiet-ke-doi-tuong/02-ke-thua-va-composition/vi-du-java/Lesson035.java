public class Lesson035 {
    static class Formatter {
        String describe(Object value) {
            return "base:" + value;
        }
    }

    static final class DetailedFormatter extends Formatter {
        @Override
        String describe(Object value) {
            return "object:" + value;
        }

        String describe(String value) {
            return "string:" + value;
        }
    }

    public static void main(String[] args) {
        var formatter = new DetailedFormatter();
        Formatter baseView = formatter;
        check(baseView.describe("x").equals("object:x"));
        check(formatter.describe("x").equals("string:x"));
        check(formatter.describe((Object) "x").equals("object:x"));
        System.out.println("Lesson 035: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 035 check failed");
        }
    }
}
