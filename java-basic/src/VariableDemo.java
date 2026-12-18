public class VariableDemo {
    public static final String LANG = "Java";

    public static void main(String[] args) {
        int age = 18;
        long money = 3000000L;
        short a = 1;
        float b = 1.2F;
        double c = 3.14;
        char d = '1';
        String name = "Jerry";

        final int GROUP_LIMIT = 60;

        // 转字符串
        System.out.println(Integer.toString(age));
        System.out.println(Long.toString(money));
        System.out.println(Short.toString(a));
        System.out.println(Float.toString(b));
        System.out.println(Double.toString(c));
        System.out.println(Character.toString(d));

        System.out.println(age + "");

        System.out.println(String.valueOf(age));

        // 字符串转其余类型
        String numStr = "123";
        System.out.println(Integer.parseInt(numStr));
        System.out.println(Double.parseDouble(numStr));
        System.out.println(Float.parseFloat(numStr));
        System.out.println(Short.parseShort(numStr));
        System.out.println(Long.parseLong(numStr));

        System.out.println(Integer.valueOf(numStr).intValue());
        System.out.println(Double.valueOf(numStr).doubleValue());
        System.out.println(Float.valueOf(numStr).floatValue());
        System.out.println(Short.valueOf(numStr).shortValue());

        // 整型和浮点数相互转化
        // float -> double
        System.out.println(Float.valueOf(b).doubleValue());
        // double -> float
        System.out.println(Double.valueOf(c).floatValue());
        // double -> float
        System.out.println((float) c);
        // double -> int
        System.out.println(Double.valueOf(c).intValue());
    }
}