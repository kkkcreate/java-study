package projects;

import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

// 把几笔带正负号的流水存盘，再按日期统计。练习中使用更完整的 Entry 结构。
public class LedgerDemo {
    public static void main(String[] args) throws IOException {
        var file = Files.createTempFile("daily-", ".tsv");
        try {
            Files.write(file, List.of("2026-12-02\t-200\t公交", "2026-12-01\t90000\t兼职",
                    "2026-12-02\t-2650\t午餐"));
            Map<LocalDate, Long> totals = new TreeMap<>();
            try (var input = Files.newBufferedReader(file)) {
                String line;
                while ((line = input.readLine()) != null) {
                    String[] cells = line.split("\t", -1);
                    LocalDate day = LocalDate.parse(cells[0]);
                    long amount = Long.parseLong(cells[1]);
                    totals.merge(day, amount, Long::sum);
                    System.out.println(cells[2] + " " + amount + " 分");
                }
            }
            System.out.println("按日期汇总 " + totals);
        } finally {
            Files.deleteIfExists(file);
        }
    }
}
