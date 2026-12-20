package lesson05;

import java.util.Locale;

import static support.Check.*;

/** 对照 {@link RadixPractice}。按题号查找解法，运行 main 核对样例。 */
public class RadixAnswer {
    // 答案 Java31 进制转换
    // 把十进制非负整数转成二进制字符串，结果不要带 0b 或多余的前导零。
    static String binary(int value) {
        return Integer.toBinaryString(value); // 非负数也可用 Integer.toString(value, 2)。
    }

    // 答案 05-A 二、八、十、十六进制字面量
    // 把源码里的 0b1010、010、10、0x10 分别加上偏移量 offset，按十进制用一个空格连接。请直接使用这四个字面量。
    static String literalValues(int offset) {
        // 0b、前导 0、0x 是源码语法，编译后四个值分别是 10、8、10、16。
        // 若从字符串解析，应写 Integer.parseInt("1010", 2)，带 "0b" 会抛 NumberFormatException。
        // 括号保证每个数都先加偏移量，再拼接。offset 为 1 时得到 "11 9 11 17"。
        return (0b1010 + offset) + " " + (010 + offset) + " "
                + (10 + offset) + " " + (0x10 + offset);
    }

    // 答案 05-B 一次输出三种进制
    // 输入非负 int。用一个空格连接二、八、十六进制文本，字母小写，不带前缀。
    static String representations(int value) {
        return Integer.toBinaryString(value) + " "
                + Integer.toOctalString(value) + " "
                + Integer.toHexString(value);
    }

    // 答案 05-C 从任意进制还原十进制
    // text 是不带前缀的数字串。按传入的 base 还原 int，支持负号与大小写，非法数字抛 NumberFormatException。
    static int decimal(String text, int base) {
        // parseInt 已经会抛题目要求的异常，直接向上传递可以保留出错的输入。
        return Integer.parseInt(text, base);
    }

    // 答案 05-D 任意进制互转
    // 将 source 进制的有符号整数文本转为 target 进制，范围为 2～36，输出字母小写，不保留前导零。
    // 任一进制越界时抛 IllegalArgumentException。注意 Integer.toString 的无效进制会回退为十进制。
    static String convert(String text, int source, int target) {
        // 两边都要校验。目标进制越界时，Integer.toString 会悄悄改用十进制。
        if (source < 2 || source > 36 || target < 2 || target > 36) {
            throw new IllegalArgumentException("进制必须在 2～36 之间");
        }
        int value = Integer.parseInt(text, source);
        return Integer.toString(value, target);
    }

    // 答案 05-E 补码与符号
    // 返回同一个 int 的带符号二进制文本、一个空格和 32 位二进制位串。正数的位串左侧补 0。
    static String signedAndBits(int value) {
        String signed = Integer.toString(value, 2); // -1 表示为 "-1"
        String bits = Integer.toBinaryString(value); // -1 的补码是 32 个 1
        // 正数只保留了有效位。例如 5 是 101，还缺 29 个前导零。
        String padding = "0".repeat(Integer.SIZE - bits.length());
        return signed + " " + padding + bits;
    }

    // 答案 05-F 综合 · CSS 颜色
    // 把三个十进制通道合成 #RRGGBB 文本。每段正好两位，用大写字母，值不在 0～255 时抛 IllegalArgumentException。
    // 试着先分别转换，再尝试格式化输出。
    static String css(int red, int green, int blue) {
        for (int channel : new int[]{red, green, blue}) {
            if (channel < 0 || channel > 255) {
                throw new IllegalArgumentException("颜色通道越界 " + channel);
            }
        }
        // %02X 表示大写十六进制，不足两位时左侧补零。15 → 0F。
        return String.format("#%02X%02X%02X", red, green, blue);
    }

    // 另一种写法。把上面最后的 return 换成 return "#" + hex(red) + hex(green) + hex(blue);
    private static String hex(int channel) {
        String digits = Integer.toHexString(channel).toUpperCase(java.util.Locale.ROOT);
        return digits.length() == 1 ? "0" + digits : digits;
    }

    // 核对样例
    public static void main(String[] args) {
        test("Java31 进制转换", () -> {
            expect("1010", binary(10));
            expect("0", binary(0));
            expect("11111111", binary(255));
        });
        test("05-A 二、八、十、十六进制字面量", () -> {
            expect("10 8 10 16", literalValues(0));
            expect("11 9 11 17", literalValues(1));
        });
        test("05-B 一次输出三种进制", () -> {
            expect("0 0 0", representations(0));
            expect("101010 52 2a", representations(42));
            expect("11111111 377 ff", representations(255));
        });
        test("05-C 从任意进制还原十进制", () -> {
            expect(10, decimal("1010", 2));
            expect(8, decimal("010", 8));
            expect(-31, decimal("-1F", 16));
            expect(35, decimal("z", 36));
            expectThrows(NumberFormatException.class, () -> decimal("128", 8));
        });
        test("05-D 任意进制互转", () -> {
            expect("ff", convert("11111111", 2, 16));
            expect("1000", convert("010", 8, 2));
            expect("-101", convert("-12", 3, 2));
            expect("z", convert("35", 10, 36));
            expectThrows(IllegalArgumentException.class, () -> convert("2", 1, 10));
            expectThrows(IllegalArgumentException.class, () -> convert("1", 2, 37));
        });
        test("05-E 补码与符号", () -> {
            expect("-1 11111111111111111111111111111111", signedAndBits(-1));
            expect("101 00000000000000000000000000000101", signedAndBits(5));
            expect("0 00000000000000000000000000000000", signedAndBits(0));
        });
        test("05-F 综合 · CSS 颜色", () -> {
            expect("00", hex(0));
            expect("0F", hex(15));
            expect("FF", hex(255));
            expect("#00000F", css(0, 0, 15));
            expect("#2A80FF", css(42, 128, 255));
            expect("#FFFFFF", css(255, 255, 255));
            expectThrows(IllegalArgumentException.class, () -> css(0, -1, 0));
            expectThrows(IllegalArgumentException.class, () -> css(0, 0, 256));
        });
    }
}
