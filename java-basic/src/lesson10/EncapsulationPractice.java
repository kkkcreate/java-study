package lesson10;

import static support.Check.*;

public class EncapsulationPractice {
    // Java20 封装年龄
    // 给 Person 添加私有年龄，用 setter 把小于 0 的值修正为 0，超过 200 的修正为 200。
    // getter 应读到最近一次设置后的结果。
    static class Person {
        // TODO 增加字段，再实现两个方法。
        private int age;
        public void setAge(int age) {
            this.age = validAge(age);
        }

        public int getAge() {
            return age;
        }

        private int validAge(int value) {
            if (value < 0) return 0;
            return Math.min(200, value);
        }
    }

    // 10-A 封装与对象独立性
    // 给每个 Wallet 定义私有余额，初始为 0。change 接收带正负号的变动，若更新后为负数就拒绝，返回 false，余额不变。假设加法不溢出。
    static class Wallet {
        private int balance;

        public int balance() { return balance; }

        boolean change(int delta) {
            // TODO
            int value = balance + delta;
            if (value < 0) return false;
            balance = value;
            return true;
        }
    }

    public static void main(String[] args) {
        test("Java20 封装年龄", () -> {
            Person person = new Person();
            person.setAge(22);
            expect(22, person.getAge());
            person.setAge(-1);
            expect(0, person.getAge());
            person.setAge(201);
            expect(200, person.getAge());
        });
        test("10-A 封装与对象独立性", () -> {
            Wallet a = new Wallet();
            Wallet b = new Wallet();
            expect(true, a.change(100));
            expect(true, a.change(-80));
            expect(false, a.change(-21));
            expect(20, a.balance());
            expect(0, b.balance());
            expect(true, a.change(-20));
        });
    }
}
