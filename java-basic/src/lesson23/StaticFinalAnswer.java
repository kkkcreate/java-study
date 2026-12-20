package lesson23;

import static support.Check.*;

/** 对照 {@link StaticFinalPractice}。按题号查找解法，运行 main 核对样例。 */
public class StaticFinalAnswer {
    // 答案 Java27 选择重写点
    // 父类的 getY 和 sum 不可重写。只改子类的 getX，使 sum 的结果为 x 的十倍加 y。
    // 不要在子类中重复声明 x。
    static class Base {
        private final int x;
        private final int y;

        Base(int x, int y) {
            this.x = x;
            this.y = y;
        }

        int getX() { return x; }
        final int getY() { return y; }
        final int sum() { return getX() + getY(); }
    }

    static class Sub extends Base {
        Sub(int x, int y) { super(x, y); }

        @Override
        int getX() {
            return super.getX() * 10; // 父类的 sum() 运行时仍会调用重写后的 getX()。
        }
    }

    // 答案 Java28 单例
    // 构造器保持私有。补充静态字段和 getInstance，让调用者每次都获得同一个非空对象。
    // 本题只考虑单线程，用 == 检查对象身份。
    static class Singleton {
        private static final Singleton INSTANCE = new Singleton();

        private Singleton() {}

        static Singleton getInstance() {
            return INSTANCE;
        }
    }

    // 答案 23-A 不可重新赋值的引用
    // nums 引用是 final，仍能修改元素。用原地交换把第一项和最后一项对调，长度不足 2 不操作。
    static void swapEnds(final int[] nums) {
        if (nums.length < 2) return;
        int last = nums.length - 1;
        int first = nums[0];
        nums[0] = nums[last];
        nums[last] = first; // final 限制重新赋值，数组元素仍然可写。
    }

    // 答案 23-B 综合 · 静态工厂与实例常量
    // 通过静态工厂创建不可继承的订单号对象。补一个私有静态计数器，从 1 开始递增。每个对象只能在构造时确定一次自己的编号。
    static final class Order {
        private static int count; // 所有订单共用一个计数器
        final int number;         // 每个订单保留创建时的编号

        private Order(int number) { this.number = number; }

        static Order create() {
            return new Order(++count);
        }
    }

    // 核对样例
    public static void main(String[] args) {
        test("Java27 选择重写点", () -> {
            expect(23, new Sub(2, 3).sum());
            expect(-9, new Sub(-1, 1).sum());
            expect(5, new Base(2, 3).sum());
        });
        test("Java28 单例", () -> {
            Singleton first = Singleton.getInstance();
            expect(true, first != null);
            expect(true, first == Singleton.getInstance());
        });
        test("23-A 不可重新赋值的引用", () -> {
            int[] a = {1, 2, 3, 4};
            swapEnds(a);
            expect(new int[]{4, 2, 3, 1}, a);
            swapEnds(new int[0]);
            int[] one = {8};
            swapEnds(one);
            expect(new int[]{8}, one);
        });
        test("23-B 综合 · 静态工厂与实例常量", () -> {
            Order a = Order.create();
            Order b = Order.create();
            expect(1, a.number);
            expect(2, b.number);
            expect(false, a == b);
        });
    }
}
