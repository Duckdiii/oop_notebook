public class Lesson007 {
    record Point(int x, int y) {
        Point translate(int dx, int dy) {
            return new Point(Math.addExact(x, dx), Math.addExact(y, dy));
        }
    }

    public static void main(String[] args) {
        var original = new Point(2, 3);
        var moved = original.translate(-1, 4);
        check(original.equals(new Point(2, 3)));
        check(moved.equals(new Point(1, 7)));
        System.out.println("Lesson 007: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 007 check failed");
        }
    }
}
