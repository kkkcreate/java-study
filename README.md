# Java Study

面向有 JavaScript 基础的前端开发者。用 Java 17 和 Spring Boot 实现成绩管理接口，再用熟悉的前端框架或原生 `fetch` 完成页面联调。

**[打开 14 天学习计划](STUDY_PLAN.md)** · [JavaPark 基础语法参考](https://cunyu1943.site/JavaPark/javase/20220704-variable-and-datatype)

## 快速开始

1. 用 IntelliJ IDEA 打开仓库根目录 `java-study`，确认项目 SDK 为 JDK 17。若提示找不到 `openjdk-17`，在项目结构中选择已安装的 JDK 17。
2. 打开 [helloworld/src/VariableDemo.java](helloworld/src/Main.java)，点击 `main` 左侧运行按钮，确认环境可用。
3. 在 `java-basic` 做第 1 天的平均分自测。能独立完成就直接从第 2 天的 Spring Boot 接口开始。

在 Windows PowerShell 中也可以从仓库根目录运行。下方示例优先使用当前机器上 IDEA 下载的 JDK 17，其他机器可设置 `JAVA_HOME`。

```powershell
$jdk = Join-Path $HOME '.jdks\openjdk-17.0.2'
if (-not (Test-Path "$jdk\bin\javac.exe")) { $jdk = $env:JAVA_HOME }
& "$jdk\bin\javac.exe" --release 17 -encoding UTF-8 -d out/production/helloworld helloworld/src/VariableDemo.java
if ($LASTEXITCODE -eq 0) { & "$jdk\bin\java.exe" -cp out/production/helloworld VariableDemo }
```

## 模块安排

| 模块 | 用途 | 学习阶段 |
| --- | --- | --- |
| [helloworld](helloworld/) | 检查编译和运行环境 | 开始前 |
| `java-basic` | 用平均分练习熟悉 Java 语法 | 第 1 天，可跳过 |
| `student-manager` | 成绩管理 API、页面联调、数据库和测试 | 第 2～14 天 |

如果缺少 `java-basic`，用 **File → New → Module** 创建普通 Java 模块。第 2 天把 Spring Initializr 生成的项目解压到根目录下的 `student-manager`，在 IDEA 中将其 `pom.xml` 添加为 Maven 项目。

提交练习时一起检查模块配置、源码和学习计划。总工程的 `.idea/modules.xml` 与普通模块的 `.iml` 用于共享结构。个人工作区、编译输出、`.env` 和 `db.local.properties` 已忽略。仅使用虚构的学生数据。
