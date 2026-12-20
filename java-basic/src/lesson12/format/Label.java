package lesson12.format;

// 子包是独立的包。跨包调用要求类和此处的方法都可见。
public class Label {
    public static String of(String id) {
        return "学号 " + id;
    }
}
