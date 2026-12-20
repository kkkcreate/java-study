package extra;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

import static support.Check.*;

/** 对照 {@link DatePractice}。按题号查找解法，运行 main 核对样例。 */
public class DateAnswer {
    // 答案 Java34 每月天数
    // 用 Calendar 取出指定年份 1 到 12 月的天数，按月顺序返回长度为 12 的数组。
    // 完成后遍历并打印为“2024年2月 29天”这样的列表。
    static int[] monthLengths(int year) {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"), Locale.ROOT);
        calendar.clear();
        int[] days = new int[12];
        for (int month = Calendar.JANUARY; month <= Calendar.DECEMBER; month++) {
            // Calendar 从 0 开始计月。固定在当月 1 日，避免 31 日切换到小月时溢出。
            calendar.set(year, month, 1);
            days[month] = calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
        }
        return days;
    }

    // 答案 Java35 日期换算
    // 接收空格分开的年月日时分秒，越界月份、日期顺延。输出规范化后的时间和往前 12 小时的时间。
    // 按本题约定固定减 12 小时，用换行分隔两行，不带城市名。字段数不为 6 或非整数时返回“您输入的数据不合理”。
    static String convert(String input) {
        String[] fields = input.strip().split("\\s+");
        if (fields.length != 6) return "您输入的数据不合理";
        try {
            int[] parts = new int[6];
            for (int i = 0; i < fields.length; i++) {
                parts[i] = Integer.parseInt(fields[i]);
            }
            // 从元旦开始按偏移量累加。例如第 13 月是下一年的 1 月。
            LocalDateTime time = LocalDateTime.of(parts[0], 1, 1, 0, 0)
                    .plusMonths(parts[1] - 1L).plusDays(parts[2] - 1L)
                    .plusHours(parts[3]).plusMinutes(parts[4]).plusSeconds(parts[5]);
            DateTimeFormatter format = DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss", Locale.ROOT);
            return time.format(format) + "\n" + time.minusHours(12).format(format);
        } catch (NumberFormatException | DateTimeException error) {
            return "您输入的数据不合理";
        }
    }

    // 答案 日期 A 严格校验
    // 输入 yyyy-MM-dd 形式的日期，月份和日必须各两位且实际存在。用 LocalDate 判断。
    static boolean valid(String text) {
        if (text == null || !text.matches("[0-9]{4}-[0-9]{2}-[0-9]{2}")) return false;
        try {
            LocalDate.parse(text); // ISO 严格校验，2023-02-29 会失败。
            return true;
        } catch (DateTimeException error) {
            return false;
        }
    }

    // 答案 日期 B 综合 · 真实时区
    // 输入北京当地的 ISO 日期时间，转换为纽约同一时刻的 ISO 本地日期时间。结果只保留到分钟。用时区规则，不能写死时差。
    static String newYork(String beijing) {
        // 保持同一时刻，时区数据库会决定是否使用夏令时。
        return LocalDateTime.parse(beijing)
                .atZone(ZoneId.of("Asia/Shanghai"))
                .withZoneSameInstant(ZoneId.of("America/New_York"))
                .format(DateTimeFormatter.ofPattern("uuuu-MM-dd'T'HH:mm", Locale.ROOT));
    }

    // 核对样例
    public static void main(String[] args) {
        if (args.length == 1) {
            int year = Integer.parseInt(args[0]);
            int[] days = monthLengths(year);
            for (int i = 0; i < days.length; i++) {
                System.out.printf("%d年%d月 %d天%n", year, i + 1, days[i]);
            }
            return;
        }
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
