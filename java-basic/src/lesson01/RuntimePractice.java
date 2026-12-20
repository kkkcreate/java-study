package lesson01;

import static support.Check.*;

public class RuntimePractice {
    // 01-A 识别工具
    // 练习编译、运行、查看字节码的工具名。输入 compile、run、inspect，分别返回对应 JDK 命令，未知任务返回“未知”。
    static String command(String action) {
        throw todo(); // TODO 在这里写你的答案
    }

    // 01-B 综合 · 环境检查
    // 本仓库要求 JDK 主版本至少 17，且本地提供编译器。先检查版本，依次返回“版本过低”“缺少编译器”或“可以编译”。再对照 RuntimeDemo 的实际输出。
    static String diagnose(int major, boolean compiler) {
        throw todo(); // TODO 在这里写你的答案
    }

    public static void main(String[] args) {
        test("01-A 识别工具", () -> {
            expect("javac", command("compile"));
            expect("java", command("run"));
            expect("javap", command("inspect"));
            expect("未知", command("other"));
        });
        test("01-B 综合 · 环境检查", () -> {
            expect("版本过低", diagnose(11, false));
            expect("缺少编译器", diagnose(17, false));
            expect("可以编译", diagnose(17, true));
            expect("可以编译", diagnose(21, true));
        });
    }
}
