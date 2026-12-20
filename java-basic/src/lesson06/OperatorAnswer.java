package lesson06;

import static support.Check.*;

/** 对照 {@link OperatorPractice}。按题号查找解法，运行 main 核对样例。 */
public class OperatorAnswer {
    // 答案 Java02 五种整数运算
    // 给两个正整数，用空格连接和、差、积、商、余数。做减法、除法、取余时较大数放左侧。
    // 示例  3 和 8 得到 "11 5 24 2 2"。假设计算没有溢出。
    static String calculate(int a, int b) {
        int bigger = Math.max(a, b);
        int smaller = Math.min(a, b);
        return (a + b) + " " + (bigger - smaller) + " " + (a * b)
                + " " + (bigger / smaller) + " " + (bigger % smaller);
    }

    // 答案 Java04 交换变量
    // 只操作 a 和 b，不能引入第三个变量。实际交换它们后按 a、空格、b 的顺序返回。
    // 不要只改变拼接顺序。在返回处打断点确认两个值都已改变。
    static String swap(int a, int b) {
        // 相同的整数异或两次会抵消。这里 a、b 是两个独立变量。
        a ^= b;
        b ^= a; // 得到原来的 a
        a ^= b; // 得到原来的 b
        return a + " " + b;
    }

    // 答案 06-A 优先级与实数除法
    // 给出两次整数分数，先求平均值，再加 bonus。保证两数之和在 int 范围内。
    static double adjusted(int a, int b, int bonus) {
        return (a + b) / 2.0 + bonus; // 除数为 double 才能保留 0.5。
    }

    // 答案 06-B 自增与复合赋值
    // 从 n 开始，依次读取 n++、++n 的值，再执行 n *= 2。返回三个观测值，用空格分隔。
    static String trace(int n) {
        int first = n++;   // 先取值，后加 1
        int second = ++n;  // 先加 1，再取值
        n *= 2;
        return first + " " + second + " " + n;
    }

    // 答案 06-C 关系、逻辑、短路
    // 只有昵称非 null 且非空白、账号未锁定，并且用户是管理员或积分至少 60 时才允许提交。
    static boolean allowed(String name, boolean locked, boolean admin, int points) {
        // && 从左到右短路。管理员也要满足前面的昵称和锁定条件。
        return name != null && !name.isBlank() && !locked && (admin || points >= 60);
    }

    // 答案 06-D 位运算
    // 把 flags 的第 on 位打开，第 off 位关闭，第 flip 位取反，严格按这个顺序。最低位为 0，位号在 0 到 30。
    static int change(int flags, int on, int off, int flip) {
        flags |= 1 << on;      // 或 1 置位
        flags &= ~(1 << off);  // 与反向掩码清零
        flags ^= 1 << flip;    // 异或 1 取反，三个位号相同也遵守顺序
        return flags;
    }

    // 答案 06-E 移位与掩码
    // 从打包的 ARGB 整数中提取最高 8 位透明度，返回 0～255 的正数或零。注意 int 可能是负数。
    static int alpha(int argb) {
        return argb >>> 24; // 无符号右移，高位补 0。
    }

    // 答案 06-F 综合 · 表单权限
    // 参数可能是字符串、数值或 null。仅当 id 为内容等于 "001" 的字符串，且 flags 的第 1 位为 1 时，返回“编辑”，其余返回“只读”。
    // 用 instanceof、内容比较、位测试和三元表达式完成。
    static String action(Object id, int flags) {
        boolean match = id instanceof String text && text.equals("001");
        boolean canEdit = (flags & (1 << 1)) != 0;
        return match && canEdit ? "编辑" : "只读";
    }

    // 核对样例
    public static void main(String[] args) {
        test("Java02 五种整数运算", () -> {
            expect("11 5 24 2 2", calculate(3, 8));
            expect("11 5 24 2 2", calculate(8, 3));
            expect("8 0 16 1 0", calculate(4, 4));
        });
        test("Java04 交换变量", () -> {
            expect("7 2", swap(2, 7));
            expect("0 -4", swap(-4, 0));
            expect("9 9", swap(9, 9));
        });
        test("06-A 优先级与实数除法", () -> {
            close(62.5, adjusted(60, 61, 2));
            close(0.5, adjusted(-1, 2, 0));
        });
        test("06-B 自增与复合赋值", () -> {
            expect("3 5 10", trace(3));
            expect("-2 0 0", trace(-2));
        });
        test("06-C 关系、逻辑、短路", () -> {
            expect(false, allowed(null, false, true, 100));
            expect(false, allowed(" ", false, true, 0));
            expect(false, allowed("李", true, true, 90));
            expect(true, allowed("李", false, true, 1));
            expect(true, allowed("李", false, false, 60));
            expect(false, allowed("李", false, false, 59));
        });
        test("06-D 位运算", () -> {
            expect(5, change(0b0010, 2, 1, 0));
            expect(0, change(0b111, 1, 1, 0) & 3);
            expect(8, change(0, 3, 3, 3));
            expect(1 << 30, change(1, 30, 2, 0));
        });
        test("06-E 移位与掩码", () -> {
            expect(255, alpha(0xFF0088AA));
            expect(128, alpha(0x80000001));
            expect(0, alpha(0x00FFFFFF));
        });
        test("06-F 综合 · 表单权限", () -> {
            expect("编辑", action(new String("001"), 6));
            expect("只读", action("001", 1));
            expect("只读", action(1, 2));
            expect("只读", action(null, 3));
            expect("只读", action("002", 3));
        });
    }
}
