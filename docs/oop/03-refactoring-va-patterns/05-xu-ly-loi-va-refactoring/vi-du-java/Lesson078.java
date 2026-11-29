import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class Lesson078 {
    record PartnerDto(int version, String date) {}

    record Reservation(LocalDate startsOn) {}

    static Reservation map(PartnerDto dto) {
        var format = switch (dto.version()) {
            case 1 -> DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
            case 2 -> DateTimeFormatter.ISO_LOCAL_DATE;
            default -> throw new IllegalArgumentException("Unsupported version");
        };
        return new Reservation(LocalDate.parse(dto.date(), format));
    }

    public static void main(String[] args) {
        check(map(new PartnerDto(1, "15/02/2026")).equals(map(new PartnerDto(2, "2026-02-15"))));
        rejects(DateTimeParseException.class, () -> map(new PartnerDto(1, "30/02/2026")));
        System.out.println("Lesson 078: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 078 check failed");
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
