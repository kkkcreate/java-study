package lesson07;

import java.util.Scanner;

public class BranchDemo {
    static void readLine() {
        // nextInt 读完数字后，行尾仍留在输入里。nextLine 可以保留姓名中间的空格。
        try (Scanner form = new Scanner("2\nAda Lee\n")) {
            int page = form.nextInt();
            form.nextLine();
            String name = form.nextLine();
            System.out.printf("第 %02d 页，姓名 [%s]%n", page, name);
        }
    }

    static void route(String method, boolean loggedIn) {
        if (!loggedIn) {
            System.out.println("请登录");
        } else if (method.equals("GET")) {
            System.out.println("查询");
        } else {
            // 传统 switch 的两个 case 共用一段处理代码。移除 break 看看输出。
            switch (method) {
                case "POST":
                case "PUT":
                    System.out.println("写入");
                    break;
                default:
                    System.out.println("不支持的方法");
            }
        }
    }

    public static void main(String[] args) {
        readLine();
        route("GET", false);
        route("GET", true);
        route("POST", true);
        route("PATCH", true);
        // 用一行表单数据模拟键盘输入，重复运行无需手动输入。想试键盘可换成 new Scanner(System.in)。
        try (Scanner input = new Scanner("001 85")) {
            String id = input.next();
            int score = input.nextInt();
            if (score < 0 || score > 100) {
                System.out.println("成绩超出范围");
                return;
            }
            System.out.printf("%s 的分数是 %d，%s%n", id, score, badge(score));
        }
    }

    static String badge(int score) {
        // Java 17 的 switch 表达式直接返回值，箭头分支不会贯穿到下一项。
        return switch (score / 10) {
            case 10, 9 -> "金牌";
            case 8 -> "银牌";
            default -> "继续练习";
        };
    }
}
