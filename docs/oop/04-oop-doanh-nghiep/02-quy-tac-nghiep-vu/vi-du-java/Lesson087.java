import java.util.List;
import java.util.function.Predicate;

public class Lesson087 {
    record Applicant(long amount, String region) {}

    record Rule(String code, Predicate<Applicant> test) {}

    record Eligibility(List<Rule> rules) {
        List<String> violations(Applicant input) {
            return rules.stream().filter(rule -> !rule.test().test(input)).map(Rule::code).toList();
        }

        boolean isSatisfiedBy(Applicant input) {
            return rules.stream().allMatch(rule -> rule.test().test(input));
        }
    }

    public static void main(String[] args) {
        var eligibility = new Eligibility(List.of(
                new Rule("MINIMUM", applicant -> applicant.amount() >= 100),
                new Rule("REGION", applicant -> applicant.region().equals("LOCAL"))));
        var rejected = new Applicant(80, "REMOTE");
        var accepted = new Applicant(100, "LOCAL");
        var applicants = List.of(rejected, accepted);
        check(eligibility.violations(rejected).equals(List.of("MINIMUM", "REGION")));
        check(applicants.stream().filter(eligibility::isSatisfiedBy).toList()
                .equals(applicants.stream().filter(a -> eligibility.violations(a).isEmpty()).toList()));
        check(eligibility.isSatisfiedBy(accepted));
        System.out.println("Lesson 087: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 087 check failed");
        }
    }
}
