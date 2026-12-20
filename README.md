# 前端转 Java · 练习工作区

**[今天的 8 小时计划](STUDY_PLAN.md)** · [按知识点找示例、自测和参考答案](java-basic/README.md) · [JavaPark 流程控制](https://cunyu1943.site/JavaPark/javase/20220707-control-process)

你已学过变量。[变量笔记](java-basic/src/VariableDemo.java)和[进制转换](java-basic/src/BaseConversion.java)都保留在原位置。可以先从[进制的六道补充题](java-basic/src/lesson05/RadixPractice.java)挑一题查漏补缺，再继续学运算符和流程控制。今天的目标是用反射读取自定义注解，验证一份表单。

## 先跑一题

1. 在 IntelliJ IDEA 打开仓库根目录，使用 JDK 17。打开 [BranchDemo.java](java-basic/src/lesson07/BranchDemo.java)，点 `main` 左侧的运行按钮。把模拟输入里的 85 改成 101，观察哪一行提前结束了方法。
2. 打开 [BranchPractice.java](java-basic/src/lesson07/BranchPractice.java)，找到注释里的 **Java07 成绩等级**。用自己的实现替换 `throw todo();`，再运行这个文件的 `main`。
3. 看到“通过 Java07”即完成该题。其他未写的题显示“待完成”。答错时看报错里的题号、期望值、实际值和行号。再给题目加一个自己的边界样例。
4. 想核对写法时，打开同一目录的 [BranchAnswer.java](java-basic/src/lesson07/BranchAnswer.java)，搜索 `Java07`。原练习和参考答案分别运行。只想看这一题时，在仓库根目录执行 `bash java-basic/run.sh answer Java07`。

## 在终端运行

在仓库根目录使用 macOS / Linux 的 Bash。运行时脚本会在临时目录编译，结束时清理编译结果。纯 JDK 练习可按题号运行，Maven 题在 IDEA 中点击对应的测试方法。两个模块都能用 `answer` 查源码，无需先编译。

```bash
bash java-basic/run.sh Java31
bash java-basic/run.sh 05-D
bash java-basic/run.sh answer 05-D
bash java-basic/run.sh answer "点菜 3"
bash java-basic/run.sh answer 19-B
bash java-basic/run.sh 18-D
bash java-basic/run.sh lesson07.BranchDemo
bash java-basic/run.sh lesson07.BranchPractice
bash java-basic/run.sh lesson18.AnnotationDemo
bash java-basic/run.sh projects.GradebookPractice
bash java-basic/run.sh demos
bash java-basic/run.sh practice
bash java-basic/run.sh answers
```

`practice` 测自己的解法，未做的题会跳过，遇到错误会停在该题。`answers` 独立核对 142 组参考答案。Windows 可以直接用 IDEA 运行同名类。

| 学习入口 | 用途 |
| --- | --- |
| [helloworld](helloworld/src/Main.java) | 原有的 JDK 环境检查 |
| [java-basic](java-basic/README.md) | 36 个纯 JDK 示例入口与 142 组自测，含原 40 道入门题、7 道闯关、分项题和综合训练 |
| [成绩管理](java-basic/src/projects/GradebookPractice.java) · [饭馆点菜](java-basic/src/projects/RestaurantPractice.java) · [记账本](java-basic/src/projects/LedgerPractice.java) | 三个分步项目，题目、数据模型和验收样例放在同一份源码中 |
| [java-labs](java-labs/pom.xml) | 在 IDEA 将 `pom.xml` 添加为 Maven 项目，运行 JUnit 示例和 [MyBatis 版成绩管理](java-labs/src/test/java/projects/StudentMapperTest.java)。[运行说明](STUDY_PLAN.md#labs) |

[学习计划](STUDY_PLAN.md)末尾保留了用 Spring Boot 和前端页面联调的后续路线。
