package extra;

import java.util.Random;

public class MathDemo {
    static void roundingAndRange() {
        double n = -2.5;
        System.out.println("绝对值 " + Math.abs(n) + "，向下 " + Math.floor(n)
                + "，向上 " + Math.ceil(n) + "，最近整数 " + Math.round(n));
        System.out.println("30 度正弦 " + Math.sin(Math.toRadians(30)));
        System.out.println("限制在 0 到 100 " + Math.max(0, Math.min(100, 123)));
        System.out.println("负数平方根是否为 NaN " + Double.isNaN(Math.sqrt(-1)));
        Random a = new Random(10);
        Random b = new Random(10);
        System.out.println("相同种子的首个样本 " + a.nextInt(1, 7) + " 和 " + b.nextInt(1, 7));
    }

    public static void main(String[] args) {
        roundingAndRange();
        Random random = new Random(42);
        // 固定种子让演示可以重放。nextInt 的上界不包含在结果中。
        for (int i = 0; i < 3; i++) {
            System.out.println("样本下标 " + random.nextInt(10));
        }
        System.out.println("斜边长度 " + Math.sqrt(3 * 3 + 4 * 4));
        System.out.println("半圈的余弦 " + Math.cos(Math.PI));
        System.out.println("自然对数 " + Math.log(Math.E));
    }
}
