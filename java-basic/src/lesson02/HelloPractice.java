package lesson02;

import static support.Check.*;

public class HelloPractice {
    // 02-A 文件名与入口
    // 给出公开顶层类名，返回对应源码文件名和编译后文件名，用一个空格连接。类名不含包名，保留大小写。
    static String files(String name) {
        throw todo(); // TODO 在这里写你的答案
    }

    // 02-B 综合 · 程序参数与格式
    // 参数依次为姓名和课程。未传入时分别默认“访客”和“Java”。保留姓名内的空格，输出两行，第二行显示参数个数，行尾没有多余换行。
    static String welcome(String[] args) {
        throw todo(); // TODO 在这里写你的答案
    }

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
