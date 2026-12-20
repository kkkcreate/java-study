package lesson09;

import java.util.Arrays;

public class ArrayDemo {
    static void initialize() {
        int[] scores = new int[4]; // 数字默认 0，引用默认 null
        String[] names = new String[2];
        System.out.println("默认值 " + scores[0] + "，" + names[0]);
        Arrays.fill(scores, 60);
        for (int i = 0; i < scores.length; i++) {
            scores[i] += i;
        }
        int[] slice = Arrays.copyOfRange(scores, 1, 3); // 左闭右开
        System.out.println("中间两项 " + Arrays.toString(slice));
        System.out.println("内容相等 " + Arrays.equals(slice, new int[]{61, 62}));
    }

    static void copyGrid() {
        int[][] seats = new int[2][];
        seats[0] = new int[]{1, 2};
        seats[1] = new int[]{3};
        int[][] shallow = seats.clone();
        int[][] deep = new int[seats.length][];
        for (int i = 0; i < seats.length; i++) {
            deep[i] = seats[i].clone();
        }
        shallow[0][0] = 9;
        System.out.println("浅复制会共享行 " + Arrays.deepToString(seats));
        System.out.println("逐行复制保留原值 " + Arrays.deepToString(deep));
    }

    static void bubbleSort(int[] values) {
        // 每轮把未排序部分的最大项送到末尾。对比 main 中的 Arrays.sort。
        for (int end = values.length - 1; end > 0; end--) {
            for (int i = 0; i < end; i++) {
                if (values[i] > values[i + 1]) {
                    int tmp = values[i];
                    values[i] = values[i + 1];
                    values[i + 1] = tmp;
                }
            }
            System.out.println("本轮 " + Arrays.toString(values));
        }
    }

    public static void main(String[] args) {
        initialize();
        copyGrid();
        bubbleSort(new int[]{7, 4, 5, 1});
        int[] scores = {82, 60, 91};
        int[] alias = scores;
        int[] copy = Arrays.copyOf(scores, scores.length);
        alias[0] = 70; // 赋值复制的是引用，和 JS 数组类似。Java 数组长度固定。
        Arrays.sort(copy);
        System.out.println("原数组 " + Arrays.toString(scores));
        System.out.println("副本排序 " + Arrays.toString(copy));
        System.out.println("在有序副本中查找 82 的下标 " + Arrays.binarySearch(copy, 82));

        int[] expanded = new int[scores.length + 1];
        System.arraycopy(scores, 0, expanded, 0, scores.length);
        expanded[scores.length] = 99;
        System.out.println("扩容后 " + Arrays.toString(expanded));

        int[][] classes = {scores, {60, 61}, {}};
        for (int[] group : classes) {
            System.out.println("人数 " + group.length + "，总分 " + sum(group));
        }
    }

    static int sum(int[] scores) {
        int total = 0;
        for (int value : scores) {
            total += value;
        }
        return total;
    }
}
