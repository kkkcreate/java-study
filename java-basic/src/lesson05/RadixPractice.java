package lesson05;

import java.util.Locale;

import static support.Check.*;

public class RadixPractice {
    // Java31 进制转换
    // 把十进制非负整数转成二进制字符串，结果不要带 0b 或多余的前导零。
    static String binary(int value) {
        // TODO 在这里写你的答案
//        return Integer.toString(value, 2);
        return Integer.toBinaryString(value);
    }

    // 05-A 二、八、十、十六进制字面量
    // 把源码里的 0b1010、010、10、0x10 分别加上偏移量 offset，按十进制用一个空格连接。请直接使用这四个字面量。
    static String literalValues(int offset) {
        // TODO 在这里写你的答案
//        int a = Integer.parseInt("1010", 2) + offset;
//        int b = Integer.parseInt("010", 8) + offset;
//        int c = Integer.parseInt("10", 10) + offset;
//        int d = Integer.parseInt("10", 16) + offset;
//        return a + " " + b + " " + c + " " + d;
        return (0b1010 + offset) + " " + (010 + offset) + " " + (10 + offset) + " " + (0x10 + offset);
    }

    // 05-B 一次输出三种进制
    // 输入非负 int。用一个空格连接二、八、十六进制文本，字母小写，不带前缀。
    static String representations(int value) {
//        return Integer.toBinaryString(value) + " " + Integer.toOctalString(value) + " " + Integer.toHexString(value);
        return Integer.toString(value, 2) + " " + Integer.toString(value, 8) + " " + Integer.toString(value, 16); // TODO 在这里写你的答案
    }

    // 05-C 从任意进制还原十进制
    // text 是不带前缀的数字串。按传入的 base 还原 int，支持负号与大小写，非法数字抛 NumberFormatException。
    static int decimal(String text, int base) {
        // TODO 在这里写你的答案
//        try {
//            return Integer.parseInt(text, base);
//        } catch(NumberFormatException e) {
//            throw new NumberFormatException();
//        }
        return Integer.parseInt(text, base);
    }

    // 05-D 任意进制互转
    // 将 source 进制的有符号整数文本转为 target 进制，范围为 2～36，输出字母小写，不保留前导零。
    // 任一进制越界时抛 IllegalArgumentException。注意 Integer.toString 的无效进制会回退为十进制。
    static String convert(String text, int source, int target) {
         if (source < 2 || source > 36 || target < 2 || target > 36) {
             throw new IllegalArgumentException();
         }// TODO 在这里写你的答案

        return Integer.toString(Integer.parseInt(text, source), target);
    }

    // 05-E 补码与符号
    // 返回同一个 int 的带符号二进制文本、一个空格和 32 位二进制位串。正数的位串左侧补 0。
    static String signedAndBits(int value) {
        // TODO 在这里写你的答案
        String v1 = Integer.toString(value, 2);
        String v2 = Integer.toBinaryString(value);
        String z = "0".repeat(32 - v2.length());
        return v1 + " " + z + v2;
    }

    // 05-F 综合 · CSS 颜色
    // 把三个十进制通道合成 #RRGGBB 文本。每段正好两位，用大写字母，值不在 0～255 时抛 IllegalArgumentException。
    // 试着先分别转换，再尝试格式化输出。
    static String css(int red, int green, int blue) {
        // TODO 在这里写你的答案
        if (red < 0 || red > 255 || green < 0 || green > 255 || blue < 0 || blue > 255) {
            throw new IllegalArgumentException();
        }

//        String r = Integer.toHexString(red).toUpperCase(Locale.ROOT);
//        String g = Integer.toHexString(green).toUpperCase(Locale.ROOT);
//        String b = Integer.toHexString(blue).toUpperCase(Locale.ROOT);

//        String r = Integer.toString(red, 16).toUpperCase(Locale.ROOT);
//        String g = Integer.toString(green, 16).toUpperCase(Locale.ROOT);
//        String b = Integer.toString(blue, 16).toUpperCase(Locale.ROOT);

//        String formatR = r.length() > 1 ? r : "0" + r;
//        String formatG = g.length() > 1 ? g : "0" + g;
//        String formatB = b.length() > 1 ? b : "0" + b;
//        return "#" + formatR + formatG + formatB;
        return String.format("#%02X%02X%02X", red, green, blue);
    }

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
            expect("#00000F", css(0, 0, 15));
            expect("#2A80FF", css(42, 128, 255));
            expect("#FFFFFF", css(255, 255, 255));
            expectThrows(IllegalArgumentException.class, () -> css(0, -1, 0));
            expectThrows(IllegalArgumentException.class, () -> css(0, 0, 256));
        });
    }
}
