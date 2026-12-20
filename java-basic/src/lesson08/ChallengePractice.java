package lesson08;

import java.util.Scanner;

import static support.Check.*;

public class ChallengePractice {
    // 闯关 1 折纸
    // 纸的初始厚度是 0.1 毫米。每折一次厚度翻倍，至少折几次才能达到目标高度（米）？
    static int folds(double meters) {
        throw todo(); // TODO 在这里写你的答案
    }

    // 闯关 2 回文数
    // 判断整数的十进制数字正反读是否相同。负数按非回文处理。
    static boolean palindrome(int n) {
        throw todo(); // TODO 在这里写你的答案
    }

    // 闯关 3 商和余数
    // 不使用乘、除、取余运算符。给非负被除数和正除数，按“商 余数”返回。
    static String divide(int value, int divisor) {
        throw todo(); // TODO 在这里写你的答案
    }

    // 闯关 4 逢七必过
    // 为 1 到 100 的报数写单步方法。数字含 7 或是 7 的倍数时返回“过”，否则返回原数字文本。
    // 自测后用 for 从 1 调用到 100，打印整轮结果。
    static String call(int n) {
        throw todo(); // TODO 在这里写你的答案
    }

    // 闯关 5 整数平方根
    // 输入大于等于 2 的整数，不调用 Math.sqrt，求平方根的整数部分。小心乘法溢出。
    static int floorSqrt(int n) {
        throw todo(); // TODO 在这里写你的答案
    }

    // 闯关 6 检查质数
    // 复用 Java14 的方法（可把它改为 public）或重新实现，并区分 1、2 与平方数。
    static boolean prime(int n) {
        throw todo(); // TODO 在这里写你的答案
    }

    // 闯关 7 猜数
    // 目标为 1 到 100。依次读取猜测，用空格连接“大了”“小了”“猜中”，猜中立即停止。
    // 为便于复测，目标由参数传入。完成后尝试用 Random 生成目标并接入键盘。
    static String guess(int target, Scanner input) {
        throw todo(); // TODO 在这里写你的答案
    }

    // 08-A 综合 · 有限次数猜数
    // 从输入逐个读整数。范围外的猜测不计次数，1～100 内的最多猜 limit 次，猜中立刻返回“命中/次数”。次数用尽或输入结束返回“结束/有效次数”。limit 为非负数。
    static String limited(int target, int limit, Scanner input) {
        throw todo(); // TODO 在这里写你的答案
    }

    public static void main(String[] args) {
        test("闯关 1 折纸", () -> {
            expect(0, folds(0.0001));
            expect(1, folds(0.0002));
            expect(27, folds(8844.43));
        });
        test("闯关 2 回文数", () -> {
            expect(true, palindrome(0));
            expect(true, palindrome(1221));
            expect(false, palindrome(10));
            expect(false, palindrome(-121));
        });
        test("闯关 3 商和余数", () -> {
            expect("3 1", divide(10, 3));
            expect("0 2", divide(2, 7));
            expect("2 0", divide(6, 3));
        });
        test("闯关 4 逢七必过", () -> {
            expect("过", call(14));
            expect("过", call(17));
            expect("过", call(71));
            expect("100", call(100));
        });
        test("闯关 5 整数平方根", () -> {
            expect(1, floorSqrt(2));
            expect(5, floorSqrt(25));
            expect(5, floorSqrt(35));
            expect(46340, floorSqrt(Integer.MAX_VALUE));
        });
        test("闯关 6 检查质数", () -> {
            expect(false, prime(1));
            expect(true, prime(2));
            expect(true, prime(31));
            expect(false, prime(121));
        });
        test("闯关 7 猜数", () -> {
            expect("大了 小了 猜中", guess(42, new Scanner("60 20 42 1")));
            expect("猜中", guess(1, new Scanner("1")));
            expect("小了", guess(100, new Scanner("99")));
        });
        test("08-A 综合 · 有限次数猜数", () -> {
            expect("命中/2", limited(7, 2, new Scanner("0 101 8 7 9")));
            expect("结束/1", limited(7, 1, new Scanner("8 7")));
            expect("结束/0", limited(20, 0, new Scanner("20")));
            expect("结束/1", limited(10, 3, new Scanner("9")));
        });
    }
}
