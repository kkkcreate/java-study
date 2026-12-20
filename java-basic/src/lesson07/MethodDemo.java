package lesson07;

public class MethodDemo {
    // 把页面计算拆成有输入和返回值的小方法，就能用多组数据反复调用。
    static int pageCount(int total, int size) {
        if (total == 0) {
            return 0;
        }
        int fullPages = total / size;
        return total % size == 0 ? fullPages : fullPages + 1;
    }

    // 重载看形参的个数和类型。只有返回值不同不算重载。
    static int pageCount(int total) {
        return pageCount(total, 10);
    }

    // 可变参数在方法里表现为数组。return 会结束当前方法。
    static int totalItems(int... counts) {
        int total = 0;
        for (int count : counts) {
            if (count < 0) {
                return -1;
            }
            total += count;
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println("默认每页十条 " + pageCount(21));
        System.out.println("三批合并后每页十五条 " + pageCount(totalItems(9, 3, 10), 15));
        System.out.println("空参数 " + totalItems());
        System.out.println("异常批次 " + totalItems(5, -1, 4));
        // 本例假设总条数非负，每页条数为正。试着预测三次调用的返回值。
        System.out.println(pageCount(0, 10));
        System.out.println(pageCount(20, 10));
        System.out.println(pageCount(21, 10));
    }
}
