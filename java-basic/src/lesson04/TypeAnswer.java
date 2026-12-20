package lesson04;

import static support.Check.*;

/** 对照 {@link TypePractice}。按题号查找解法，运行 main 核对样例。 */
public class TypeAnswer {
    // 答案 Java01 类型转换
    // 把 int 范围内的 double 向零截断，返回整数。试试 -2.9 和 2.9。
    static int truncate(double value) {
        return (int) value; // 直接舍弃小数部分，-2.9 变成 -2。
    }

    // 答案 Java03 四舍五入
    // 输入非负小数，个位之后达到 0.5 就进一。假设结果在 int 范围内。
    static int round(double value) {
        return (int) Math.round(value); // round(double) 返回 long。
    }

    // 答案 04-A 字符和数值
    // 输入一个数字字符，返回它表示的数值。输入保证在字符 0 到 9 之间，不要返回字符编码。
    static int digit(char ch) {
        // 数字字符的编码连续，减去字符 '0' 的编码即可。
        return ch - '0';
    }

    // 答案 04-B 整数提升和溢出
    // 把宽高的乘积作为 long 返回。宽高都是非负 int，请让乘法本身使用 long。
    static long pixels(int width, int height) {
        // 先转再乘。写成 (long) (width * height) 时，int 乘法可能已经溢出。
        return (long) width * height;
    }

    // 答案 04-C 包装类与默认值
    // 缺少成绩时传入 null，返回“未填写”。其余情况返回整数加“分”。不能把合法的 0 当作缺失。
    static String scoreLabel(Integer score) {
        return score == null ? "未填写" : score + "分";
    }

    // 答案 04-D 值与引用
    // 先把局部参数 amount 加 1，再把加完的数追加到给定的 StringBuilder。不要新建替代对象。
    // 验证调用者的数值变量没有变化，而文本对象发生了变化。
    static void appendNext(int amount, StringBuilder result) {
        amount++;              // 只改变形参副本
        result.append(amount); // 复制的引用仍指向调用者的那个对象
    }

    // 答案 04-E 综合 · 表单转换
    // 保留学号原文，把分数文本转为 double，按 Java 布尔解析规则读取开关，用局部常量 60 判断及格。
    // 开关为真且及格时返回“学号:通过”，否则返回“学号:待复核”。假设分数文本合法。
    static String review(String id, String rawScore, String enabled) {
        final int PASS_SCORE = 60;
        double score = Double.parseDouble(rawScore);
        // "TRUE" 会被解析成 true，"1" 则是 false。学号不能转成整数，否则会丢前导零。
        boolean active = Boolean.parseBoolean(enabled);
        return id + (active && score >= PASS_SCORE ? ":通过" : ":待复核");
    }

    // 核对样例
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
