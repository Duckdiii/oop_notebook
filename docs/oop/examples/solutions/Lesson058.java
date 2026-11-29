import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lesson058 {
    static int clusters(List<Set<String>> fieldsByMethod) {
        var seen = new HashSet<Integer>();
        int count = 0;
        for (int start = 0; start < fieldsByMethod.size(); start++) {
            if (!seen.add(start)) {
                continue;
            }
            count++;
            var pending = new ArrayDeque<Integer>();
            pending.push(start);
            while (!pending.isEmpty()) {
                int current = pending.pop();
                for (int next = 0; next < fieldsByMethod.size(); next++) {
                    if (!Collections.disjoint(fieldsByMethod.get(current), fieldsByMethod.get(next))
                            && seen.add(next)) {
                        pending.push(next);
                    }
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        check(clusters(List.of(Set.of("subtotal", "tax"), Set.of("tax", "region"),
                Set.of("region"), Set.of("recipient"), Set.of("recipient", "channel"))) == 2);
        check(clusters(List.of()) == 0);
        System.out.println("Lesson 058: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 058 check failed");
        }
    }
}
