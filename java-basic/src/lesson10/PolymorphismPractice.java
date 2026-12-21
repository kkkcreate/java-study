package lesson10;

import java.util.StringJoiner;

import static support.Check.*;

public class PolymorphismPractice {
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

    // Java22 重写计算方法
    // 保留父类的乘法。在子类中重写 calculate，返回整数商的字符串。分母为 0 时返回 Error。
    static class Division extends Calculator {
        @Override
        String calculate(int x, int y) {
            // TODO
            if (y == 0) {
                return "Error";
            }
            return String.valueOf(x / y);
        }
    }

    // Java23 打印任意对象
    // 用一个方法接收任意引用类型。为便于断言，返回本应打印的文本，遵循对象自己的 toString。
    static String printable(Object value) {
        // TODO 在这里写你的答案
        return String.valueOf(value);
    }

    // Java24 判断实际类型
    // 传入的是 Base、Sub1 或 Sub2 的实例。返回实际类型的简单类名，不能带包名。
    // 先用 instanceof，学完反射后再试不写分支。
    static String className(Base value) {
        // TODO 在这里写你的答案
        return value.getClass().getSimpleName();
//        if (value instanceof Sub1) {
//            return Sub1.class.getSimpleName();
//        }
//
//        if (value instanceof Sub2) {
//            return Sub2.class.getSimpleName();
//        }
//        return Base.class.getSimpleName();
    }

    // 10-B 重写与父类调用
    // 父类提供带编号的标题。在子类中重写 title，调用 super.title() 保留原文本，追加空格和星号。
    static class Row {
        private final String id;
        Row(String id) { this.id = id; }
        String title() { return "行" + id; }
    }

    static class Starred extends Row {
        Starred(String id) { super(id); }

        @Override String title() {
            // TODO
            return super.title() + " *";
        }
    }

    // 10-C 综合 · 扩展展示格式
    // 接收 Row 数组和 Format 接口。依次获取每个对象自己的 title，再交给 format 转换。用逗号连接，空数组返回空串。不要根据具体子类或格式写分支。
    interface Format {
        String apply(String text);
    }

    static String display(Row[] rows, Format format) {
        // TODO
        StringJoiner joiner = new StringJoiner(",");
        for (Row row : rows) {
            joiner.add(format.apply(row.title()));
        }
        return joiner.toString();
    }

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
