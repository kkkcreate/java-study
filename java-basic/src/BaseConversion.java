public class BaseConversion {
    public static void main(String[] args) {
        int money = 10001;
        System.out.println(money + " 的二进制是：" + Integer.toBinaryString(money));
        System.out.println(money + " 的八进制是：" + Integer.toOctalString(money));
        System.out.println(money + " 的十六进制是：" + Integer.toHexString(money));
        System.out.println(money + " 的三进制是：" + Integer.toString(money, 3));

        // 二进制
        int a = 0b11;
        // 八进制
        int b = 0276;
        // 十六进制
        int c = 0xAE;

        System.out.println("0b11的十进制是：" + Integer.parseInt(Integer.toString(a)));
        System.out.println("0276的十进制是：" + Integer.parseInt(Integer.toString(b)));
        System.out.println("0xAE的十进制是：" + Integer.parseInt(Integer.toString(c)));
    }
}
