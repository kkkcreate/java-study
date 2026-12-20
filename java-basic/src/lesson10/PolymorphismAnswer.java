package lesson10;

import java.util.StringJoiner;

import static support.Check.*;

/** 对照 {@link PolymorphismPractice}。按题号查找解法，运行 main 核对样例。 */
public class PolymorphismAnswer {
    static class Calculator {
        String calculate(int x, int y) {
            return String.valueOf(x * y);
        }
    }

    static class First {
        @Override public String toString() { return "第一页"; }
    }

    static class Second {
        @Override public String toString() { return "第二页"; }
    }

    static class Third {
        @Override public String toString() { return "第三页"; }
    }

    static class Base {}
    static class Sub1 extends Base {}
    static class Sub2 extends Base {}

    // 答案 Java22 重写计算方法
    // 保留父类的乘法。在子类中重写 calculate，返回整数商的字符串。分母为 0 时返回 Error。
    static class Division extends Calculator {
        @Override
        String calculate(int x, int y) {
            return y == 0 ? "Error" : String.valueOf(x / y);
        }
    }

    // 答案 Java23 打印任意对象
    // 用一个方法接收任意引用类型。为便于断言，返回本应打印的文本，遵循对象自己的 toString。
    static String printable(Object value) {
        // 非空时调用实际对象的 toString()，null 会得到字符串 "null"。
        return String.valueOf(value);
    }

    // 答案 Java24 判断实际类型
    // 传入的是 Base、Sub1 或 Sub2 的实例。返回实际类型的简单类名，不能带包名。
    // 先用 instanceof，学完反射后再试不写分支。
    static String className(Base value) {
        // 子类对象也是 Base，先检查具体子类。反射版本只需 return value.getClass().getSimpleName();
        if (value instanceof Sub1) return "Sub1";
        if (value instanceof Sub2) return "Sub2";
        return "Base";
    }

    // 答案 10-B 重写与父类调用
    // 父类提供带编号的标题。在子类中重写 title，调用 super.title() 保留原文本，追加空格和星号。
    static class Row {
        private final String id;
        Row(String id) { this.id = id; }
        String title() { return "行" + id; }
    }

    static class Starred extends Row {
        Starred(String id) { super(id); }

        @Override String title() {
            return super.title() + " *";
        }
    }

    // 答案 10-C 综合 · 扩展展示格式
    // 接收 Row 数组和 Format 接口。依次获取每个对象自己的 title，再交给 format 转换。用逗号连接，空数组返回空串。不要根据具体子类或格式写分支。
    interface Format {
        String apply(String text);
    }

    static String display(Row[] rows, Format format) {
        StringJoiner result = new StringJoiner(",");
        for (Row row : rows) {
            // 运行时选择重写的 title，格式由调用方传入，类似前端传回调。
            result.add(format.apply(row.title()));
        }
        return result.toString();
    }

    // 核对样例
    public static void main(String[] args) {
        test("Java22 重写计算方法", () -> {
            Calculator calc = new Division();
            expect("2", calc.calculate(7, 3));
            expect("-2", calc.calculate(-7, 3));
            expect("Error", calc.calculate(7, 0));
            expect("21", new Calculator().calculate(7, 3));
        });
        test("Java23 打印任意对象", () -> {
            expect("第一页", printable(new First()));
            expect("第二页", printable(new Second()));
            expect("第三页", printable(new Third()));
            expect("任意文本", printable("任意文本"));
        });
        test("Java24 判断实际类型", () -> {
            expect("Base", className(new Base()));
            expect("Sub1", className(new Sub1()));
            expect("Sub2", className(new Sub2()));
        });
        test("10-B 重写与父类调用", () -> {
            Row row = new Starred("07");
            expect("行07 *", row.title());
            expect("行A", new Row("A").title());
        });
        test("10-C 综合 · 扩展展示格式", () -> {
            Row special = new Row("03") {
                @Override String title() { return "置顶"; }
            };
            Row[] input = {new Row("01"), special};
            expect("[行01],[置顶]", display(input, text -> "[" + text + "]"));
            expect("行01!,置顶!", display(input, text -> text + "!"));
            expect("", display(new Row[0], text -> text));
        });
    }
}
