import java.util.List;
import java.util.Optional;

public class Lesson047 {
    record OrderInput(List<Integer> quantities, List<String> invalidRows) {}

    interface Rule {
        Optional<String> violation(OrderInput input);
    }

    static List<String> validate(OrderInput input, List<Rule> rules) {
        return rules.stream().flatMap(rule -> rule.violation(input).stream()).toList();
    }

    public static void main(String[] args) {
        Rule nonEmpty = input -> input.quantities().isEmpty()
                ? Optional.of("EMPTY_ORDER") : Optional.empty();
        Rule validRows = input -> input.invalidRows().isEmpty()
                && input.quantities().stream().allMatch(quantity -> quantity > 0)
                ? Optional.empty() : Optional.of("INVALID_LINE");
        var rules = List.of(nonEmpty, validRows);
        check(validate(new OrderInput(List.of(), List.of("broken input")), rules)
                .equals(List.of("EMPTY_ORDER", "INVALID_LINE")));
        check(validate(new OrderInput(List.of(2), List.of()), rules).isEmpty());
        System.out.println("Lesson 047: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 047 check failed");
        }
    }
}
