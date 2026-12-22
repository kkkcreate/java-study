package lesson11;

import static support.Check.*;

public class ConstructorPractice {
    // Java19 构造器与 getter
    // 补全 Data 的公开构造器和两个访问方法，区分同名参数与字段。
    // 让调用方能用两个 getter 得到正确的和，并验证没有交换 x 和 y。
    static class Data {
        private int x;
        private int y;

        public Data(int x, int y) {
            // TODO
            this.x = x;
            this.y = y;
        }

        public int getX() {
            // TODO
            return x;
        }

        public int getY() {
            // TODO
            return y;
        }
    }

    // Java21 子类构造器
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
            super(x, y); // TODO 把占位参数换掉，并完成第三个字段的初始化。
            this.z = z;
        }

        int calculate() {
            return x * y * z;
        }
    }

    // 11-A JavaBean 与构造重载
    // 补齐私有字段、两个公开构造器和访问器。无参时昵称为“访客”，有参和 setter 都去掉首尾空白，空白字符串重置为“访客”。尽量复用同一处规则。
    public static class Profile {
        private String nickname;
        public Profile() {
            // TODO
            this("访客");
        }
        public Profile(String nickname) {
            // TODO
            this.setNickname(nickname);
        }
        public String getNickname() {
            // TODO
            return nickname;
        }
        public void setNickname(String nickname) {
            // TODO
            String name = nickname.strip();
            this.nickname = name.isEmpty() ? "访客" : name;
        }
    }

    // 11-B 综合 · 引用传递与对象复制
    // 给定一份已有资料，创建独立副本并更改副本昵称。不能修改原对象。即使新旧昵称相同也必须返回新实例。
    static Profile renameCopy(Profile source, String newName) {
        // TODO 在这里写你的答案
        return new Profile(newName);
    }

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
