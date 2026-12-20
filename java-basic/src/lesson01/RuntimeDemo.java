package lesson01;

public class RuntimeDemo {
    // 用自己的运行结果区分源码、字节码、JDK 工具和 JVM。
    // 在仓库根目录依次运行下列命令，观察 .java 和 .class 所在的位置。
    // javac -encoding UTF-8 -d out/first java-basic/src/lesson01/RuntimeDemo.java
    // javap -classpath out/first -c lesson01.RuntimeDemo
    // java -cp out/first lesson01.RuntimeDemo
    static void environment() {
        System.out.println("运行时所在目录 " + System.getProperty("java.home"));
        System.out.println("主版本 " + Runtime.version().feature());
        System.out.println("能获得编译器 " + (javax.tools.ToolProvider.getSystemJavaCompiler() != null));
        System.out.println("类路径 " + System.getProperty("java.class.path"));
        System.out.println("加载的字节码 " + RuntimeDemo.class.getResource("RuntimeDemo.class"));
        // javac、javap 是 JDK 中的工具，JVM 负责执行字节码。换工作目录后类路径也需要正确。
    }

    public static void main(String[] args) {
        environment();
        // javac 把源文件编译为字节码，java 启动 JVM 并调用 main。
        System.out.println("Java 版本 " + Runtime.version());
        System.out.println("虚拟机 " + System.getProperty("java.vm.name"));
        System.out.println("当前类 " + RuntimeDemo.class.getName());
        // 自测  在终端运行 java -version，对比 IDEA 用的 JDK 主版本。
    }
}
