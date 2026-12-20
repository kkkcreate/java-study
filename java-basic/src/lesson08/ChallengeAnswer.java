package lesson08;

import java.util.Random;
import java.util.Scanner;
import java.util.StringJoiner;

import static support.Check.*;

/** 对照 {@link ChallengePractice}。按题号查找解法，运行 main 核对样例。 */
public class ChallengeAnswer {
    // 答案 闯关 1 折纸
    // 纸的初始厚度是 0.1 毫米。每折一次厚度翻倍，至少折几次才能达到目标高度（米）？
    static int folds(double meters) {
        double thickness = 0.0001; // 0.1 毫米换成米
        int count = 0;
        while (thickness < meters) {
            thickness *= 2;
            count++;
        }
        return count;
    }

    // 答案 闯关 2 回文数
    // 判断整数的十进制数字正反读是否相同。负数按非回文处理。
    static boolean palindrome(int n) {
        if (n < 0) return false;
        int remaining = n;
        long reversed = 0; // 反转后的数字可能比 int 最大值更大。
        while (remaining > 0) {
            reversed = reversed * 10 + remaining % 10;
            remaining /= 10;
        }
        return reversed == n;
    }

    // 答案 闯关 3 商和余数
    // 不使用乘、除、取余运算符。给非负被除数和正除数，按“商 余数”返回。
    static String divide(int value, int divisor) {
        // 每减去一份除数，商就增一。最后剩下的值一定比除数小。
        int quotient = 0;
        while (value >= divisor) {
            value -= divisor;
            quotient++;
        }
        return quotient + " " + value;
    }

    // 答案 闯关 4 逢七必过
    // 为 1 到 100 的报数写单步方法。数字含 7 或是 7 的倍数时返回“过”，否则返回原数字文本。
    // 自测后用 for 从 1 调用到 100，打印整轮结果。
    static String call(int n) {
        String text = Integer.toString(n);
        return n % 7 == 0 || text.contains("7") ? "过" : text;
    }

    static void playRound() {
        for (int n = 1; n <= 100; n++) {
            System.out.println(call(n));
        }
    }

    // 答案 闯关 5 整数平方根
    // 输入大于等于 2 的整数，不调用 Math.sqrt，求平方根的整数部分。小心乘法溢出。
    static int floorSqrt(int n) {
        int root = 0;
        while ((long) (root + 1) * (root + 1) <= n) {
            root++;
        }
        return root;
    }

    // 答案 闯关 6 检查质数
    // 复用 Java14 的方法（可把它改为 public）或重新实现，并区分 1、2 与平方数。
    static boolean prime(int n) {
        if (n < 2) return false;
        for (int factor = 2; factor <= n / factor; factor++) {
            // <= 可以检查到 121 的因子 11，除法写法也不会导致乘法溢出。
            if (n % factor == 0) return false;
        }
        return true;
    }

    // 答案 闯关 7 猜数
    // 目标为 1 到 100。依次读取猜测，用空格连接“大了”“小了”“猜中”，猜中立即停止。
    // 为便于复测，目标由参数传入。完成后尝试用 Random 生成目标并接入键盘。
    static String guess(int target, Scanner input) {
        StringJoiner hints = new StringJoiner(" ");
        while (input.hasNextInt()) {
            int value = input.nextInt();
            if (value == target) {
                hints.add("猜中");
                break;
            }
            hints.add(value > target ? "大了" : "小了");
        }
        return hints.toString();
    }

    // 答案 08-A 综合 · 有限次数猜数
    // 从输入逐个读整数。范围外的猜测不计次数，1～100 内的最多猜 limit 次，猜中立刻返回“命中/次数”。次数用尽或输入结束返回“结束/有效次数”。limit 为非负数。
    static String limited(int target, int limit, Scanner input) {
        int used = 0;
        while (used < limit && input.hasNextInt()) {
            int value = input.nextInt();
            if (value < 1 || value > 100) continue;
            used++;
            if (value == target) return "命中/" + used;
        }
        return "结束/" + used;
    }

    // 核对样例
    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("round")) {
            playRound();
            return;
        }
        if (args.length > 0 && args[0].equals("guess")) {
            int target = new Random().nextInt(100) + 1;
            Scanner input = new Scanner(System.in);
            System.out.println("猜一个 1～100 的整数");
            while (input.hasNextInt()) {
                int value = input.nextInt();
                System.out.println(value == target ? "猜中" : value > target ? "大了" : "小了");
                if (value == target) break;
            }
            return;
        }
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
