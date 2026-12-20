package lesson17;

import java.util.List;

import static support.Check.*;

public class ReflectionPractice {
    static class Form {
        public String id = "007";
        public int score = 85;
    }

    // 加练 按名称读取表单
    // 用反射读取任意对象的指定 public 字段，保留原类型。字段不存在时向调用者抛出 NoSuchFieldException。
    // 不能对字段名逐个写 if。
    static Object read(Object bean, String fieldName) throws ReflectiveOperationException {
        throw todo(); // TODO 在这里写你的答案
    }

    static class Identity {
        public String id;
        public static final String SOURCE = "import";
    }

    static class Submission extends Identity {
        public int score;
        private final int initialScore;

        public Submission(String id, int score) {
            this.id = id;
            this.score = score;
            initialScore = score;
        }

        public boolean passed(int threshold) { return score >= threshold; }
        public boolean passed(String ignored) { return false; }
        public int add(int increment) { return score + increment; }
    }

    // 17-A 字段来源与筛选
    // 列出该类和父类的所有 public 实例字段，跳过静态字段和私有字段，结果按名字排序。
    static List<String> fields(Class<?> type) {
        throw todo(); // TODO 在这里写你的答案
    }

    // 17-B 构造、赋值与异常
    // 通过指定类型的 public 构造器 (String, int) 创建对象，然后把 public int 字段 score 改为传入的分数。构造时分数先传 0。没有该构造器时向外抛 NoSuchMethodException。
    static Object bind(Class<?> type, String id, int score) throws ReflectiveOperationException {
        throw todo(); // TODO 在这里写你的答案
    }

    // 17-C 综合 · 动态调用
    // 在给定对象上按名称查找接收一个 int 的公开方法并调用，返回结果。不要误选同名 String 参数的方法。找不到方法时保留原异常。
    static Object call(Object target, String method, int value) throws ReflectiveOperationException {
        throw todo(); // TODO 在这里写你的答案
    }

    // 17-D 读取本类声明
    // 按名称读取目标类自己声明的字段，包括练习对象的 private 字段。若字段只声明在父类，抛 NoSuchFieldException。
    static Object declared(Object target, String name) throws ReflectiveOperationException {
        throw todo(); // TODO 在这里写你的答案
    }

    public static void main(String[] args) {
        test("加练 按名称读取表单", () -> {
            Form form = new Form();
            expect("007", read(form, "id"));
            expect(85, read(form, "score"));
            try {
                read(form, "missing");
                throw new AssertionError("应让调用方知道字段不存在");
            } catch (NoSuchFieldException expected) {
                // 符合约定
            }
        });
        test("17-A 字段来源与筛选", () -> {
            expect(List.of("id", "score"), fields(Submission.class));
            expect(List.of("id"), fields(Identity.class));
            expect(List.of(), fields(Object.class));
        });
        test("17-B 构造、赋值与异常", () -> {
            Submission row = (Submission) bind(Submission.class, "005", 96);
            expect("005", row.id);
            expect(96, row.score);
            expect(0, row.initialScore);
            expectThrows(NoSuchMethodException.class, () -> bind(Form.class, "002", 0));
        });
        test("17-C 综合 · 动态调用", () -> {
            var row = new Submission("001", 68);
            expect(true, call(row, "passed", 60));
            expect(false, call(row, "passed", 70));
            expect(73, call(row, "add", 5));
            expectThrows(NoSuchMethodException.class, () -> call(row, "unknown", 1));
        });
        test("17-D 读取本类声明", () -> {
            var row = new Submission("008", 81);
            expect(81, declared(row, "initialScore"));
            expectThrows(NoSuchFieldException.class, () -> declared(row, "id"));
        });
    }
}
