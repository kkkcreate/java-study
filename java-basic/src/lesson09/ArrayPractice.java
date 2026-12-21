package lesson09;

import java.util.Arrays;
import java.util.Locale;

import static support.Check.*;

public class ArrayPractice {
    // Java16 找极值
    // 接收 6 个整数，返回“最大值 最小值”。极值重复也只写一次。考虑所有数都为负数。
    static String extremes(int[] values) {
        // TODO 在这里写你的答案
        int maxValue = values[0];
        int minValue = values[0];
        for (int value : values) {
            maxValue = Math.max(maxValue, value);
            minValue = Math.min(minValue, value);
        }
        return String.format(Locale.ROOT, "%d %d", maxValue, minValue);
    }

    // Java17 原地倒转
    // 在原数组上把 6 个元素的顺序倒过来。测试负责打印前后快照。再试奇数长度和空数组。
    static void reverse(int[] values) {
        // TODO 在这里写你的答案
        int size = values.length;
        for (int i = 0; i < size / 2; i ++) {
            int temp = values[i];
            int reverseIndex = size - 1 - i;
            values[i] = values[reverseIndex];
            values[reverseIndex] = temp;
        }
    }

    // Java18 二维数组
    // 对每行长度可能不同的二维数组求总和。允许出现空行和空数组。
    static int sum(int[][] matrix) {
        // TODO 在这里写你的答案
        int sumResult = 0;
        for (int[] arr : matrix) {
            for (int value : arr) {
                sumResult += value;
            }
        }
        return sumResult;
    }

    // 加练 有效成绩平均分
    // 忽略 0 到 100 以外的分数，返回剩余分数的平均值。没有有效数据时抛出 IllegalArgumentException。
    static double validAverage(int[] scores) {
        // TODO 在这里写你的答案
        boolean hasEffectScore = false;
        double scoreSum = 0;
        int count = 0;
        for (int score : scores) {
            if (score < 0 || score > 100) continue;
            scoreSum += score;
            hasEffectScore = true;
            count ++;
        }
        if (!hasEffectScore) {
            throw new IllegalArgumentException("没有有效分数");
        }
        return scoreSum / count;
    }

    // 09-A 动态初始化和索引
    // 创建长度为 n 的 int 数组，偶数下标填入下标的平方，奇数下标保持默认值。n 非负。
    static int[] squares(int n) {
        // TODO 在这里写你的答案
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i ++) {
            if (i % 2 == 0) {
                arr[i] = i * i;
            }
        }
        return arr;
    }

    // 09-B 逐行复制
    // 复制每一行，所有负数替换为 0。行可能为空且长度不一，结果和原数组不能共享任何一行。
    static int[][] clean(int[][] rows) {
        // TODO 在这里写你的答案
        int[][] copiedArr = new int[rows.length][];
        for (int i = 0; i < rows.length; i ++) {
            copiedArr[i] = rows[i].clone();
            for (int j = 0; j < copiedArr[i].length; j ++) {
                if (copiedArr[i][j] < 0) {
                    copiedArr[i][j] = 0;
                }
            }
        }
        return copiedArr;
    }

    // 09-C 综合 · 复制、排序、查找
    // 返回 target 在升序副本中第一次出现的下标，未找到返回 -1。不得修改输入。先手动排序一次，再用 Arrays.sort 与 binarySearch 重做，注意重复值。
    static int firstSortedIndex(int[] numbers, int target) {
        // TODO 在这里写你的答案
        int[] sortedNumbers = numbers.clone();
        Arrays.sort(sortedNumbers);
        int targetIndex = -1;
        for (int i = 0; i < sortedNumbers.length; i ++) {
            if (sortedNumbers[i] == target) {
                targetIndex = i;
                break;
            }
        }
        return targetIndex;
    }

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
            expect(4, firstSortedIndex(values, 9));
            expect(-1, firstSortedIndex(values, 3));
            expect(-1, firstSortedIndex(new int[0], 1));
            expect(new int[]{9, 4, 2, 4, 4}, values);
        });
    }
}
