package lesson13;

import static support.Check.*;

/** 对照 {@link ScopePractice}。按题号查找解法，运行 main 核对样例。 */
public class ScopeAnswer {
    // 答案 加练 多个页面的点击计数
    // 每次 click 都让当前页面和全站各增加一次点击。返回“当前页面累计/全站累计”。
    // 请自行决定哪些字段应当用 static，避免创建第二个页面时重置全站计数。
    static class Page {
        private int clicks;       // 每个页面独立保存
        private static int total; // 所有页面共享

        String click() {
            clicks++;
            total++;
            return clicks + "/" + total;
        }
    }

    // 答案 13-A 同名变量与默认值
    // 保留字段初始默认值。用 this 更新同名字段，并用局部变量保存和返回修改前的内容。
    static class Draft {
        String owner;
        String replace(String owner) {
            String previous = this.owner; // 第一次读取引用字段时默认值为 null。
            this.owner = owner;
            return previous;
        }
    }

    // 答案 13-B 综合 · 类计数和实例编号
    // 给每张 Ticket 分配从 1 递增的独立编号。label 返回“我的编号/累计创建数”。多次查询不能重复编号或改变计数。请自行区分静态字段、实例字段和局部变量。
    static class Ticket {
        private static int total;
        private final int number = ++total; // 只在创建实例时计算一次

        String label() {
            return number + "/" + total;
        }
    }

    // 核对样例
    public static void main(String[] args) {
        test("加练 多个页面的点击计数", () -> {
            Page home = new Page();
            expect("1/1", home.click());
            Page product = new Page();
            expect("1/2", product.click());
            expect("2/3", home.click());
        });
        test("13-A 同名变量与默认值", () -> {
            Draft draft = new Draft();
            expect(null, draft.replace("甲"));
            expect("甲", draft.replace("乙"));
            expect("乙", draft.owner);
            expect(null, new Draft().owner);
        });
        test("13-B 综合 · 类计数和实例编号", () -> {
            Ticket a = new Ticket();
            expect("1/1", a.label());
            Ticket b = new Ticket();
            expect("1/2", a.label());
            expect("2/2", b.label());
            expect("2/2", b.label());
        });
    }
}
