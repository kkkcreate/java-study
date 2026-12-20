package lesson15;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static support.Check.*;

/** 对照 {@link CollectionPractice}。按题号查找解法，运行 main 核对样例。 */
public class CollectionAnswer {
    // 答案 Java37 字符去重
    // 用 HashSet 收集字符串中出现的 char，每个字符只保留一次。返回集合，顺序不限。
    static Set<Character> distinct(String text) {
        Set<Character> seen = new HashSet<>();
        for (char ch : text.toCharArray()) {
            seen.add(ch);
        }
        return seen;
    }

    // 答案 Java39 VIP 排队
    // 在给定队列上操作，VIP 加到队头，普通人加到队尾。老顾客之间的相对顺序不变。
    static void enqueue(Deque<String> line, String guest, boolean vip) {
        if (vip) {
            line.addFirst(guest);
        } else {
            line.addLast(guest);
        }
    }

    // 答案 Java40 两端交替出队
    // 先取队头，接着取队尾，不断交替，直到给定队列为空。返回实际出队顺序。
    // 人数为奇数时中间的人只出现一次。
    static List<String> alternate(Deque<String> line) {
        List<String> result = new ArrayList<>();
        while (!line.isEmpty()) {
            result.add(line.removeFirst());
            // 奇数个元素时，取走最后一个队头后不能再取队尾。
            if (!line.isEmpty()) result.add(line.removeLast());
        }
        return result;
    }

    // 答案 15-D 综合 · 去重与优先排队
    // 请求按到达顺序给出，以 ! 开头代表加急。去掉 ! 后同一名称只接收第一次，后续重复不改变原优先级。返回先加急后普通的队列，两组内部均按到达顺序，输入不可修改。
    static List<String> queue(List<String> requests) {
        Set<String> seen = new HashSet<>();
        List<String> urgent = new ArrayList<>();
        List<String> normal = new ArrayList<>();
        for (String request : requests) {
            boolean priority = request.startsWith("!");
            String name = priority ? request.substring(1) : request;
            if (!seen.add(name)) continue;
            // 两组各自尾插，避免连续 addFirst 颠倒加急请求的次序。
            if (priority) urgent.add(name);
            else normal.add(name);
        }
        urgent.addAll(normal);
        return urgent;
    }

    // 核对样例
    public static void main(String[] args) {
        test("Java37 字符去重", () -> {
            expect(Set.of('b', 'a', 'n'), distinct("banana"));
            expect(Set.of('你', '好'), distinct("你好你"));
            expect(Set.of(), distinct(""));
        });
        test("Java39 VIP 排队", () -> {
            Deque<String> line = new ArrayDeque<>(List.of("小明", "小军"));
            enqueue(line, "小红", true);
            enqueue(line, "小林", false);
            expect(List.of("小红", "小明", "小军", "小林"), List.copyOf(line));
        });
        test("Java40 两端交替出队", () -> {
            Deque<String> line = new ArrayDeque<>(List.of("甲", "乙", "丙", "丁", "戊"));
            expect(List.of("甲", "戊", "乙", "丁", "丙"), alternate(line));
            expect(true, line.isEmpty());
            expect(List.of(), alternate(line));
            expect(List.of("a", "d", "b", "c"), alternate(new ArrayDeque<>(List.of("a", "b", "c", "d"))));
        });
        test("15-D 综合 · 去重与优先排队", () -> {
            expect(List.of("B", "D", "A", "C"), queue(List.of("A", "!B", "!A", "C", "!D", "B")));
            expect(List.of("A"), queue(List.of("!A", "A", "!A")));
            expect(List.of(), queue(List.of()));
        });
    }
}
