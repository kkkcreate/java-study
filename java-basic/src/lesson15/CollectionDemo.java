package lesson15;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class CollectionDemo {
    // Set 回答“出现过吗”，Map 回答“各出现几次”，Deque 保留待处理的顺序。
    static void requests() {
        var counts = new java.util.LinkedHashMap<String, Integer>();
        Deque<String> waiting = new ArrayDeque<>();
        for (String path : List.of("/list", "/add", "/list")) {
            if (!counts.containsKey(path)) {
                waiting.addLast(path);
            }
            counts.merge(path, 1, Integer::sum);
        }
        System.out.println("请求次数 " + counts);
        System.out.println("查看队头 " + waiting.peekFirst() + "，队列不变 " + waiting);
        while (!waiting.isEmpty()) {
            String path = waiting.pollFirst();
            System.out.println("处理 " + path + "，累计 " + counts.get(path) + " 次");
        }
        System.out.println("空队列 pollFirst 返回 " + waiting.pollFirst());
    }

    public static void main(String[] args) {
        requests();
        List<String> events = List.of("刷新", "保存", "刷新");
        Iterator<String> iterator = events.iterator();
        Set<String> seen = new HashSet<>();
        while (iterator.hasNext()) {
            String event = iterator.next();
            System.out.println(event + " 是首次触发吗 " + seen.add(event));
        }
        // HashSet 不承诺遍历顺序。要从两端处理任务，用双端队列。
        Deque<String> tasks = new ArrayDeque<>(events);
        tasks.addFirst("登录");
        System.out.println("首先 " + tasks.removeFirst());
        System.out.println("末尾 " + tasks.removeLast());
        System.out.println("剩下 " + tasks);
    }
}
