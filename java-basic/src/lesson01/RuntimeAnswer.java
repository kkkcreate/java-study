package lesson01;

import static support.Check.*;

/** 对照 {@link RuntimePractice}。按题号查找解法，运行 main 核对样例。 */
public class RuntimeAnswer {
    // 答案 01-A 识别工具
    // 练习编译、运行、查看字节码的工具名。输入 compile、run、inspect，分别返回对应 JDK 命令，未知任务返回“未知”。
    static String command(String action) {
        return switch (action) {
            case "compile" -> "javac"; // .java → .class
            case "run" -> "java";      // 启动 JVM 执行入口类
            case "inspect" -> "javap"; // 加 -c 可查看字节码指令
            default -> "未知";
        };
    }

    // 答案 01-B 综合 · 环境检查
    // 本仓库要求 JDK 主版本至少 17，且本地提供编译器。先检查版本，依次返回“版本过低”“缺少编译器”或“可以编译”。再对照 RuntimeDemo 的实际输出。
    static String diagnose(int major, boolean compiler) {
        // 两项都不满足时，先报告版本问题。
        if (major < 17) {
            return "版本过低";
        }
        return compiler ? "可以编译" : "缺少编译器";
    }

    // 核对样例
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
