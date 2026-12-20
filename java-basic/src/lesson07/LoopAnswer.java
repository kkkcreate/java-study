package lesson07;

import java.util.Locale;
import java.util.Scanner;
import java.util.StringJoiner;

import static support.Check.*;

/** 对照 {@link LoopPractice}。按题号查找解法，运行 main 核对样例。 */
public class LoopAnswer {
    // 答案 Java09 数列累加
    // 用循环生成 9、99、999……共 terms 项并求和。取值为 1 到 10，注意数据类型。
    static long sumNines(int terms) {
        long term = 0;
        long sum = 0;
        for (int i = 0; i < terms; i++) {
            term = term * 10 + 9; // 9 → 99 → 999，第十项已超出 int。
            sum += term;
        }
        return sum;
    }

    // 答案 Java10 统计连续正数
    // 用 Scanner 读取一串整数。遇到第一个非正数或输入结束就停止，返回已读正数个数。
    static int countPositive(Scanner input) {
        int count = 0;
        while (input.hasNextInt()) {
            if (input.nextInt() <= 0) break;
            count++;
        }
        return count;
    }

    // 答案 Java13 计算平均数
    // 读取若干不超过 10000 的正整数，遇负数或输入结束停止。用小数点和两位小数返回均值。
    // 追加边界  没有有效输入时返回“无数据”。
    static String average(Scanner input) {
        long sum = 0;
        int count = 0;
        while (input.hasNextInt()) {
            int value = input.nextInt();
            if (value < 0) break;
            if (value == 0) continue; // 只统计正整数
            sum += value;
            count++;
        }
        if (count == 0) return "无数据";
        return String.format(Locale.ROOT, "%.2f", (double) sum / count);
    }

    // 答案 Java15 整数位数
    // 正数返回十进制位数，0 或负数原样返回。先尝试仅用循环和整数除法。
    static int digits(int n) {
        if (n <= 0) return n;
        int count = 0;
        while (n > 0) {
            n /= 10; // 每次去掉最右边一位
            count++;
        }
        return count;
    }

    // 答案 07-C 重试与提前退出
    // 使用 do-while 至少尝试一次，最多尝试 3 次。第 successAt 次会成功，0 表示一直失败，返回实际尝试次数。
    static int attempts(int successAt) {
        int tries = 0;
        do {
            tries++;
            if (tries == successAt) break;
        } while (tries < 3);
        return tries;
    }

    // 答案 07-D 嵌套循环
    // 按行生成 rows 行、cols 列座位编号，行列从 1 起。跳过第 2 列，用空格连接，不留首尾空格。任一维为 0 返回空串。
    static String seats(int rows, int cols) {
        StringJoiner result = new StringJoiner(" ");
        for (int row = 1; row <= rows; row++) {
            for (int col = 1; col <= cols; col++) {
                if (col == 2) continue;
                result.add(row + "-" + col);
            }
        }
        return result.toString();
    }

    // 答案 07-E 综合 · 批量录入
    // 读取以空白分隔的输入，遇到 END 立即停止，跳过非整数和 0～100 之外的值。返回“有效人数/及格人数/最高分”，60 分及格。没有有效分数时返回“无数据”。
    static String report(Scanner input) {
        int valid = 0;
        int passed = 0;
        int highest = 0;
        while (input.hasNext()) {
            if (!input.hasNextInt()) {
                String token = input.next(); // 消费无效输入，避免一直停在同一个单词。
                if (token.equals("END")) break;
                continue;
            }
            int score = input.nextInt();
            if (score < 0 || score > 100) continue;
            valid++;
            if (score >= 60) passed++;
            highest = Math.max(highest, score);
        }
        return valid == 0 ? "无数据" : valid + "/" + passed + "/" + highest;
    }

    // 核对样例
    public static void main(String[] args) {
        test("Java09 数列累加", () -> {
            expect(9L, sumNines(1));
            expect(1107L, sumNines(3));
            expect(11111111100L, sumNines(10));
        });
        test("Java10 统计连续正数", () -> {
            expect(2, countPositive(new Scanner("3 5 0 9")));
            expect(0, countPositive(new Scanner("-1 2")));
            expect(3, countPositive(new Scanner("7 1 1")));
        });
        test("Java13 计算平均数", () -> {
            expect("60.50", average(new Scanner("60 61 -1 100")));
            expect("1.67", average(new Scanner("1 2 2")));
            expect("无数据", average(new Scanner("-1")));
        });
        test("Java15 整数位数", () -> {
            expect(1, digits(9));
            expect(4, digits(1000));
            expect(0, digits(0));
            expect(-12, digits(-12));
        });
        test("07-C 重试与提前退出", () -> {
            expect(1, attempts(1));
            expect(2, attempts(2));
            expect(3, attempts(0));
            expect(3, attempts(4));
        });
        test("07-D 嵌套循环", () -> {
            expect("1-1 1-3 2-1 2-3", seats(2, 3));
            expect("1-1", seats(1, 2));
            expect("", seats(0, 3));
        });
        test("07-E 综合 · 批量录入", () -> {
            expect("3/2/95", report(new Scanner("59 x 60 -2 95 101 END 100")));
            expect("1/0/0", report(new Scanner("0")));
            expect("无数据", report(new Scanner("END 90")));
            expect("无数据", report(new Scanner("")));
        });
    }
}
