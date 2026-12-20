package lesson07;

import java.util.Locale;
import java.util.Scanner;

import static support.Check.*;

/** 对照 {@link BranchPractice}。按题号查找解法，运行 main 核对样例。 */
public class BranchAnswer {
    // 答案 Java05 商场满折
    // 原价为非负整数元。满 100、500、2000、5000 分别按全单 9、8、7、6 折计算。
    // 只享受最高一档优惠，未满 100 原价支付。最后舍掉不足一元的部分。
    static int payable(int amount) {
        // 从高到低匹配。整数乘法配合最后一次除法可避免浮点舍入。
        int tenths;
        if (amount >= 5000) {
            tenths = 6;
        } else if (amount >= 2000) {
            tenths = 7;
        } else if (amount >= 500) {
            tenths = 8;
        } else if (amount >= 100) {
            tenths = 9;
        } else {
            return amount;
        }
        return (int) ((long) amount * tenths / 10);
    }

    // 答案 Java06 区间判断
    // 按题设计算 weightKg / (heightM * heightM)，身高为正。
    // 小于 18.5 返回“偏瘦”，[18.5, 20.9) 为“苗条”，[20.9, 24.9] 为“适中”，其余为“偏胖”。
    // 这些标签仅用于练习区间边界。
    static String category(double heightM, double weightKg) {
        double value = weightKg / (heightM * heightM);
        if (value < 18.5) return "偏瘦";
        if (value < 20.9) return "苗条";
        if (value <= 24.9) return "适中"; // 24.9 仍属于这一档
        return "偏胖";
    }

    // 答案 Java07 成绩等级
    // 用 switch 将 A、B、C、D 依次映射到优秀、良好、及格、不及格，其他字符串返回未知等级。
    static String grade(String letter) {
        // 箭头形式的 switch 表达式直接产生一个值，无需 break。
        return switch (letter) {
            case "A" -> "优秀";
            case "B" -> "良好";
            case "C" -> "及格";
            case "D" -> "不及格";
            default -> "未知等级";
        };
    }

    // 答案 07-A 读入与格式化
    // 第一行一个非负整数，第二行是可含空格的姓名。去掉姓名两端空白，编号至少三位补零，返回“编号/姓名”。编号后若缺少整行或第一项不是整数就返回“格式错误”。
    static String ticket(Scanner input) {
        if (!input.hasNextInt()) return "格式错误";
        int number = input.nextInt();
        if (number < 0 || !input.hasNextLine()) return "格式错误";
        input.nextLine(); // nextInt 没有消费这一行剩下的内容和换行符。
        if (!input.hasNextLine()) return "格式错误";
        String name = input.nextLine().strip();
        return String.format(Locale.ROOT, "%03d/%s", number, name);
    }

    // 答案 07-B 综合 · 菜单分发
    // 先判断是否退出，0 始终返回“退出”。1 查询任何人可用，2 新增、3 修改仅管理员可用，无权限返回“拒绝”，未知命令返回“重试”。用 if 和 switch 组合。
    static String menu(int option, boolean admin) {
        if (option == 0) return "退出";
        return switch (option) {
            case 1 -> "查询";
            case 2 -> admin ? "新增" : "拒绝";
            case 3 -> admin ? "修改" : "拒绝";
            default -> "重试";
        };
    }

    // 核对样例
    public static void main(String[] args) {
        test("Java05 商场满折", () -> {
            expect(99, payable(99));
            expect(90, payable(100));
            expect(449, payable(499));
            expect(400, payable(500));
            expect(1400, payable(2000));
            expect(3000, payable(5001));
        });
        test("Java06 区间判断", () -> {
            expect("偏瘦", category(2, 72));
            expect("苗条", category(1, 18.5));
            expect("适中", category(1, 20.9));
            expect("适中", category(1, 24.9));
            expect("偏胖", category(1, 25));
        });
        test("Java07 成绩等级", () -> {
            expect("优秀", grade("A"));
            expect("良好", grade("B"));
            expect("及格", grade("C"));
            expect("不及格", grade("D"));
            expect("未知等级", grade("a"));
        });
        test("07-A 读入与格式化", () -> {
            expect("007/Ada Lee", ticket(new Scanner("7\n Ada Lee \n")));
            expect("1234/林", ticket(new Scanner("1234\n林")));
            expect("格式错误", ticket(new Scanner("x\n林")));
            expect("格式错误", ticket(new Scanner("9")));
        });
        test("07-B 综合 · 菜单分发", () -> {
            expect("退出", menu(0, false));
            expect("查询", menu(1, false));
            expect("拒绝", menu(2, false));
            expect("拒绝", menu(3, false));
            expect("新增", menu(2, true));
            expect("修改", menu(3, true));
            expect("重试", menu(8, true));
        });
    }
}
