package lesson15;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo {
    static void operations() {
        ArrayList<String> tabs = new ArrayList<>(8); // 初始容量为 8，元素个数仍是 0。
        System.out.println("空列表 " + tabs.isEmpty() + "，长度 " + tabs.size());
        tabs.addAll(List.of("首页", "订单", "首页"));
        System.out.println("首个和末个首页 " + tabs.indexOf("首页") + " " + tabs.lastIndexOf("首页"));
        System.out.println("旧标题 " + tabs.set(1, "详情") + "，存在首页 " + tabs.contains("首页"));
        List<String> view = tabs.subList(0, 2);
        List<String> snapshot = new ArrayList<>(view);
        view.set(0, "商品");
        System.out.println("视图改动原表 " + tabs + "，独立副本 " + snapshot);
        // 删除当前项时使用迭代器自己的 remove，避免边遍历边调用 tabs.remove。
        var it = tabs.iterator();
        while (it.hasNext()) {
            if (it.next().equals("详情")) {
                it.remove();
            }
        }
        System.out.println("删后 " + tabs + "，转数组长度 " + tabs.toArray(String[]::new).length);
        tabs.clear();
        System.out.println("清空后 " + tabs.size());
    }

    public static void main(String[] args) {
        operations();
        // 泛型需要包装类型 Integer。List.of 创建的列表不可增删，复制后再编辑。
        List<Integer> scores = new ArrayList<>(List.of(60, 80, 90));
        scores.add(80);
        scores.add(1, 77);
        scores.set(0, 61);
        System.out.println("共 " + scores.size() + " 项，首项 " + scores.get(0));
        scores.remove(1);                   // 删除下标 1 的元素
        scores.remove(Integer.valueOf(80)); // 删除第一个值等于 80 的元素
        System.out.println("剩下 " + scores);
        scores.removeIf(score -> score < 70);
        for (int score : scores) {
            System.out.println("保留 " + score);
        }
        // 对照 JS filter，removeIf 会直接改动列表。
    }
}
