package lesson04;

import static support.Check.*;

public class TypePractice {
    // Java01 类型转换
    // 把 int 范围内的 double 向零截断，返回整数。试试 -2.9 和 2.9。
    static int truncate(double value) {
        // TODO 在这里写你的答案
        return (int) value;
    }

    // Java03 四舍五入
    // 输入非负小数，个位之后达到 0.5 就进一。假设结果在 int 范围内。
    static int round(double value) {
        // TODO 在这里写你的答案
        return (int) Math.round(value);
    }

    // 04-A 字符和数值
    // 输入一个数字字符，返回它表示的数值。输入保证在字符 0 到 9 之间，不要返回字符编码。
    static int digit(char ch) {
        throw todo(); // TODO 在这里写你的答案
    }

    // 04-B 整数提升和溢出
    // 把宽高的乘积作为 long 返回。宽高都是非负 int，请让乘法本身使用 long。
    static long pixels(int width, int height) {
        throw todo(); // TODO 在这里写你的答案
    }

    // 04-C 包装类与默认值
    // 缺少成绩时传入 null，返回“未填写”。其余情况返回整数加“分”。不能把合法的 0 当作缺失。
    static String scoreLabel(Integer score) {
        throw todo(); // TODO 在这里写你的答案
    }

    // 04-D 值与引用
    // 先把局部参数 amount 加 1，再把加完的数追加到给定的 StringBuilder。不要新建替代对象。
    // 验证调用者的数值变量没有变化，而文本对象发生了变化。
    static void appendNext(int amount, StringBuilder result) {
        throw todo(); // TODO 在这里写你的答案
    }

    // 04-E 综合 · 表单转换
    // 保留学号原文，把分数文本转为 double，按 Java 布尔解析规则读取开关，用局部常量 60 判断及格。
    // 开关为真且及格时返回“学号:通过”，否则返回“学号:待复核”。假设分数文本合法。
    static String review(String id, String rawScore, String enabled) {
        throw todo(); // TODO 在这里写你的答案
    }

    public static void main(String[] args) {
        test("Java01 类型转换", () -> {
            expect(2, truncate(2.9));
            expect(-2, truncate(-2.9));
            expect(0, truncate(0.3));
        });
        test("Java03 四舍五入", () -> {
            expect(9, round(9.49));
            expect(10, round(9.5));
            expect(0, round(0));
        });
        test("04-A 字符和数值", () -> {
            expect(0, digit('0'));
            expect(7, digit('7'));
            expect(9, digit('9'));
        });
        test("04-B 整数提升和溢出", () -> {
            expect(0L, pixels(0, 800));
            expect(307200L, pixels(640, 480));
            expect(2500000000L, pixels(50000, 50000));
        });
        test("04-C 包装类与默认值", () -> {
            expect("未填写", scoreLabel(null));
            expect("0分", scoreLabel(0));
            expect("85分", scoreLabel(85));
        });
        test("04-D 值与引用", () -> {
            int original = 9;
            StringBuilder text = new StringBuilder("页");
            appendNext(original, text);
            expect(9, original);
            expect("页10", text.toString());
            appendNext(0, text);
            expect("页101", text.toString());
        });
        test("04-E 综合 · 表单转换", () -> {
            expect("007:通过", review("007", "60.0", "TRUE"));
            expect("007:待复核", review("007", "59.9", "true"));
            expect("1:待复核", review("1", "100", "1"));
        });
    }
}
