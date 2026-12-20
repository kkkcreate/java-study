package lesson02;

public class HelloDemo {
    // javac 的 -encoding UTF-8 描述源文件编码。public 类名应当与文件名一致。
    // 在 IDEA 的程序参数栏输入 Java "Ada Lee"，观察带空格的参数数量。
    static void showArguments(String[] args) {
        System.out.println("参数个数 " + args.length);
        for (int i = 0; i < args.length; i++) {
            System.out.printf("args[%d] = [%s]%n", i, args[i]);
        }
        System.out.print("print 不换行，");
        System.out.println("println 换行。");
        System.out.printf("转义示例 \"Java\"，完成 %d%%%n", 100);
    }

    public static void main(String[] args) {
        showArguments(args);
        String name = args.length == 0 ? "Java" : args[0];
        System.out.printf("你好，%s！%n", name);
        // 自测  在运行配置里添加程序参数 Vue，确认输出变为“你好，Vue！”。
    }
}
