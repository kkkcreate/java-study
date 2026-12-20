package lesson24;

import static support.Check.*;

/** 对照 {@link AbstractionPractice}。按题号查找解法，运行 main 核对样例。 */
public class AbstractionAnswer {
    // 答案 Java25 实现抽象方法
    // 在 Sub 中实现两数求和及整数平均值。父类用和除以平均值，输入保证平均值不为 0。
    // 这里的除法均为整数除法。不要把结果固定成 2。
    abstract static class Base {
        abstract int sum(int x, int y);
        abstract int avg(int x, int y);

        final int calculate(int x, int y) {
            return sum(x, y) / avg(x, y);
        }
    }

    static class Sub extends Base {
        @Override int sum(int x, int y) {
            return x + y;
        }

        @Override int avg(int x, int y) {
            return sum(x, y) / 2; // 整数除法向零截断，父类再用这个值作除数。
        }
    }

    // 答案 Java26 实现接口
    // 为本题的 Comparator 接口实现 max，返回两个整数中较大的那个。注意负数和相等的情形。
    interface Comparator {
        int max(int a, int b);
    }

    static class ComparatorImpl implements Comparator {
        @Override
        public int max(int a, int b) {
            return a >= b ? a : b;
        }
    }

    // 答案 24-A 接口的静态方法与默认方法
    // clean 去掉两端空白，null 变成空串。默认方法 title 复用它，为非空名字加前缀“用户/”，空白时返回“匿名”。
    interface Display {
        static String clean(String text) {
            return text == null ? "" : text.strip();
        }

        default String title(String name) {
            String value = clean(name);
            return value.isEmpty() ? "匿名" : "用户/" + value;
        }
    }

    // 答案 24-B 综合 · 成员内部类与接口
    // 给 Page 的成员内部类实现 Caption。直接使用所属页面的 prefix 加上参数 text。再用一个匿名实现给 text 添加中括号。
    interface Caption { String show(String text); }

    static class Page {
        private final String prefix;
        Page(String prefix) { this.prefix = prefix; }

        class Line implements Caption {
            @Override
            public String show(String text) {
                return Page.this.prefix + text; // 成员内部类绑定一个具体的 Page 实例。
            }
        }
    }

    static Caption brackets() {
        return new Caption() {
            @Override
            public String show(String text) {
                return "[" + text + "]";
            }
        };
    }

    // 核对样例
    public static void main(String[] args) {
        test("Java25 实现抽象方法", () -> {
            Base sub = new Sub();
            expect(9, sub.sum(4, 5));
            expect(4, sub.avg(4, 5));
            expect(3, sub.calculate(1, 2));
            expect(2, sub.calculate(4, 6));
        });
        test("Java26 实现接口", () -> {
            Comparator comparator = new ComparatorImpl();
            expect(-2, comparator.max(-7, -2));
            expect(9, comparator.max(9, 4));
            expect(1, comparator.max(1, 1));
        });
        test("24-A 接口的静态方法与默认方法", () -> {
            Display d = new Display() {};
            expect("", Display.clean(null));
            expect("匿名", d.title("  "));
            expect("用户/甲", d.title(" 甲 "));
        });
        test("24-B 综合 · 成员内部类与接口", () -> {
            Caption a = new Page("商品/").new Line();
            Caption b = new Page("订单/").new Line();
            expect("商品/详情", a.show("详情"));
            expect("订单/详情", b.show("详情"));
            expect("[详情]", brackets().show("详情"));
        });
    }
}
