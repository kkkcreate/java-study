package lesson07;

import java.util.Scanner;

import static support.Check.*;

public class BranchPractice {
    // Java05 商场满折
    // 原价为非负整数元。满 100、500、2000、5000 分别按全单 9、8、7、6 折计算。
    // 只享受最高一档优惠，未满 100 原价支付。最后舍掉不足一元的部分。
    static int payable(int amount) {
        // TODO 在这里写你的答案
        if (amount >= 5000) {
            return (int) (amount * 0.6);
        } else if (amount >= 2000) {
            return (int) (amount * 0.7);
        } else if (amount >= 500) {
            return (int) (amount * 0.8);
        } else if (amount >= 100) {
            return (int) (amount * 0.9);
        } else {
            return amount;
        }
    }

    // Java06 区间判断
    // 按题设计算 weightKg / (heightM * heightM)，身高为正。
    // 小于 18.5 返回“偏瘦”，[18.5, 20.9) 为“苗条”，[20.9, 24.9] 为“适中”，其余为“偏胖”。
    // 这些标签仅用于练习区间边界。
    static String category(double heightM, double weightKg) {
        // TODO 在这里写你的答案
        double result = weightKg / (heightM * heightM);
        if (result < 18.5) {
            return "偏瘦";
        } else if (result < 20.9) {
            return "苗条";
        } else if (result <= 24.9) {
            return "适中";
        } else {
            return "偏胖";
        }
    }

    // Java07 成绩等级
    // 用 switch 将 A、B、C、D 依次映射到优秀、良好、及格、不及格，其他字符串返回未知等级。
    static String grade(String letter) {
            // TODO 在这里写你的答案
        return switch(letter) {
            case "A" -> "优秀";
            case "B" -> "良好";
            case "C" -> "及格";
            case "D" -> "不及格";
            default -> "未知等级";
        };
    }

    // 07-A 读入与格式化
    // 第一行一个非负整数，第二行是可含空格的姓名。去掉姓名两端空白，编号至少三位补零，返回“编号/姓名”。编号后若缺少整行或第一项不是整数就返回“格式错误”。
    static String ticket(Scanner input) {
        // TODO 在这里写你的答案
        try {
            int num = input.nextInt();
            input.nextLine();
            String name = input.nextLine().trim();
            if (name.isEmpty()) {
                return "格式错误";
            }
            int count = 3 - Integer.toString(num).length();
            String z = count > 0 ? "0".repeat(count) : "";
            return String.format("%s/%s", z + num, name);
        } catch (Exception e) {
            return "格式错误";
        }
    }

    // 07-B 综合 · 菜单分发
    // 先判断是否退出，0 始终返回“退出”。1 查询任何人可用，2 新增、3 修改仅管理员可用，无权限返回“拒绝”，未知命令返回“重试”。用 if 和 switch 组合。
    static String menu(int option, boolean admin) {
        switch(option) {
            case 0:
                return "退出";
            case 1:
                return "查询";
            case 2,3:
                if (!admin) {
                    return "拒绝";
                } else if(option == 2) {
                    return "新增";
                } else {
                    return "修改";
                }
            default:
                return "重试";
        }

        // TODO 在这里写你的答案
    }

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
