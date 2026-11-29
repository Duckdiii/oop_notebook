import java.util.Comparator;
import java.util.List;

public class Lesson022 {
    record Result(String id, int score) {}

    static List<Result> rank(List<Result> results) {
        return results.stream()
                .sorted(Comparator.comparingInt(Result::score).reversed().thenComparing(Result::id))
                .toList();
    }

    public static void main(String[] args) {
        var a = new Result("A", 10);
        var b = new Result("B", 10);
        var c = new Result("C", 9);
        check(rank(List.of(c, b, a)).equals(List.of(a, b, c)));
        check(rank(List.of(a, b, c)).equals(List.of(a, b, c)));
        System.out.println("Lesson 022: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 022 check failed");
        }
    }
}
