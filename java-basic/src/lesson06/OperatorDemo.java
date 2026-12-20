package lesson06;

public class OperatorDemo {
    static void arithmeticAndPrecedence() {
        int n = -7;
        System.out.println("负数除法与余数 " + n / 3 + " 和 " + n % 3);
        System.out.println("拼接顺序 " + 2 + 3 + " 对比 " + (2 + 3));
        System.out.println("先乘后加 " + (2 + 3 * 4) + "，改变分组 " + ((2 + 3) * 4));
        int stock = 20;
        stock -= 3;
        stock *= 2;
        stock /= 4;
        stock %= 5;
        System.out.println("复合赋值后的库存 " + stock);
        byte small = 127;
        small += 1; // 等价于先相加再强转为 byte，直接写 small = small + 1 会编译失败。
        System.out.println("byte 回绕 " + small);
    }

    static void decisions(int score, boolean admin) {
        boolean inRange = 0 <= score && score <= 100;
        boolean allowed = inRange && (admin || score >= 60);
        System.out.println(score + " 可提交 " + allowed + "，按钮禁用 " + !allowed);
        int calls = 0;
        boolean skip = admin || ++calls > 0;
        System.out.println("|| 判断 " + skip + "，右侧执行次数 " + calls);
        boolean both = admin | ++calls > 0;
        System.out.println("| 判断 " + both + "，累计执行次数 " + calls);
    }

    static void bitFlags() {
        int selected = 0b1010;
        int mask = 1 << 2;
        selected |= mask; // 打开第 2 位，最低位编号为 0。
        System.out.println("打开 " + Integer.toBinaryString(selected));
        selected &= ~mask;
        System.out.println("关闭 " + Integer.toBinaryString(selected));
        selected ^= 1;
        System.out.println("切换最低位 " + Integer.toBinaryString(selected));
        System.out.println("负数右移 " + (-8 >> 1) + "，补零右移 " + (-8 >>> 1));
    }

    static void compare(Object candidate) {
        // instanceof 的模式变量仅在类型匹配后有效，null 不匹配任何类型。
        boolean sameId = candidate instanceof String value && value.equals("001");
        System.out.println("学号匹配 " + sameId);
    }

    public static void main(String[] args) {
        arithmeticAndPrecedence();
        decisions(59, false);
        decisions(101, true);
        bitFlags();
        compare(new String("001"));
        compare(null);
        int total = 121;
        int count = 2;
        // 和 JS 的 / 不同，先做整数除法再转 double 已经丢了小数。
        System.out.println("整数商 " + total / count + "，余数 " + total % count);
        System.out.println("先转型 " + (double) total / count + "，后转型 " + (double) (total / count));

        int page = 1;
        System.out.println("先读后加 " + page++ + "，先加后读 " + ++page);
        int offset = (page - 1) * 10;
        offset += 2;
        System.out.println("偏移量 " + offset);

        String input = null;
        // && 在左边为 false 时跳过右边，不会对 null 调用 isBlank。
        boolean ready = input != null && !input.isBlank();
        System.out.println(ready ? "提交" : "请填写");
        Object id = new String("001");
        System.out.println("同一对象 " + (id == "001") + "，内容相等 " + "001".equals(id));
        System.out.println("字符串类型 " + (id instanceof String));

        int read = 1;
        int edit = 1 << 1;
        int permissions = read | edit;
        System.out.println("可编辑 " + ((permissions & edit) != 0));
    }
}
