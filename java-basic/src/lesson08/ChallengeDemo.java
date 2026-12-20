package lesson08;

public class ChallengeDemo {
    // 闯关 1、3 的共同点是剩余量每轮都会改变，退出条件必须能达到。
    static void growthAndRemainder() {
        int capacity = 1;
        while (capacity < 11) {
            capacity *= 2;
            System.out.println("下一档容量 " + capacity);
        }
        int stickers = 11;
        while (stickers >= 4) {
            stickers -= 4;
        }
        System.out.println("不够装一包的贴纸 " + stickers);
    }

    // 闯关 2、4 先学会逐位检查。do-while 也能处理 0。
    static void inspectDigits(int value) {
        do {
            System.out.println("最右一位 " + value % 10);
            value /= 10;
        } while (value > 0);
    }

    // 闯关 5、6 把搜索缩小到平方根附近。用除法比较，避免 i*i 溢出。
    static void factorPairs(int n) {
        for (int i = 1; i <= n / i; i++) {
            if (n % i == 0) {
                System.out.printf("%d 行 × %d 列%n", i, n / i);
            }
        }
    }

    // 闯关 7 的反馈可以帮助缩小下一次搜索范围。
    static void search(int target) {
        int low = 1;
        int high = 100;
        while (low <= high) {
            int middle = low + (high - low) / 2;
            System.out.printf("范围 [%d, %d]，尝试 %d%n", low, high, middle);
            if (target == middle) {
                break;
            } else if (target < middle) {
                high = middle - 1;
            } else {
                low = middle + 1;
            }
        }
    }

    public static void main(String[] args) {
        growthAndRemainder();
        inspectDigits(2070);
        factorPairs(36);
        search(73);
        // 用“网格最多放多少张卡片”演示循环边界。先手算 10 个位置每行 3 张需要几行。
        int remaining = 10;
        int rows = 0;
        while (remaining > 0) {
            int used = Math.min(3, remaining);
            remaining -= used;
            System.out.printf("第 %d 行放 %d 张，剩 %d 张%n", ++rows, used, remaining);
        }
        // 改成 0 和 9，观察何时应该停止。带着同样的问题去做折纸和除法。
    }
}
