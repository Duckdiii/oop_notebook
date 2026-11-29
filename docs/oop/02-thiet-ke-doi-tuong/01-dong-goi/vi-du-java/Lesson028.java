import java.util.ArrayList;
import java.util.List;

public class Lesson028 {
    record Member(String name) {}

    record Roster(List<Member> members) {
        Roster {
            members = List.copyOf(members);
        }
    }

    public static void main(String[] args) {
        var source = new ArrayList<>(List.of(new Member("An")));
        var roster = new Roster(source);
        source.set(0, new Member("Binh"));
        check(roster.members().equals(List.of(new Member("An"))));
        rejects(UnsupportedOperationException.class, () -> roster.members().clear());
        System.out.println("Lesson 028: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 028 check failed");
        }
    }

    private static void rejects(Class<? extends RuntimeException> expected, Runnable action) {
        try {
            action.run();
        } catch (RuntimeException error) {
            if (expected.isInstance(error)) {
                return;
            }
            throw error;
        }
        throw new AssertionError("Expected " + expected.getSimpleName());
    }
}
