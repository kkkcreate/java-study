package lesson12;

import lesson12.format.Label;

public class PackageDemo {
    /**
     * 展示全限定类名和对应的字节码资源位置。
     * @param type 要观察的类，来自本包或其他包均可
     * @return 类文件在 JAR 中的相对路径
     */
    static String classEntry(Class<?> type) {
        // 单行注释适合解释局部细节。
        return type.getName().replace('.', '/') + ".class";
    }

    /* 多行注释适合记录操作过程。上方双星号开头的文档注释可以用于生成 API 文档。
       同名类可以用全限定名区分。子包需要单独导入，默认访问级别的成员只在本包可用。 */
    static void showPackages() {
        System.out.println("本包 " + PackageDemo.class.getName());
        System.out.println("子包 " + Label.class.getName());
        System.out.println("JAR 条目 " + classEntry(Label.class));
        System.out.println("全限定名调用 " + lesson12.format.Label.of("008"));
        System.out.println("类来源 " + PackageDemo.class.getResource("PackageDemo.class"));
    }

    public static void main(String[] args) {
        showPackages();
        String id = args.length == 0 ? "001" : args[0];
        System.out.println(Label.of(id));
        System.out.println("当前包 " + PackageDemo.class.getPackageName());
    }

    // 自测  在仓库根目录执行下面三条命令，检查学号 007 是否保留前导零。
    // javac -encoding UTF-8 -d out/pkg java-basic/src/lesson12/format/Label.java java-basic/src/lesson12/PackageDemo.java
    // jar --create --file out/labels.jar --main-class lesson12.PackageDemo -C out/pkg lesson12
    // java -jar out/labels.jar 007
    // 加练  用 jar --list --file out/labels.jar 找到两个 class 文件，再解释 import 的作用。
}
