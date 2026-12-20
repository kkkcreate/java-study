package lesson02;

import static support.Check.*;

/** 对照 {@link HelloPractice}。按题号查找解法，运行 main 核对样例。 */
public class HelloAnswer {
    // 答案 02-A 文件名与入口
    // 给出公开顶层类名，返回对应源码文件名和编译后文件名，用一个空格连接。类名不含包名，保留大小写。
    static String files(String name) {
        return name + ".java " + name + ".class";
    }

    // 答案 02-B 综合 · 程序参数与格式
    // 参数依次为姓名和课程。未传入时分别默认“访客”和“Java”。保留姓名内的空格，输出两行，第二行显示参数个数，行尾没有多余换行。
    static String welcome(String[] args) {
        // 数组下标从 0 开始。命令行中带空格的姓名要用引号包住。
        String name = args.length >= 1 ? args[0] : "访客";
        String course = args.length >= 2 ? args[1] : "Java";
        return name + "学习" + course + "\n参数" + args.length + "个";
    }

    // 核对样例
    public static void main(String[] args) {
        test("02-A 文件名与入口", () -> {
            expect("Hello.java Hello.class", files("Hello"));
            expect("App2.java App2.class", files("App2"));
        });
        test("02-B 综合 · 程序参数与格式", () -> {
            expect("访客学习Java\n参数0个", welcome(new String[0]));
            expect("小林学习Java\n参数1个", welcome(new String[]{"小林"}));
            expect("Ada Lee学习SQL\n参数2个", welcome(new String[]{"Ada Lee", "SQL"}));
        });
    }
}
