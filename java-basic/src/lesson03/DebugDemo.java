package lesson03;

public class DebugDemo {
    // 在调用行分别尝试 Step Into、Step Over、Step Out，并在 Frames 中返回调用者。
    static int lineTotal(int price, int count) {
        return price * count;
    }

    static void inspectCart() {
        int sum = 0;
        for (int i = 1; i <= 3; i++) {
            // 加条件断点 i == 2，在 Watches 中观察 sum 和 lineTotal(15, i)。
            sum += lineTotal(15, i);
        }
        System.out.println("三行合计 " + sum); // 15 + 30 + 45
        // 尝试用 IDEA Rename 重命名 lineTotal，确认调用处同步更新，运行结果不变。
    }

    public static void main(String[] args) {
        inspectCart();
        int price = 15;
        int count = 2;
        int total = price * count; // 在这行打断点，用 Debug 启动，观察单步执行前后的变量。
        System.out.println("总价 " + total);
        // 自测  在断点处用 Set Value 把 count 改成 3，继续后应输出 45。再正常运行一次。
    }
}
