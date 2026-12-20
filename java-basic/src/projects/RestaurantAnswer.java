package projects;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import static support.Check.*;

/** 对照 {@link RestaurantPractice}。按题号查找解法，运行 main 核对样例。 */
public class RestaurantAnswer {
    record Dish(int code, String name, int cents) {}

    private static final Dish RICE = new Dish(1, "米饭", 200);
    private static final Dish SOUP = new Dish(2, "番茄汤", 1250);
    private static final List<Dish> MENU = List.of(RICE, SOUP, new Dish(3, "青菜", 800));
    private final List<Dish> cart = new ArrayList<>();

    // 答案 点菜 1 · 分支、查找与列表
    // 初始化菜单见 MENU。根据菜号点一份菜，按点菜顺序放入购物车。重复点菜允许，无效编号返回 false，购物车不变。
    boolean order(int code) {
        for (Dish dish : MENU) {
            if (dish.code() == code) {
                cart.add(dish);
                return true;
            }
        }
        return false;
    }

    // 答案 点菜 2 · 集合与下标
    // 返回已点菜品的快照。按显示行号移除一份菜，行号从 1 起，和菜单编号无关。
    // 越界返回 false。移除后，之前展示的快照不能跟着变化。
    List<Dish> items() {
        // List.copyOf 保存本次快照，之后的退菜不会影响已展示的列表。
        return List.copyOf(cart);
    }

    boolean cancel(int line) {
        if (line < 1 || line > cart.size()) return false;
        cart.remove(line - 1);
        return true;
    }

    // 答案 点菜 3 · 累计与状态管理
    // 返回本次应付总金额，单位为分。结账后清空已点菜品，空单返回 0，不能重复收费。
    // 加练  写一个循环菜单支持查看菜单、点菜、查看已点、按行退菜、结账和退出。展示时按元保留两位小数。
    // 手动验收  点两份汤和一份饭，撤回第二份汤，结账 14.50 元，再次结账应为 0.00 元。
    int checkout() {
        int total = 0;
        for (Dish item : cart) {
            total += item.cents();
        }
        cart.clear(); // 先求和再清空，防止重复结账
        return total;
    }

    // 答案 点菜 4 · 综合命令处理
    // 逐项执行命令。正数为菜单编号，负数表示撤回对应行（-2 撤回第 2 行），0 结账并记录本次金额，EXIT 立即结束。
    // 无效文本、菜号和行号都跳过。返回历次结账金额列表，单位分。退出时保留未结账的菜品，复用前面的方法。
    List<Integer> run(List<String> commands) {
        List<Integer> bills = new ArrayList<>();
        for (String command : commands) {
            if ("EXIT".equals(command)) break;
            try {
                int code = Integer.parseInt(command);
                if (code > 0) order(code);
                else if (code < 0) cancel(-code);
                else bills.add(checkout());
            } catch (NumberFormatException ignored) {
                // 非数字命令不改变购物车。
            }
        }
        return bills;
    }

    // 答案 点菜 菜单
    // 运行 projects.RestaurantAnswer console。菜单显示菜号，购物车显示从 1 开始的行号。
    private static void show(List<Dish> dishes, boolean ordered) {
        for (int i = 0; i < dishes.size(); i++) {
            Dish dish = dishes.get(i);
            int number = ordered ? i + 1 : dish.code();
            System.out.printf(Locale.ROOT, "%d %s %.2f 元%n", number, dish.name(), dish.cents() / 100.0);
        }
    }

    void menu(Scanner input) {
        while (true) {
            System.out.println("1 菜单  2 点菜  3 已点  4 退菜  5 结账  0 退出");
            if (!input.hasNextLine()) return;
            String command = input.nextLine().strip();
            switch (command) {
                case "0" -> { return; }
                case "1" -> show(MENU, false);
                case "3" -> show(items(), true);
                case "2", "4" -> {
                    boolean adding = command.equals("2");
                    System.out.println(adding ? "输入菜号" : "输入要退的行号");
                    if (!input.hasNextLine()) return;
                    try {
                        int number = Integer.parseInt(input.nextLine().strip());
                        boolean changed = adding ? order(number) : cancel(number);
                        System.out.println(changed ? "已更新" : "编号无效");
                    } catch (NumberFormatException error) {
                        System.out.println("请输入整数");
                    }
                }
                case "5" -> System.out.printf(Locale.ROOT, "应付 %.2f 元%n", checkout() / 100.0);
                default -> System.out.println("请输入 0～5");
            }
        }
    }

    // 核对样例
    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("console")) {
            new RestaurantAnswer().menu(new Scanner(System.in));
            return;
        }
        test("点菜 1 · 分支、查找与列表", () -> {
            var table = new RestaurantAnswer();
            expect(false, table.order(9));
            expect(true, table.order(2));
            expect(true, table.order(2));
            expect(true, table.order(1));
            expect(List.of(SOUP, SOUP, RICE), table.cart);
        });
        test("点菜 2 · 集合与下标", () -> {
            var table = new RestaurantAnswer();
            table.cart.addAll(List.of(SOUP, RICE, SOUP));
            var before = table.items();
            expect(false, table.cancel(0));
            expect(false, table.cancel(4));
            expect(true, table.cancel(2));
            expect(List.of(SOUP, SOUP), table.items());
            expect(List.of(SOUP, RICE, SOUP), before);
        });
        test("点菜 3 · 累计与状态管理", () -> {
            var table = new RestaurantAnswer();
            expect(0, table.checkout());
            table.cart.addAll(List.of(RICE, SOUP, SOUP));
            expect(2700, table.checkout());
            expect(true, table.cart.isEmpty());
            expect(0, table.checkout());
        });
        test("点菜 4 · 综合命令处理", () -> {
            var table = new RestaurantAnswer();
            var bills = table.run(List.of("2", "2", "1", "9", "x", "-2", "-9", "0", "0", "3", "EXIT", "0"));
            expect(List.of(1450, 0), bills);
            expect(List.of(MENU.get(2)), table.items());
            expect(List.of(1000), table.run(List.of("1", "0")));
            expect(List.of(), table.items());
        });
    }
}
