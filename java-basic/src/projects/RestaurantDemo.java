package projects;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

// 用固定命令重放一次操作。熟悉流程后，可以把输入换成 System.in。
public class RestaurantDemo {
    record Dish(String name, int cents) {}

    static void preview(List<Dish> cart) {
        int total = 0;
        for (int line = 0; line < cart.size(); line++) {
            Dish dish = cart.get(line);
            System.out.printf("%d. %s%n", line + 1, dish.name());
            total += dish.cents();
        }
        System.out.printf(Locale.ROOT, "小计 %.2f 元%n", total / 100.0);
    }

    public static void main(String[] args) {
        List<Dish> menu = List.of(new Dish("面", 1050), new Dish("茶", 300));
        List<Dish> cart = new ArrayList<>();
        // 正数点菜，-1 查看，-2 清空，0 退出。最后一条点菜命令不应执行。
        try (Scanner input = new Scanner("1 2 2 -1 9 -2 -1 0 1")) {
            while (input.hasNextInt()) {
                int command = input.nextInt();
                switch (command) {
                    case 0 -> { return; }
                    case -1 -> preview(cart);
                    case -2 -> cart.clear();
                    default -> {
                        if (command > 0 && command <= menu.size()) {
                            cart.add(menu.get(command - 1));
                        } else {
                            System.out.println("无效菜号 " + command);
                        }
                    }
                }
            }
        }
    }
}
