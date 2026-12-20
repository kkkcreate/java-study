package lesson18;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Field;

public class AnnotationDemo {
    // 只允许标在字段上。RUNTIME 让反射在程序运行时也能读到它。
    @Target(ElementType.FIELD)
    @Retention(RetentionPolicy.RUNTIME)
    @interface Range {
        int min() default 0;
        int max();
    }

    static class ScoreForm {
        public String id;
        @Range(max = 100)
        public int score;

        ScoreForm(String id, int score) {
            this.id = id;
            this.score = score;
        }

        @Override
        public String toString() {
            return id + " 得分 " + score;
        }
    }

    // 注解只描述规则。这里才是读取规则、执行校验的代码。
    static boolean valid(ScoreForm form) throws IllegalAccessException {
        for (Field field : ScoreForm.class.getFields()) {
            Range range = field.getAnnotation(Range.class);
            if (range == null) {
                continue;
            }
            int value = field.getInt(form);
            if (value < range.min() || value > range.max()) {
                return false;
            }
        }
        return true;
    }

    // @Documented 让标记出现在生成的 API 文档中。@Inherited 只影响类沿父类链的查找。
    @Documented
    @Inherited
    @Target(ElementType.TYPE)
    @Retention(RetentionPolicy.RUNTIME)
    @interface Module {
        String value();
        int version() default 1;
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.METHOD)
    @Repeatable(Tags.class)
    @interface Tag { String value(); }

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.METHOD)
    @interface Tags { Tag[] value(); }

    // 省略 @Retention 时默认 CLASS。SOURCE 注解仅在编译期间保留。
    // 这两类注解都不能通过运行时反射读到。
    @Retention(RetentionPolicy.SOURCE)
    @interface SourceNote {}
    @interface CompiledNote {}

    @Module("学生")
    @SourceNote
    @CompiledNote
    static class Controller {
        @Deprecated(since = "1.0")
        String oldTitle() { return "旧标题"; }

        @Tag("查询")
        @Tag("统计")
        public void list() {}
    }

    static class ReportController extends Controller {}

    @SuppressWarnings("deprecation")
    static void metadata() {
        Module module = ReportController.class.getAnnotation(Module.class);
        System.out.println("继承的模块 " + module.value() + "，默认版本 " + module.version());
        System.out.println("子类直接声明 " + ReportController.class.getDeclaredAnnotation(Module.class));
        System.out.println("源码标记 " + Controller.class.getAnnotation(SourceNote.class));
        System.out.println("字节码标记 " + Controller.class.getAnnotation(CompiledNote.class));
        try {
            var method = Controller.class.getMethod("list");
            for (Tag tag : method.getAnnotationsByType(Tag.class)) {
                System.out.println("重复标记 " + tag.value());
            }
            System.out.println("兼容调用 " + new Controller().oldTitle());
        } catch (NoSuchMethodException error) {
            throw new IllegalStateException(error);
        }
    }

    public static void main(String[] args) throws IllegalAccessException {
        metadata();
        for (int score : new int[]{-1, 0, 85, 100, 101}) {
            ScoreForm form = new ScoreForm("001", score);
            System.out.println(form + "，校验通过 " + valid(form));
        }
        // 自测  把 max 改成 90 再运行。然后改成 RetentionPolicy.CLASS，解释为什么 101 也通过了。
        // @Override 让编译器检查重写，@Deprecated 标记旧 API，@SuppressWarnings 用于局部抑制指定警告。
    }
}
