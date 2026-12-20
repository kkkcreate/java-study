package lesson09;

import java.util.Arrays;

import static support.Check.*;

/** 对照 {@link ArrayPractice}。按题号查找解法，运行 main 核对样例。 */
public class ArrayAnswer {
    // 答案 Java16 找极值
    // 接收 6 个整数，返回“最大值 最小值”。极值重复也只写一次。考虑所有数都为负数。
    static String extremes(int[] values) {
        // 初始值取自数组，避免全为负数时误报最大值为 0。
        int min = values[0];
        int max = values[0];
        for (int value : values) {
            min = Math.min(min, value);
            max = Math.max(max, value);
        }
        return max + " " + min;
    }

    // 答案 Java17 原地倒转
    // 在原数组上把 6 个元素的顺序倒过来。测试负责打印前后快照。再试奇数长度和空数组。
    static void reverse(int[] values) {
        for (int left = 0, right = values.length - 1; left < right; left++, right--) {
            int temp = values[left];
            values[left] = values[right];
            values[right] = temp;
        }
    }

    // 答案 Java18 二维数组
    // 对每行长度可能不同的二维数组求总和。允许出现空行和空数组。
    static int sum(int[][] matrix) {
        int total = 0;
        for (int[] row : matrix) {
            for (int value : row) {
                total += value;
            }
        }
        return total;
    }

    // 答案 加练 有效成绩平均分
    // 忽略 0 到 100 以外的分数，返回剩余分数的平均值。没有有效数据时抛出 IllegalArgumentException。
    static double validAverage(int[] scores) {
        long total = 0;
        int count = 0;
        for (int score : scores) {
            if (score < 0 || score > 100) continue;
            total += score;
            count++;
        }
        if (count == 0) throw new IllegalArgumentException("没有有效成绩");
        return (double) total / count;
    }

    // 答案 09-A 动态初始化和索引
    // 创建长度为 n 的 int 数组，偶数下标填入下标的平方，奇数下标保持默认值。n 非负。
    static int[] squares(int n) {
        int[] result = new int[n];
        for (int i = 0; i < n; i += 2) {
            result[i] = i * i;
        }
        return result;
    }

    // 答案 09-B 逐行复制
    // 复制每一行，所有负数替换为 0。行可能为空且长度不一，结果和原数组不能共享任何一行。
    static int[][] clean(int[][] rows) {
        // 只复制外层会共享行。这里每行都分配独立的数组。
        int[][] result = new int[rows.length][];
        for (int i = 0; i < rows.length; i++) {
            result[i] = new int[rows[i].length];
            for (int j = 0; j < rows[i].length; j++) {
                result[i][j] = Math.max(0, rows[i][j]);
            }
        }
        return result;
    }

    // 答案 09-C 综合 · 复制、排序、查找
    // 返回 target 在升序副本中第一次出现的下标，未找到返回 -1。不得修改输入。先手动排序一次，再用 Arrays.sort 与 binarySearch 重做，注意重复值。
    static int firstSortedIndex(int[] numbers, int target) {
        int[] copy = numbers.clone();
        Arrays.sort(copy);
        int index = Arrays.binarySearch(copy, target);
        if (index < 0) return -1;
        // binarySearch 命中的不一定是第一个重复值。
        while (index > 0 && copy[index - 1] == target) {
            index--;
        }
        return index;
    }

    // 手写版，冒泡排序后从前往后找。
    static int firstSortedIndexByHand(int[] numbers, int target) {
        int[] copy = numbers.clone();
        for (int end = copy.length - 1; end > 0; end--) {
            for (int i = 0; i < end; i++) {
                if (copy[i] > copy[i + 1]) {
                    int temp = copy[i];
                    copy[i] = copy[i + 1];
                    copy[i + 1] = temp;
                }
            }
        }
        for (int i = 0; i < copy.length; i++) {
            if (copy[i] == target) return i;
        }
        return -1;
    }

    // 核对样例
    public static void main(String[] args) {
        test("Java16 找极值", () -> {
            expect("5 1", extremes(new int[]{5, 3, 4, 5, 1, 1}));
            expect("-2 -9", extremes(new int[]{-5, -3, -2, -9, -7, -8}));
            expect("3 3", extremes(new int[]{3, 3, 3, 3, 3, 3}));
        });
        test("Java17 原地倒转", () -> {
            int[] values = {4, 1, 6, 3, 9, 2};
            System.out.println(Arrays.toString(values));
            reverse(values);
            System.out.println(Arrays.toString(values));
            expect(new int[]{2, 9, 3, 6, 1, 4}, values);
            int[] odd = {3, 1, 4};
            reverse(odd);
            expect(new int[]{4, 1, 3}, odd);
            reverse(new int[0]);
        });
        test("Java18 二维数组", () -> {
            expect(10, sum(new int[][]{{1, 2}, {}, {3, 4}}));
            expect(-2, sum(new int[][]{{1}, {-4, 1}}));
            expect(0, sum(new int[0][]));
        });
        test("加练 有效成绩平均分", () -> {
            close(60.5, validAverage(new int[]{60, 61, 101}));
            close(50, validAverage(new int[]{0, 100}));
            for (int[] invalid : new int[][]{{}, {-1}}) {
                try {
                    validAverage(invalid);
                    throw new AssertionError("没有有效成绩时应抛出异常");
                } catch (IllegalArgumentException expected) {
                    // 符合约定
                }
            }
        });
        test("09-A 动态初始化和索引", () -> {
            expect(new int[]{0, 0, 4, 0, 16}, squares(5));
            expect(new int[0], squares(0));
        });
        test("09-B 逐行复制", () -> {
            int[][] input = {{-1, 2}, {}, {3}};
            int[][] result = clean(input);
            expect(new int[][]{{0, 2}, {}, {3}}, result);
            result[2][0] = 42;
            expect(new int[][]{{-1, 2}, {}, {3}}, input);
            expect(false, result[1] == input[1]);
        });
        test("09-C 综合 · 复制、排序、查找", () -> {
            int[] values = {9, 4, 2, 4, 4};
            expect(1, firstSortedIndex(values, 4));
            expect(1, firstSortedIndexByHand(values, 4));
            expect(-1, firstSortedIndexByHand(values, 7));
            expect(4, firstSortedIndex(values, 9));
            expect(-1, firstSortedIndex(values, 3));
            expect(-1, firstSortedIndex(new int[0], 1));
            expect(new int[]{9, 4, 2, 4, 4}, values);
        });
    }
}
