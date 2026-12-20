package lesson04;

public class TypeDemo {
    // ① 八种基本类型。标识符区分大小写，不能以数字开头，也不能把 class 用作变量名。
    private static void primitives() {
        byte retries = 3;
        short year = 2026;
        int views = 100_000;
        long bytes = 3_000_000_000L;
        float ratio = 0.25F;
        double amount = 12.50;
        char level = 'A';
        boolean visible = true;
        System.out.printf("%d 次，%d 年，%d 次浏览，%d 字节，%.2f，%.2f 元，%c，%b%n",
                retries, year, views, bytes, ratio, amount, level, visible);
        System.out.println("字符参与算术 " + (level + 1) + "，转回字符 " + (char) (level + 1));
        System.out.println("byte 范围 " + Byte.MIN_VALUE + " 到 " + Byte.MAX_VALUE);
    }

    // ② 先算后转会丢失信息。整数乘法也可能在赋值给 long 之前就溢出。
    private static void conversions() {
        int count = 50_000;
        long tooLate = count * count;
        long enough = (long) count * count;
        System.out.println("先乘再赋值 " + tooLate + "，先提升类型 " + enough);
        System.out.println("窄化 130 为 byte 后是 " + (byte) 130);
        String text = "007";
        Integer boxed = Integer.valueOf(text);
        int number = boxed; // 自动拆箱。若 boxed 为 null，拆箱会失败。
        System.out.println(text + " -> " + number + " -> " + String.valueOf(number));
        System.out.println("开关 " + Boolean.parseBoolean("TRUE") + "，数字 1 " + Boolean.parseBoolean("1"));
    }

    // ③ 字段有默认值，局部变量必须先赋值。final 引用不能再次赋值，所指对象仍可修改。
    private static void references() {
        final StringBuilder draft = new StringBuilder("A");
        StringBuilder alias = draft;
        alias.append("B");
        System.out.println("共享对象 " + draft + "，同一引用 " + (draft == alias));
        int first = 10;
        int second = first;
        second++;
        System.out.println("基本类型分别是 " + first + " 和 " + second);
        final int MAX_RETRIES = 3;
        System.out.println("最大重试次数 " + MAX_RETRIES);
    }

    public static void main(String[] args) {
        primitives();
        conversions();
        references();
        // 补充已有的 VariableDemo。表单传来的学号保留前导零，分数才转成数字。
        String id = "001";
        int score = Integer.parseInt("85");
        boolean passed = score >= 60;
        byte attempts = 2;
        final char grade = 'B';
        double widened = score;
        System.out.printf("%s 第 %d 次，成绩 %.1f，等级 %c，及格 %b%n", id, attempts, widened, grade, passed);
        System.out.println("截断 -2.8 得到 " + (int) -2.8);
        System.out.println("四舍五入 2.8 得到 " + Math.round(2.8));
    }
}
