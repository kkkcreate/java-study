package lesson11;

import static support.Check.*;

/** 对照 {@link ConstructorPractice}。按题号查找解法，运行 main 核对样例。 */
public class ConstructorAnswer {
    // 答案 Java19 构造器与 getter
    // 补全 Data 的公开构造器和两个访问方法，区分同名参数与字段。
    // 让调用方能用两个 getter 得到正确的和，并验证没有交换 x 和 y。
    static class Data {
        private int x;
        private int y;

        public Data(int x, int y) {
            this.x = x; // this.x 是字段，右边的 x 是本次调用传进来的参数。
            this.y = y;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }
    }

    // 答案 Java21 子类构造器
    // Base 负责保存 x、y，Sub 多保存一个 z。只改子类构造器，使 calculate 能返回三数乘积。
    static class Base {
        final int x;
        final int y;

        Base(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    static class Sub extends Base {
        private final int z;

        Sub(int x, int y, int z) {
            super(x, y); // Java 17 中，显式调用父类构造器要放在第一句。
            this.z = z;
        }

        int calculate() {
            return x * y * z;
        }
    }

    // 答案 11-A JavaBean 与构造重载
    // 补齐私有字段、两个公开构造器和访问器。无参时昵称为“访客”，有参和 setter 都去掉首尾空白，空白字符串重置为“访客”。尽量复用同一处规则。
    public static class Profile {
        private String nickname;

        public Profile() {
            this("访客");
        }

        public Profile(String nickname) {
            setNickname(nickname);
        }

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            String clean = nickname.strip();
            this.nickname = clean.isEmpty() ? "访客" : clean;
        }
    }

    // 答案 11-B 综合 · 引用传递与对象复制
    // 给定一份已有资料，创建独立副本并更改副本昵称。不能修改原对象。即使新旧昵称相同也必须返回新实例。
    static Profile renameCopy(Profile source, String newName) {
        // Profile 只有昵称一个字段。即使新昵称相同，也要用 new 创建独立实例。
        return new Profile(newName);
    }

    // 核对样例
    public static void main(String[] args) {
        test("Java19 构造器与 getter", () -> {
            Data point = new Data(-3, 8);
            expect(-3, point.getX());
            expect(8, point.getY());
            expect(5, point.getX() + point.getY());
        });
        test("Java21 子类构造器", () -> {
            Sub item = new Sub(2, 3, 4);
            expect(2, item.x);
            expect(3, item.y);
            expect(24, item.calculate());
            expect(-12, new Sub(-1, 6, 2).calculate());
        });
        test("11-A JavaBean 与构造重载", () -> {
            Profile guest = new Profile();
            Profile user = new Profile(" 前端 ");
            expect("访客", guest.getNickname());
            expect("前端", user.getNickname());
            user.setNickname(" Java ");
            expect("Java", user.getNickname());
            expect("访客", guest.getNickname());
            user.setNickname("  ");
            expect("访客", user.getNickname());
        });
        test("11-B 综合 · 引用传递与对象复制", () -> {
            Profile source = new Profile("甲");
            Profile copy = renameCopy(source, " 乙 ");
            expect("甲", source.getNickname());
            expect("乙", copy.getNickname());
            expect(false, source == renameCopy(source, "甲"));
        });
    }
}
