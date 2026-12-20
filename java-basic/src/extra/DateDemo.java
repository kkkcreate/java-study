package extra;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Calendar;

public class DateDemo {
    static void parseAndCompare() {
        var format = java.time.format.DateTimeFormatter.ofPattern("uuuu/MM/dd")
                .withResolverStyle(java.time.format.ResolverStyle.STRICT);
        LocalDate leapDay = LocalDate.parse("2024/02/29", format);
        System.out.println("下一天 " + leapDay.plusDays(1).format(format));
        System.out.println("一年前 " + leapDay.minusYears(1));
        System.out.println("在三月前 " + leapDay.isBefore(LocalDate.of(2024, 3, 1)));
        try {
            LocalDate.parse("2023/02/29", format);
        } catch (java.time.format.DateTimeParseException ex) {
            System.out.println("非闰年二月没有 29 日");
        }
    }

    public static void main(String[] args) {
        parseAndCompare();
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.set(2024, Calendar.FEBRUARY, 1); // Calendar 的月份从 0 开始。
        System.out.println("二月天数 " + calendar.getActualMaximum(Calendar.DAY_OF_MONTH));

        LocalDate date = LocalDate.of(2024, 2, 1); // java.time 的月份从 1 开始。
        System.out.println("本月最后一天 " + date.withDayOfMonth(date.lengthOfMonth()));
        LocalDateTime input = date.atTime(8, 0);
        System.out.println("按练习固定减 12 小时 " + input.minusHours(12));
        // 实际业务需要考虑夏令时，按时区转换。
        System.out.println("实际当地时间 " + input.atZone(ZoneId.of("Asia/Shanghai"))
                .withZoneSameInstant(ZoneId.of("America/New_York")));
    }
}
