package lesson03;

import static support.Check.*;

/** 对照 {@link DebugPractice}。按题号查找解法，运行 main 核对样例。 */
public class DebugAnswer {
    // 答案 03-A 断点与变量
    // 在 DebugDemo.inspectCart 的累加行打条件断点，暂停在第 row 次累加之前。返回这时的 sum。价格为 15，row 从 1 到 3。
    static int before(int row) {
        // 断点停在累加语句执行前，所以不计入当前行。第 3 行前是 15 + 30。
        int sum = 0;
        for (int i = 1; i < row; i++) {
            sum += DebugDemo.lineTotal(15, i);
        }
        return sum;
    }

    // 答案 03-B 综合 · 单步排错
    // 原循环漏掉了最后一个元素。用单元素数组最容易观察问题。
    static int cart(int[] prices) {
        return total(prices);
    }

    private static int total(int[] prices) {
        int sum = 0;
        // 最后一个合法下标是 length - 1，所以循环条件是 i < length。
        for (int i = 0; i < prices.length; i++) {
            sum += prices[i];
        }
        return sum;
    }

    // 核对样例
    public static void main(String[] args) {
        test("03-A 断点与变量", () -> {
            expect(0, before(1));
            expect(15, before(2));
            expect(45, before(3));
        });
        test("03-B 综合 · 单步排错", () -> {
            expect(12, cart(new int[]{12}));
            expect(45, cart(new int[]{15, 30}));
            expect(0, cart(new int[0]));
        });
    }
}
