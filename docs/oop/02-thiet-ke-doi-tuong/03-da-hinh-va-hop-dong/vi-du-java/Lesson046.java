import java.util.Comparator;
import java.util.List;

public class Lesson046 {
    record Entry(String id, int score) implements Comparable<Entry> {
        @Override
        public int compareTo(Entry other) {
            int byId = id.compareTo(other.id);
            return byId != 0 ? byId : Integer.compare(score, other.score);
        }
    }

    public static void main(String[] args) {
        var high = new Entry("A", Integer.MAX_VALUE);
        var low = new Entry("B", Integer.MIN_VALUE);
        var tied = new Entry("C", Integer.MAX_VALUE);
        var items = List.of(tied, high, low);
        check(items.stream().sorted().toList().equals(List.of(high, low, tied)));
        var byScore = Comparator.comparingInt(Entry::score).thenComparing(Entry::id);
        check(items.stream().sorted(byScore).toList().equals(List.of(low, high, tied)));
        System.out.println("Lesson 046: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 046 check failed");
        }
    }
}
