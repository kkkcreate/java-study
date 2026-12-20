package support;

import java.util.Arrays;
import java.util.Objects;

/** 自测工具。未填写的题会跳过，填错时会在堆栈中指出题号和出错的行。 */
public final class Check {
    private Check() {}

    @FunctionalInterface
    public interface Task {
        void run() throws Exception;
    }

    private static final class Pending extends RuntimeException {
        private static final long serialVersionUID = 1L;
    }

    public static RuntimeException todo() {
        return new Pending();
    }

    public static void test(String title, Task task) {
        String selected = System.getProperty("study.exercise", "");
        if (!selected.isEmpty() && !title.startsWith(selected + " ")) {
            return;
        }
        try {
            task.run();
            System.out.println("通过    " + title);
        } catch (Pending pending) {
            System.out.println("待完成  " + title);
        } catch (Exception | AssertionError error) {
            String help = "查看本题参考答案  bash java-basic/run.sh answer \"" + title + "\"";
            throw new AssertionError(title + "  " + error.getMessage() + "\n" + help, error);
        }
    }

    public static void expect(Object expected, Object actual) {
        if (!Objects.deepEquals(expected, actual)) {
            throw new AssertionError("期望 " + display(expected) + "，实际 " + display(actual));
        }
    }

    /** 验证异常类型，同时让还没写的题保持“待完成”。 */
    public static <T extends Exception> T expectThrows(Class<T> type, Task action) {
        try {
            action.run();
        } catch (Pending pending) {
            throw pending;
        } catch (Exception error) {
            if (type.isInstance(error)) {
                return type.cast(error);
            }
            throw new AssertionError("期望 " + type.getSimpleName() + "，实际 " + error, error);
        }
        throw new AssertionError("应抛出 " + type.getSimpleName() + "，实际正常返回");
    }

    private static String display(Object value) {
        String wrapped = Arrays.deepToString(new Object[]{value});
        return wrapped.substring(1, wrapped.length() - 1);
    }

    public static void close(double expected, double actual) {
        if (Double.compare(expected, actual) != 0 && !(Math.abs(expected - actual) < 1e-8)) {
            throw new AssertionError("期望约为 " + expected + "，实际 " + actual);
        }
    }
}
