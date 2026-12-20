package lesson03;

import static support.Check.*;

public class DebugPractice {
    // 03-A 断点与变量
    // 在 DebugDemo.inspectCart 的累加行打条件断点，暂停在第 row 次累加之前。返回这时的 sum。价格为 15，row 从 1 到 3。
    static int before(int row) {
        throw todo(); // TODO 在这里写你的答案
    }

    // 03-B 综合 · 单步排错
    // 下面的循环少算最后一项。先删掉占位行，在 Debug 模式观察 i 与 prices.length 的关系，再修复循环。最后用 Extract Method 把累加提取成一个方法并复测。
    static int cart(int[] prices) {
        // TODO 删除下面的 if 行，让错误显现。
        if (prices != null) throw todo();
        int sum = 0;
        for (int i = 0; i < prices.length - 1; i++) {
            sum += prices[i];
        }
        return sum;
    }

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
