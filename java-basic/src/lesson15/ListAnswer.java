package lesson15;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.StringJoiner;

import static support.Check.*;

/** 对照 {@link ListPractice}。按题号查找解法，运行 main 核对样例。 */
public class ListAnswer {
    // 答案 加练 可编辑列表
    // 给按顺序排列的分数，创建可编辑副本，删除首个值为 1 的元素，再在末尾追加 100。
    // 原列表不能改变，找不到 1 时只追加。
    static List<Integer> edit(List<Integer> scores) {
        List<Integer> copy = new ArrayList<>(scores);
        // remove(1) 删除下标 1，remove(Integer.valueOf(1)) 才按值删除。
        copy.remove(Integer.valueOf(1));
        copy.add(100);
        return copy;
    }

    // 答案 Java38 三种遍历
    // 对五个整数分别用普通 for、增强 for 和 Iterator 遍历。
    // 把每次遍历的数字用一个空格连接，返回含三行文本的 List，行尾不留空格。
    static List<String> traverse(List<Integer> values) {
        StringJoiner indexed = new StringJoiner(" ");
        for (int i = 0; i < values.size(); i++) {
            indexed.add(String.valueOf(values.get(i)));
        }

        StringJoiner enhanced = new StringJoiner(" ");
        for (int value : values) {
            enhanced.add(String.valueOf(value));
        }

        StringJoiner iterated = new StringJoiner(" ");
        Iterator<Integer> it = values.iterator();
        while (it.hasNext()) {
            iterated.add(String.valueOf(it.next()));
        }
        return List.of(indexed.toString(), enhanced.toString(), iterated.toString());
    }

    // 答案 15-A 插入、查找与移动
    // 原地将指定标签移动到首位。如果不存在则插入，已存在则移走旧位置。输入无重复标签。返回原下标，原来不存在时返回 -1。
    static int pin(List<String> tabs, String name) {
        int old = tabs.indexOf(name);
        if (old >= 0) tabs.remove(old);
        tabs.add(0, name);
        return old;
    }

    // 答案 15-B 遍历中安全删除
    // 原地移除所有 null、空串和空白项。返回删除数量，连续空项不能漏掉。使用迭代器或 removeIf。
    static int removeBlank(List<String> lines) {
        int before = lines.size();
        lines.removeIf(line -> line == null || line.isBlank());
        return before - lines.size();
    }

    // 答案 15-C 综合 · 列表分页
    // 返回指定页的独立、可编辑副本。页码从 1 起，页长为正数，最后一页可不满。越过尾页时返回空列表，非法参数抛 IllegalArgumentException。
    static List<String> page(List<String> source, int number, int size) {
        if (number < 1 || size < 1) {
            throw new IllegalArgumentException("页码和页长都必须为正数");
        }
        long from = (long) (number - 1) * size;
        if (from >= source.size()) return new ArrayList<>();
        int to = (int) Math.min(from + size, source.size());
        // subList 是原列表的视图，再复制一层才能独立编辑。
        return new ArrayList<>(source.subList((int) from, to));
    }

    // 核对样例
    public static void main(String[] args) {
        test("加练 可编辑列表", () -> {
            List<Integer> input = List.of(1, 70, 1);
            expect(List.of(70, 1, 100), edit(input));
            expect(List.of(1, 70, 1), input);
            expect(List.of(100), edit(List.of()));
        });
        test("Java38 三种遍历", () -> {
            String row = "1 3 5 3 9";
            expect(List.of(row, row, row), traverse(List.of(1, 3, 5, 3, 9)));
            String other = "-1 0 8 0 4";
            expect(List.of(other, other, other), traverse(List.of(-1, 0, 8, 0, 4)));
        });
        test("15-A 插入、查找与移动", () -> {
            var tabs = new java.util.ArrayList<>(List.of("A", "B", "C"));
            expect(2, pin(tabs, "C"));
            expect(List.of("C", "A", "B"), tabs);
            expect(0, pin(tabs, "C"));
            expect(-1, pin(tabs, "D"));
            expect(List.of("D", "C", "A", "B"), tabs);
        });
        test("15-B 遍历中安全删除", () -> {
            var rows = new java.util.ArrayList<>(java.util.Arrays.asList("a", null, "", " ", "b"));
            expect(3, removeBlank(rows));
            expect(List.of("a", "b"), rows);
            expect(0, removeBlank(rows));
        });
        test("15-C 综合 · 列表分页", () -> {
            List<String> source = List.of("a","b","c");
            var first = page(source, 1, 2);
            expect(List.of("a", "b"), first);
            first.clear();
            expect(3, source.size());
            expect(List.of("c"), page(source, 2, 2));
            expect(List.of(), page(source, 3, 2));
            expectThrows(IllegalArgumentException.class, () -> page(source, 0, 10));
            expectThrows(IllegalArgumentException.class, () -> page(source, 1, 0));
        });
    }
}
