import java.util.Locale;

public class RunLessons {
    public static void main(String[] args) throws ReflectiveOperationException {
        for (int lesson = 1; lesson <= 100; lesson++) {
            String name = String.format(Locale.ROOT, "Lesson%03d", lesson);
            Class.forName(name).getMethod("main", String[].class).invoke(null, (Object) args);
        }
        System.out.println("100 Java lessons passed");
    }
}
