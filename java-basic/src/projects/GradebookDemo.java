package projects;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// 预览一次导入。只演示 Java 单科，七科验证和均分排名在练习中完成。
public class GradebookDemo {
    record Row(String id, String name, int score) {}

    static void importRow(Map<String, Row> table, String line) {
        String[] cells = line.split(",", -1);
        if (cells.length != 3 || cells[0].isBlank() || cells[1].isBlank()) {
            System.out.println("列不完整 " + line);
            return;
        }
        try {
            Row row = new Row(cells[0].strip(), cells[1].strip(), Integer.parseInt(cells[2].strip()));
            if (row.score() < 0 || row.score() > 100) {
                System.out.println("分数越界 " + row.id());
            } else if (table.putIfAbsent(row.id(), row) != null) {
                System.out.println("重复学号 " + row.id());
            }
        } catch (NumberFormatException invalid) {
            System.out.println("分数格式错误 " + line);
        }
    }

    public static void main(String[] args) {
        Map<String, Row> table = new LinkedHashMap<>();
        for (String line : List.of("001,小林,75", "003,小周,92", "002,小陈,92",
                "001,同号,99", "004,小何,x", "005,小杨,101", "006,缺列")) {
            importRow(table, line);
        }
        var sorted = new ArrayList<>(table.values());
        sorted.sort(Comparator.comparingInt(Row::score).reversed().thenComparing(Row::id));
        System.out.println("录入顺序 " + table.keySet());
        for (Row row : sorted) {
            System.out.printf("%s %s %d%n", row.id(), row.name(), row.score());
        }
    }
}
