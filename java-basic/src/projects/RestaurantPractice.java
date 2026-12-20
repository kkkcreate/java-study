package projects;

import java.util.ArrayList;
import java.util.List;

import static support.Check.*;

public class RestaurantPractice {
    record Dish(int code, String name, int cents) {}

    private static final Dish RICE = new Dish(1, "米饭", 200);
    private static final Dish SOUP = new Dish(2, "番茄汤", 1250);
    private static final List<Dish> MENU = List.of(RICE, SOUP, new Dish(3, "青菜", 800));
    private final List<Dish> cart = new ArrayList<>();

    // 点菜 1 · 分支、查找与列表
    // 初始化菜单见 MENU。根据菜号点一份菜，按点菜顺序放入购物车。重复点菜允许，无效编号返回 false，购物车不变。
    boolean order(int code) {
        throw todo(); // TODO
    }

    // 点菜 2 · 集合与下标
    // 返回已点菜品的快照。按显示行号移除一份菜，行号从 1 起，和菜单编号无关。
    // 越界返回 false。移除后，之前展示的快照不能跟着变化。
    List<Dish> items() {
        throw todo(); // TODO
    }

    boolean cancel(int line) {
        throw todo(); // TODO
    }

    // 点菜 3 · 累计与状态管理
    // 返回本次应付总金额，单位为分。结账后清空已点菜品，空单返回 0，不能重复收费。
    // 加练  写一个循环菜单支持查看菜单、点菜、查看已点、按行退菜、结账和退出。展示时按元保留两位小数。
    // 手动验收  点两份汤和一份饭，撤回第二份汤，结账 14.50 元，再次结账应为 0.00 元。
    int checkout() {
        throw todo(); // TODO
    }

    // 点菜 4 · 综合命令处理
    // 逐项执行命令。正数为菜单编号，负数表示撤回对应行（-2 撤回第 2 行），0 结账并记录本次金额，EXIT 立即结束。
    // 无效文本、菜号和行号都跳过。返回历次结账金额列表，单位分。退出时保留未结账的菜品，复用前面的方法。
    List<Integer> run(List<String> commands) {
        throw todo(); // TODO
    }

    public static void main(String[] args) {
        test("点菜 1 · 分支、查找与列表", () -> {
            var table = new RestaurantPractice();
            expect(false, table.order(9));
            expect(true, table.order(2));
            expect(true, table.order(2));
            expect(true, table.order(1));
            expect(List.of(SOUP, SOUP, RICE), table.cart);
        });
        test("点菜 2 · 集合与下标", () -> {
            var table = new RestaurantPractice();
            table.cart.addAll(List.of(SOUP, RICE, SOUP));
            var before = table.items();
            expect(false, table.cancel(0));
            expect(false, table.cancel(4));
            expect(true, table.cancel(2));
            expect(List.of(SOUP, SOUP), table.items());
            expect(List.of(SOUP, RICE, SOUP), before);
        });
        test("点菜 3 · 累计与状态管理", () -> {
            var table = new RestaurantPractice();
            expect(0, table.checkout());
            table.cart.addAll(List.of(RICE, SOUP, SOUP));
            expect(2700, table.checkout());
            expect(true, table.cart.isEmpty());
            expect(0, table.checkout());
        });
        test("点菜 4 · 综合命令处理", () -> {
            var table = new RestaurantPractice();
            var bills = table.run(List.of("2", "2", "1", "9", "x", "-2", "-9", "0", "0", "3", "EXIT", "0"));
            expect(List.of(1450, 0), bills);
            expect(List.of(MENU.get(2)), table.items());
            expect(List.of(1000), table.run(List.of("1", "0")));
            expect(List.of(), table.items());
        });
    }
}
