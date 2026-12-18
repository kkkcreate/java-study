# Java Study

用 Java 17 练习基础语法、面向对象和数据存储。所有练习共用一个 Git 仓库，每个模块可以独立运行。

**[打开每日学习计划](STUDY_PLAN.md)** · [JavaPark 入门教程](https://cunyu1943.site/JavaPark/javase/20220702-jdk-install-and-hello-world)

## 运行第一个程序

1. 用 IntelliJ IDEA 打开仓库根目录 `java-study`，确认项目 SDK 为 JDK 17。若提示找不到 `openjdk-17`，在项目结构中选择已安装的 JDK 17。
2. 打开 [helloworld/src/Main.java](helloworld/src/Main.java)，点击 `main` 左侧运行按钮。
3. 观察第一条消息与 `i = 1` 是否在同一行，尝试解释原因。再按学习计划新建自己的 `HelloJava`。

在 Windows PowerShell 中也可以从仓库根目录运行。下方示例优先使用当前机器上 IDEA 下载的 JDK 17，其他机器可设置 `JAVA_HOME`。

```powershell
$jdk = Join-Path $HOME '.jdks\openjdk-17.0.2'
if (-not (Test-Path "$jdk\bin\javac.exe")) { $jdk = $env:JAVA_HOME }
& "$jdk\bin\javac.exe" --release 17 -encoding UTF-8 -d out/production/helloworld helloworld/src/Main.java
if ($LASTEXITCODE -eq 0) { & "$jdk\bin\java.exe" -cp out/production/helloworld Main }
```

## 新增练习

| 模块 | 用途 | 何时建立 |
| --- | --- | --- |
| [helloworld](helloworld/) | 入口方法、编译、运行与调试 | 已有 |
| `java-basic` | 控制流程、数组、方法 | 起步周六 |
| `java-oop` | 对象、集合、文件读写 | 第 3 周 |
| `student-manager` | 成绩管理程序、自动化测试、JDBC | 第 6 周 |

在根工程中用 **File → New → Module** 创建同级模块，初期选择 IntelliJ 构建方式，继承项目 JDK。小练习按知识点建包，每个例子写一个可运行的类。第 6 周需要第三方依赖时，再为综合项目使用 Maven。

提交练习时一起检查模块配置、源码和学习计划。总工程的 `.idea/modules.xml` 与普通模块的 `.iml` 用于共享结构。个人工作区、编译输出、`.env` 和 `db.local.properties` 已忽略。仅使用虚构的学生数据。
