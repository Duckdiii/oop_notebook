import java.util.HashMap;
import java.util.Map;

public class Lesson029 {
    static final class Timesheet {
        private final Map<String, Integer> minutesByShift = new HashMap<>();

        void recordShift(String id, int minutes) {
            if (minutes < 0) {
                throw new IllegalArgumentException("Negative duration");
            }
            minutesByShift.put(id, minutes);
        }

        long totalMinutes() {
            return minutesByShift.values().stream().mapToLong(Integer::longValue).sum();
        }
    }

    public static void main(String[] args) {
        var sheet = new Timesheet();
        sheet.recordShift("AM", 90);
        sheet.recordShift("PM", 60);
        check(sheet.totalMinutes() == 150);
        sheet.recordShift("AM", 30);
        check(sheet.totalMinutes() == 90);
        System.out.println("Lesson 029: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 029 check failed");
        }
    }
}
