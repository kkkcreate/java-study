package lesson18;

import java.io.IOException;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static java.nio.charset.StandardCharsets.UTF_8;
import static support.Check.*;

/** 对照 {@link AnnotationPractice}。按题号查找解法，运行 main 核对样例。 */
public class AnnotationAnswer {
    static class OtherForm {
        @Required public String email = "";
    }

    // 答案 加练 1 定义必填标记
    // 让 @Required 只用于字段，且能在运行时读取。在 Form 的 name 上标记它，备注 memo 保持可选。
    @Target(ElementType.FIELD)
    @Retention(RetentionPolicy.RUNTIME) // CLASS 会写进字节码，但运行时反射读不到。
    @interface Required {}

    static class Form {
        @Required public String name;
        public String memo;

        Form(String name, String memo) {
            this.name = name;
            this.memo = memo;
        }
    }

    // 答案 加练 2 执行必填校验
    // 遍历对象所有 public 字段。带 @Required 的字符串为 null 或空白就返回 false，其他情况返回 true。
    // 不要写死字段名称。尝试给 memo 也加上标记，看哪些测试会失败。
    static boolean valid(Object form) throws IllegalAccessException {
        for (Field field : form.getClass().getFields()) {
            if (field.getType() != String.class || !field.isAnnotationPresent(Required.class)) {
                continue;
            }
            String value = (String) field.get(form);
            if (value == null || value.isBlank()) return false;
        }
        return true;
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.FIELD)
    @interface Limit {
        int min() default 0;
        int max() default 100;
    }

    static class Result {
        @Limit(min = 60) public int exam;
        @Limit public int lab;
        public int serial = 1000;

        Result(int exam, int lab) {
            this.exam = exam;
            this.lab = lab;
        }
    }

    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.TYPE)
    @interface Section { String value(); }

    @Section("成绩")
    static class BaseView {}
    static class ChildView extends BaseView {}

    // 答案 18-A 参数与默认值
    // 遍历 public 字段。带 @Limit 的 int 低于 min 或高于 max 时记录字段名，忽略未标注字段。结果按字段名排序。
    static List<String> invalid(Object row) throws IllegalAccessException {
        List<String> errors = new ArrayList<>();
        for (Field field : row.getClass().getFields()) {
            Limit rule = field.getAnnotation(Limit.class);
            if (rule == null || field.getType() != int.class) continue;
            int value = field.getInt(row);
            // 反射得到的注解已包含默认值。两端都允许取等号。
            if (value < rule.min() || value > rule.max()) {
                errors.add(field.getName());
            }
        }
        Collections.sort(errors);
        return errors;
    }

    // 答案 18-B 继承与直接声明
    // 返回类型上 @Section 的 value。inherit 为真时允许继承父类标记，为假时只看当前类。无标记返回空串。
    static String section(Class<?> type, boolean inherit) {
        // @Inherited 让 getAnnotation 可以沿父类查找。Declared 只检查本类。
        Section mark = inherit ? type.getAnnotation(Section.class)
                               : type.getDeclaredAnnotation(Section.class);
        return mark == null ? "" : mark.value();
    }

    // 答案 18-C 可重复注解与方法定位
    // 按名称获得 AnnotationDemo.Controller 上的无参公开方法，按声明顺序返回所有 @Tag 的值。没有标签时返回空列表。
    static List<String> labels(String method) throws NoSuchMethodException {
        var action = AnnotationDemo.Controller.class.getMethod(method);
        List<String> values = new ArrayList<>();
        // getAnnotationsByType 会展开 @Repeatable 对应的容器，保留声明顺序。
        for (AnnotationDemo.Tag tag : action.getAnnotationsByType(AnnotationDemo.Tag.class)) {
            values.add(tag.value());
        }
        return values;
    }

    // 答案 18-D 综合 · 从文件到注解校验
    // 读取 UTF-8 报名表，每行应为“姓名,考试分,实验分”，不含带引号的逗号。忽略空行，去掉各列首尾空白，跳过列数不对和分数非整数的行。
    // 构造 Form 和 Result，复用本章 valid 与 invalid 过滤数据。按原顺序返回通过校验的姓名。成绩范围只从注解读取。
    static List<String> accepted(Path file) throws IOException, IllegalAccessException {
        List<String> names = new ArrayList<>();
        for (String line : Files.readAllLines(file, UTF_8)) {
            if (line.isBlank()) continue;
            String[] columns = line.split(",", -1); // 保留最后一列为空的情形
            if (columns.length != 3) continue;
            Form form = new Form(columns[0].strip(), null);
            if (!valid(form)) continue;
            try {
                int exam = Integer.parseInt(columns[1].strip());
                int lab = Integer.parseInt(columns[2].strip());
                Result result = new Result(exam, lab);
                if (invalid(result).isEmpty()) names.add(form.name);
            } catch (NumberFormatException ignored) {
                // 只跳过本行的格式错误，文件和反射错误留给调用方处理。
            }
        }
        return names;
    }

    // 核对样例
    public static void main(String[] args) {
        test("加练 1 定义必填标记", () -> {
            Target target = Required.class.getAnnotation(Target.class);
            expect(RetentionPolicy.RUNTIME, Required.class.getAnnotation(Retention.class).value());
            expect(new ElementType[]{ElementType.FIELD}, target.value());
            expect(true, Form.class.getField("name").isAnnotationPresent(Required.class));
            expect(false, Form.class.getField("memo").isAnnotationPresent(Required.class));
        });
        test("加练 2 执行必填校验", () -> {
            expect(true, valid(new Form("小林", null)));
            expect(false, valid(new Form("  ", "已备注")));
            expect(false, valid(new Form(null, "小周")));
            expect(false, valid(new OtherForm()));
        });
        test("18-A 参数与默认值", () -> {
            expect(List.of(), invalid(new Result(60, 100)));
            expect(List.of("exam", "lab"), invalid(new Result(59, 101)));
            expect(List.of("lab"), invalid(new Result(100, -1)));
        });
        test("18-B 继承与直接声明", () -> {
            expect("成绩", section(BaseView.class, false));
            expect("成绩", section(ChildView.class, true));
            expect("", section(ChildView.class, false));
            expect("", section(Object.class, true));
        });
        test("18-C 可重复注解与方法定位", () -> {
            expect(List.of("查询", "统计"), labels("list"));
            expect(List.of(), labels("toString"));
            expectThrows(NoSuchMethodException.class, () -> labels("missing"));
        });
        test("18-D 综合 · 从文件到注解校验", () -> {
            Path file = Files.createTempFile("results-", ".csv");
            try {
                Files.writeString(file, " 小林 ,60,0\n,88,70\n错行\n小杨,85,\n小王,x,1\n小周,100,100\n小何,59,90\n");
                expect(List.of("小林", "小周"), accepted(file));
                Files.writeString(file, "\n小明,90,101\n");
                expect(List.of(), accepted(file));
            } finally {
                Files.deleteIfExists(file);
            }
        });
    }
}
