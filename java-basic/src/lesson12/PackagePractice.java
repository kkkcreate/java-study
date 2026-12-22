package lesson12;

import java.util.Set;
import java.util.jar.Manifest;

import static support.Check.*;
import lesson12.format.Label;

public class PackagePractice {
    // 12-A 跨包调用
    // 导入 lesson12.format.Label 并复用它的 of 方法，把学号放在方括号里。给新方法写包含 @param、@return 的文档注释。

    /**
     * 获取学号
     * @param id 学号
     * @return 格式化后的学号
     */
    static String badge(String id) {
        // TODO 在这里写你的答案
        return "[" + Label.of(id) + "]";
    }

    // 12-B 包名与类路径
    // 给定 JAR 内的类文件路径，例如 a/b/Main.class，返回可传给 java 命令的全限定类名。只移除末尾 .class，保留内部类名中的 $。
    static String qualified(String entry) {
        // TODO 在这里写你的答案
        int end = entry.length() - ".class".length();
        return entry.substring(0, end).replace("/", ".");
    }

    // 12-C 综合 · 可执行 JAR
    // 检查给定清单是否包含 Main-Class，且 entries 中包含对应 .class 条目。缺少任一项都返回 false。
    // 随后实际运行 PackageDemo 的打包命令，用 jar --list 核对条目。
    static boolean runnable(Manifest manifest, Set<String> entries) {
        throw todo(); // TODO 在这里写你的答案
    }

    public static void main(String[] args) {
        test("12-A 跨包调用", () -> {
            expect("[学号 007]", badge("007"));
            expect("[学号 A]", badge("A"));
        });
        test("12-B 包名与类路径", () -> {
            expect("lesson12.format.Label", qualified("lesson12/format/Label.class"));
            expect("Main", qualified("Main.class"));
            expect("a.Outer$Inner", qualified("a/Outer$Inner.class"));
        });
        test("12-C 综合 · 可执行 JAR", () -> {
            Manifest manifest = new Manifest();
            Set<String> files = Set.of("lesson12/PackageDemo.class", "lesson12/format/Label.class");
            expect(false, runnable(manifest, files));
            manifest.getMainAttributes().putValue("Main-Class", "lesson12.PackageDemo");
            expect(true, runnable(manifest, files));
            expect(false, runnable(manifest, Set.of("PackageDemo.class")));
        });
    }
}
