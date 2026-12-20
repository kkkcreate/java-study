package lesson07;

import java.util.Locale;

import static support.Check.*;

public class MethodPractice {
    // Java11 最小公倍数
    // 两个参数都是 1 到 100 的正整数。返回最小的、能被它们同时整除的正整数。
    static int lcm(int a, int b) {
        // TODO 在这里写你的答案
        int result = Math.max(a, b);
        while (result % a != 0 || result % b != 0) {
            result ++;
        }
        return result;
    }

    // Java12 小球反弹
    // 从 height 米落下，每次回弹到上一次高度的一半。landings 至少为 1。
    // 返回第 n 次回弹高度和截至第 n 次触地的总路程，空格分隔，均保留三位小数。
    static String bounce(double height, int landings) {
        // TODO 在这里写你的答案
        double nHeight = height;
        double sum = height;
        for (int i = 0; i < landings; i ++) {
            if (i > 0) {
                sum += nHeight * 2;
            }
            nHeight /= 2;
        }
        return String.format(Locale.ROOT, "%.3f %.3f", nHeight, sum);
    }

    // Java14 质数
    // 写一个可重复调用的方法，判断 n 是否为质数。补充规则  小于 2 也要返回 false。
    static boolean isPrime(int n) {
        // TODO 在这里写你的答案
        if (n < 2) return false;
        int v = 2;
        while(v <= n / 2) {
            if (n % v == 0) return false;
            v ++;
        }
        return true;
    }

    // 07-F 综合 · 重载与参数校验
    // 实现两个 offset 方法。页码从 1 开始，单参数版本复用双参数版本，默认每页 20 条。返回该页第一条记录的零基下标。任一参数小于 1 时抛 IllegalArgumentException，使用 long 避免溢出。
    static long offset(int page) {
        // TODO
        return offset(page, 20);
    }

    static long offset(int page, int size) {
        // TODO
        if (page < 1 || size < 1) {
            throw new IllegalArgumentException("page和size必须大于1");
        }
        return (long)(page - 1) * size;
    }

    // 07-G 可变参数
    // 把多个批次的数量相加，负数表示失败的批次，跳过它。零个参数时返回 0，结果用 long。
    static long accepted(int... batches) {
        // TODO 在这里写你的答案
        long sum = 0;
        for (int batch : batches) {
            sum += Math.max(batch, 0);
        }
        return sum;
    }

    public static void main(String[] args) {
        test("Java11 最小公倍数", () -> {
            expect(12, lcm(4, 6));
            expect(7, lcm(7, 1));
            expect(15, lcm(3, 5));
        });
        test("Java12 小球反弹", () -> {
            expect("5.000 10.000", bounce(10, 1));
            expect("12.500 250.000", bounce(100, 3));
            expect("0.125 1.000", bounce(0.5, 2));
        });
        test("Java14 质数", () -> {
            expect(false, isPrime(1));
            expect(true, isPrime(2));
            expect(false, isPrime(49));
            expect(true, isPrime(97));
        });
        test("07-F 综合 · 重载与参数校验", () -> {
            expect(0L, offset(1));
            expect(40L, offset(3));
            expect(12L, offset(3, 6));
            expect(2500000000L, offset(50001, 50000));
            expectThrows(IllegalArgumentException.class, () -> offset(0));
            expectThrows(IllegalArgumentException.class, () -> offset(2, -1));
        });
        test("07-G 可变参数", () -> {
            expect(0L, accepted());
            expect(10L, accepted(4, -10, 6));
            expect(2147483648L, accepted(Integer.MAX_VALUE, 1));
        });
    }
}
