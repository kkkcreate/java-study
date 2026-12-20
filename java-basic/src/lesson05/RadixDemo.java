package lesson05;

public class RadixDemo {
    // ① 同一个整数可以用四种字面量书写。源码里的前导 0 会改变进制。
    static void literals() {
        int binary = 0b101010;
        int octal = 052;
        int decimal = 42;
        int hex = 0x2A;
        System.out.printf("四种写法的十进制值 %d %d %d %d%n", binary, octal, decimal, hex);
        System.out.println("源码 010 = " + 010 + "，十进制文本 010 = " + Integer.parseInt("010"));
    }

    // ② 数值转文本，再从文本还原数值。parseInt 的第二个参数描述输入。
    static void roundTrip(int value) {
        System.out.println("二进制 " + Integer.toBinaryString(value));
        System.out.println("八进制 " + Integer.toOctalString(value));
        System.out.println("十六进制 " + Integer.toHexString(value));
        for (int base : new int[]{2, 3, 8, 10, 16, 36}) {
            String digits = Integer.toString(value, base);
            int restored = Integer.parseInt(digits, base);
            System.out.printf("%d 进制的 %s 还原成 %d%n", base, digits, restored);
        }
    }

    // ③ 带符号的数字文本与 int 的 32 位补码表示。负数时两种输出不同。
    static void signsAndErrors() {
        System.out.println("带符号 " + Integer.toString(-5, 2));
        String bits = Integer.toBinaryString(-5);
        System.out.println("32 位 " + bits + "，按位还原 " + Integer.parseUnsignedInt(bits, 2));
        System.out.println("0x 前缀可交给 decode " + Integer.decode("0x2A"));
        try {
            Integer.parseInt("102", 2);
        } catch (NumberFormatException ex) {
            System.out.println("二进制只能含 0 和 1，102 无法解析");
        }
    }

    public static void main(String[] args) {
        literals();
        roundTrip(42);
        signsAndErrors();
        // 前端颜色 #2A80FF 的红、绿、蓝三段都是十六进制。
        String color = "#2A80FF";
        int red = Integer.parseInt(color.substring(1, 3), 16);
        int green = Integer.parseInt(color.substring(3, 5), 16);
        int blue = Integer.parseInt(color.substring(5, 7), 16);
        System.out.printf("rgb(%d, %d, %d)%n", red, green, blue);
        System.out.printf("还原 #%02X%02X%02X%n", red, green, blue);
        System.out.println("十六进制 FF 与二进制 11111111 相等吗 " + (0xFF == 0b11111111));
    }
}
