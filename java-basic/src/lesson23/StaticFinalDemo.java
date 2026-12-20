package lesson23;

public class StaticFinalDemo {
    static final class Ticket {
        static final String PREFIX = "T";
        private static int next;
        final String id;

        static {
            next = 100;
            System.out.println("静态初始化只执行一次");
        }

        Ticket() {
            id = PREFIX + next++;
        }

        static int nextNumber() {
            return next;
        }
    }

    static class Template {
        // final 锁定校验流程，允许子类重写具体的格式方法。
        final String display(String text) {
            return text.isBlank() ? "空" : format(text.strip());
        }

        String format(String text) { return text; }
    }

    static final class Upper extends Template {
        @Override String format(String text) {
            return text.toUpperCase(java.util.Locale.ROOT);
        }
    }

    static void modifiers() {
        Template t = new Upper();
        System.out.println("最终方法内仍能多态调用 " + t.display(" java "));
        System.out.println("空白仍受父类约束 " + t.display(" "));
        // 试着让另一个类继承 Upper，或在 Upper 里声明同签名的 display，观察编译错误。
        // 静态方法没有 this，不能直接读取实例字段。取消下面的注释试试。
        // System.out.println(this);
    }

    public static void main(String[] args) {
        modifiers();
        Ticket first = new Ticket();
        Ticket second = new Ticket();
        System.out.println(first.id + "、" + second.id + "，下一个编号 " + Ticket.nextNumber());
        final int[] cart = {2};
        cart[0]++; // final 限制的是重新赋值，与 JS 的 const 类似。数组内容仍能改。
        System.out.println("数量 " + cart[0]);
    }
}
