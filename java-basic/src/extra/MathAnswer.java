package extra;

import java.util.Random;

import static support.Check.*;

/** 对照 {@link MathPractice}。按题号查找解法，运行 main 核对样例。 */
public class MathAnswer {
    // 答案 Java32 掷骰子
    // 用 seed 创建 java.util.Random。使用第一次 nextInt(6) 的结果模拟一次掷骰子，点数从 1 到 6。
    static int roll(int seed) {
        Random random = new Random(seed);
        return random.nextInt(6) + 1; // [0, 6) 平移成 [1, 6]
    }

    // 答案 Java33 数学函数
    // 调用 Math 类，按绝对值、平方根、自然对数、正弦的顺序返回四个 double。角度用弧度。
    // 负数的平方根和自然对数按 Java 的 NaN 处理。
    static double[] evaluate(double value) {
        return new double[]{Math.abs(value), Math.sqrt(value), Math.log(value), Math.sin(value)};
    }

    // 答案 数学 A 限制范围
    // 先把 value 限制到 0～100，再按 Math.round 返回最近的整数。输入为有限数。
    static int percent(double value) {
        double bounded = Math.max(0, Math.min(value, 100));
        return (int) Math.round(bounded);
    }

    // 答案 数学 B 综合 · 随机序列
    // 用同一个指定种子的 Random 连续生成 count 个 1～6 的骰子点数。返回每个点数出现的次数，数组第 0 项为点数 1。次数为 0 也返回六项。
    static int[] histogram(long seed, int count) {
        Random random = new Random(seed); // 在循环外创建，一直使用同一条随机序列。
        int[] counts = new int[6];
        for (int i = 0; i < count; i++) {
            int index = random.nextInt(6);
            counts[index]++; // 下标 0 对应骰子点数 1
        }
        return counts;
    }

    // 核对样例
    public static void main(String[] args) {
        test("Java32 掷骰子", () -> {
            expect(2, roll(100));
            expect(1, roll(0));
            for (int seed = 1; seed <= 50; seed++) {
                int value = roll(seed);
                expect(true, value >= 1 && value <= 6);
            }
        });
        test("Java33 数学函数", () -> {
            double[] result = evaluate(1);
            expect(4, result.length);
            close(1, result[0]);
            close(1, result[1]);
            close(0, result[2]);
            close(0.8414709848, result[3]);
            double[] negative = evaluate(-4);
            close(4, negative[0]);
            expect(true, Double.isNaN(negative[1]));
            expect(true, Double.isNaN(negative[2]));
            close(0.7568024953, negative[3]);
        });
        test("数学 A 限制范围", () -> {
            expect(0, percent(-2.9));
            expect(73, percent(72.5));
            expect(100, percent(150));
        });
        test("数学 B 综合 · 随机序列", () -> {
            expect(new int[6], histogram(1, 0));
            expect(new int[]{1, 0, 0, 0, 0, 0}, histogram(0, 1));
            var random = new java.util.Random(7);
            int[] bins = new int[6];
            for (int i = 0; i < 100; i++) {
                bins[random.nextInt(6)]++;
            }
            expect(bins, histogram(7, 100));
        });
    }
}
