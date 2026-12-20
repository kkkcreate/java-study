package extra;

import static support.Check.*;

public class DatePractice {
    // Java34 每月天数
    // 用 Calendar 取出指定年份 1 到 12 月的天数，按月顺序返回长度为 12 的数组。
    // 完成后遍历并打印为“2024年2月 29天”这样的列表。
    static int[] monthLengths(int year) {
        throw todo(); // TODO 在这里写你的答案
    }

    // Java35 日期换算
    // 接收空格分开的年月日时分秒，越界月份、日期顺延。输出规范化后的时间和往前 12 小时的时间。
    // 按本题约定固定减 12 小时，用换行分隔两行，不带城市名。字段数不为 6 或非整数时返回“您输入的数据不合理”。
    static String convert(String input) {
        throw todo(); // TODO 在这里写你的答案
    }

    // 日期 A 严格校验
    // 输入 yyyy-MM-dd 形式的日期，月份和日必须各两位且实际存在。用 LocalDate 判断。
    static boolean valid(String text) {
        throw todo(); // TODO 在这里写你的答案
    }

    // 日期 B 综合 · 真实时区
    // 输入北京当地的 ISO 日期时间，转换为纽约同一时刻的 ISO 本地日期时间。结果只保留到分钟。用时区规则，不能写死时差。
    static String newYork(String beijing) {
        throw todo(); // TODO 在这里写你的答案
    }

    public static void main(String[] args) {
        test("Java34 每月天数", () -> {
            expect(new int[]{31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31}, monthLengths(2024));
            expect(28, monthLengths(1900)[1]);
            expect(29, monthLengths(2000)[1]);
        });
        test("Java35 日期换算", () -> {
            expect("2022-02-01 14:43:54\n2022-02-01 02:43:54", convert("2021 13 32 14 43 54"));
            expect("2024-01-01 00:00:00\n2023-12-31 12:00:00", convert("2024 01 01 00 00 00"));
            expect("您输入的数据不合理", convert("2024 1 1 8 0"));
            expect("您输入的数据不合理", convert("2024 x 1 8 0 0"));
        });
        test("日期 A 严格校验", () -> {
            expect(true, valid("2024-02-29"));
            expect(false, valid("2023-02-29"));
            expect(false, valid("2024-2-1"));
        });
        test("日期 B 综合 · 真实时区", () -> {
            expect("2025-12-31T23:00", newYork("2026-01-01T12:00"));
            expect("2026-07-01T00:00", newYork("2026-07-01T12:00"));
        });
    }
}
