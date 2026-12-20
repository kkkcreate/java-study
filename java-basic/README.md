# 按知识点练 Java

[回到学习计划](../STUDY_PLAN.md) · [运行说明](../README.md) · [JavaPark 作者仓库](https://github.com/cunyu1943/JavaPark)

## 做完一题再看答案

先在 `*Practice.java` 作答并运行 `main`，再从下表最右列打开同目录的 `*Answer.java`。两份代码可以独立运行，题号和验收样例对应。Maven 练习写在 `*DemoTest.java` 或 `StudentMapperTest.java`，解法在 `*AnswerTest.java`，点测试方法旁的运行按钮即可。

在 IDEA 的 **VSCode (macOS)** 按键映射下，按 `⌘P` 输入 `RadixAnswer` 打开进制答案，再用 `⌘F` 搜索 `05-E`。想只看一道题，可以在仓库根目录执行下面的命令。查答案只读取源码，自己的代码还不能编译时也可用。

```bash
bash java-basic/run.sh 05-E                    # 只运行自己的 05-E
bash java-basic/run.sh answer 05-E             # 只显示这一题的解法
bash java-basic/run.sh answer Java31           # 原入门题号
bash java-basic/run.sh answer "闯关 3"          # 中文标题加引号
bash java-basic/run.sh answer "加练 读取报名表"
bash java-basic/run.sh answer "数学 B"
bash java-basic/run.sh answer 19-基础          # Maven 自测第一题
bash java-basic/run.sh answer 20-B
bash java-basic/run.sh answer "记账 5"
bash java-basic/run.sh answer "数据库 6"
bash java-basic/run.sh answers                 # 运行全部纯 JDK 参考答案
```

**JavaNN** 沿用原题号，**节号-字母** 是补充题。没有题号时可复制自测输出中的完整标题。比较写法时，先检查输入边界、返回值和异常，再看方法是否满足题目约束。例如 `05-A` 要求直接用源码字面量，即使用字符串解析得到了相同结果，也值得对照另一种写法。

## 基础语法与常用工具

每节先阅读示例里的几个方法并预测输出，再做对应的分项练习，最后用综合题检查能否把知识连起来。第 19～22、25 节的示例和自测都在 [Maven 模块](../STUDY_PLAN.md#labs) 对应的测试类里。

例如学习进制时，先运行 [RadixDemo](src/lesson05/RadixDemo.java)，再打开 [RadixPractice](src/lesson05/RadixPractice.java)。做完 Java31 后按下表选题，在 IDE 里运行整个类或在仓库根目录用 `bash java-basic/run.sh 05-D` 只测一题。

| 题号 | 要练的操作 | 自己再试一次 |
| --- | --- | --- |
| 05-A | 区分二、八、十、十六进制字面量 | `010` 和 `10` 的差是多少 |
| 05-B | 同时输出三种表示 | 用 0 和 255 检查 |
| 05-C | 指定输入进制，解析带符号的文本 | 八进制文本里出现 8 会怎样 |
| 05-D | 输入进制和输出进制分别指定 | 二进制转十六进制，再转回去 |
| 05-E | 对比负数文本与 32 位补码 | 为什么 -1 会出现 32 个 1 |
| 05-F | 拼出 CSS 颜色并校验通道 | 蓝色通道为 15 时如何保留一位前导零 |

| 节号与教程 | 示例 | 自测题号与内容 | 参考答案 |
| --- | --- | --- | --- |
| 01 [Java 与 JVM](https://cunyu1943.site/JavaPark/javase/20220701-intro-to-java) | [Runtime](src/lesson01/RuntimeDemo.java) | [01-A、B](src/lesson01/RuntimePractice.java) · 编译、运行、反汇编与 JDK 环境诊断 | [Runtime](src/lesson01/RuntimeAnswer.java) |
| 02 [开发环境与首个程序](https://cunyu1943.site/JavaPark/javase/20220702-jdk-install-and-hello-world) | [Hello](src/lesson02/HelloDemo.java) | [02-A、B](src/lesson02/HelloPractice.java) · 源文件名、入口参数和格式化输出 | [Hello](src/lesson02/HelloAnswer.java) |
| 03 [IDEA 开发](https://cunyu1943.site/JavaPark/javase/20220703-learn-java-with-idea) | [Debug](src/lesson03/DebugDemo.java) | [03-A、B](src/lesson03/DebugPractice.java) · 条件断点、观察变量、循环少算一项 | [Debug](src/lesson03/DebugAnswer.java) |
| 04 [变量与类型](https://cunyu1943.site/JavaPark/javase/20220704-variable-and-datatype) | [原笔记](src/VariableDemo.java) · [Type](src/lesson04/TypeDemo.java) | [Java01、03 和 04-A～E](src/lesson04/TypePractice.java) · 数值转换、字符、溢出、包装类、值和引用、表单开关 | [Type](src/lesson04/TypeAnswer.java) |
| 05 [进制](https://cunyu1943.site/JavaPark/javase/20220705-binary-convert) | [原笔记](src/BaseConversion.java) · [颜色转换](src/lesson05/RadixDemo.java) | [Java31 和 05-A～F](src/lesson05/RadixPractice.java) · 各进制字面量、解析、任意进制互转、补码、CSS 颜色 | [Radix](src/lesson05/RadixAnswer.java) |
| 06 [运算符](https://cunyu1943.site/JavaPark/javase/20220706-operator) | [Operator](src/lesson06/OperatorDemo.java) | [Java02、04 和 06-A～F](src/lesson06/OperatorPractice.java) · 优先级、自增、短路、移位、掩码、权限判断 | [Operator](src/lesson06/OperatorAnswer.java) |
| 07 [流程控制](https://cunyu1943.site/JavaPark/javase/20220707-control-process) | [Branch](src/lesson07/BranchDemo.java) · [Loop](src/lesson07/LoopDemo.java) · [Method](src/lesson07/MethodDemo.java) | [Java05～07、07-A/B](src/lesson07/BranchPractice.java) · 输入与分支<br>[Java09、10、13、15、07-C～E](src/lesson07/LoopPractice.java) · 重试、嵌套循环、批量录入<br>[Java11、12、14、07-F/G](src/lesson07/MethodPractice.java) · 方法、重载、可变参数 | [分支](src/lesson07/BranchAnswer.java)<br>[循环](src/lesson07/LoopAnswer.java)<br>[方法](src/lesson07/MethodAnswer.java) |
| 08 [流程闯关](https://cunyu1943.site/JavaPark/javase/20221127-loop-in-action) | [Challenge](src/lesson08/ChallengeDemo.java) | [闯关 1～7 和 08-A](src/lesson08/ChallengePractice.java) · 折纸、回文、除法、逢七、开方、质数、猜数和次数限制 | [Challenge](src/lesson08/ChallengeAnswer.java) |
| 09 [数组](https://cunyu1943.site/JavaPark/javase/20220708-how-to-operate-array) | [Array](src/lesson09/ArrayDemo.java) | [Java16～18 和 09-A～C](src/lesson09/ArrayPractice.java) · 极值、反转、二维求和、平均分、深浅复制、排序和查找 | [Array](src/lesson09/ArrayAnswer.java) |
| 10 [面向对象](https://cunyu1943.site/JavaPark/javase/20220709-oop-1) | [Object](src/lesson10/ObjectDemo.java) | [Java20、10-A](src/lesson10/EncapsulationPractice.java) · 年龄封装和余额保护<br>[Java22～24、10-B/C](src/lesson10/PolymorphismPractice.java) · 重写、类型判断、展示策略与替换 | [封装](src/lesson10/EncapsulationAnswer.java)<br>[多态](src/lesson10/PolymorphismAnswer.java) |
| 11 [类与构造器](https://cunyu1943.site/JavaPark/javase/20220710-oop-2) | [Class](src/lesson11/ClassDemo.java) | [Java19、21 和 11-A/B](src/lesson11/ConstructorPractice.java) · 构造链、JavaBean、独立副本 | [Constructor](src/lesson11/ConstructorAnswer.java) |
| 12 [包与 JAR](https://cunyu1943.site/JavaPark/javase/20220711-oop-3) | [Package](src/lesson12/PackageDemo.java) | [12-A～C](src/lesson12/PackagePractice.java) · 跨包调用 [Label](src/lesson12/format/Label.java)、文档注释、类路径和 JAR 清单 | [Package](src/lesson12/PackageAnswer.java) |
| 13 [字段与局部变量](https://cunyu1943.site/JavaPark/javase/20220712-all-kinds-of-variable) | [Scope](src/lesson13/ScopeDemo.java) | [计数和 13-A/B](src/lesson13/ScopePractice.java) · 默认值、参数遮蔽、实例编号和类级计数 | [Scope](src/lesson13/ScopeAnswer.java) |
| 14 [String](https://cunyu1943.site/JavaPark/javase/20220713-string) | [String](src/lesson14/StringDemo.java) | [Java08、29、30 和 14-A～E](src/lesson14/StringPractice.java) · 邮箱、大小写、截取、分隔与替换、可变文本、标签摘要 | [String](src/lesson14/StringAnswer.java) |
| 15 [ArrayList 与集合](https://cunyu1943.site/JavaPark/javase/20220714-arraylist) | [ArrayList](src/lesson15/ArrayListDemo.java) · [Collection](src/lesson15/CollectionDemo.java) | [Java38、15-A～C](src/lesson15/ListPractice.java) · 增删改查、遍历与分页<br>[Java37、39、40、15-D](src/lesson15/CollectionPractice.java) · 去重、双端队列、按优先级排队 | [列表](src/lesson15/ListAnswer.java)<br>[集合](src/lesson15/CollectionAnswer.java) |
| 16 [输入输出流](https://cunyu1943.site/JavaPark/javase/20220715-in-out-stream) | [Io](src/lesson16/IoDemo.java) | [读取报名表和 16-A～C](src/lesson16/IoPractice.java) · 目录筛选、二进制复制、中文读写、追加与覆盖 | [Io](src/lesson16/IoAnswer.java) |
| 17 [反射](https://cunyu1943.site/JavaPark/javase/20220716-reflection) | [Reflection](src/lesson17/ReflectionDemo.java) | [按名称取值和 17-A～D](src/lesson17/ReflectionPractice.java) · 继承字段、构造实例、动态调用重载、私有成员 | [Reflection](src/lesson17/ReflectionAnswer.java) |
| 18 [深入浅出注解](https://cunyu1943.site/JavaPark/javase/20220721-annotations) | [Annotation](src/lesson18/AnnotationDemo.java) | [必填校验和 18-A～D](src/lesson18/AnnotationPractice.java) · 元注解、默认值、继承、重复标记、导入校验 | [Annotation](src/lesson18/AnnotationAnswer.java) |
| 19 [JDBC](https://cunyu1943.site/JavaPark/javase/20220717-jdbc-introduction) | [Jdbc](../java-labs/src/test/java/lesson19/JdbcDemoTest.java) | 参数化增删改查、批处理、连接池与隔离，19-A 筛选，19-B 整批提交或回滚 | [Jdbc](../java-labs/src/test/java/lesson19/JdbcAnswerTest.java) |
| 20 [JUnit](https://cunyu1943.site/JavaPark/javase/20220718-test-with-junit) | [Junit](../java-labs/src/test/java/lesson20/JunitDemoTest.java) | 测试生命周期、分组断言、参数化测试，20-A 分数边界，20-B 验证历史记录 | [Junit](../java-labs/src/test/java/lesson20/JunitAnswerTest.java) |
| 21 [Lombok](https://cunyu1943.site/JavaPark/javase/20220719-lombok-install-and-usage) | [Lombok](../java-labs/src/test/java/lesson21/LombokDemoTest.java) | 访问器、构造器、相等性、日志和资源管理，21-A 请求参数，21-B 按学号去重 | [Lombok](../java-labs/src/test/java/lesson21/LombokAnswerTest.java) |
| 22 [Fastjson2](https://cunyu1943.site/JavaPark/javase/20220720-fastjson2-quickstart) | [Fastjson](../java-labs/src/test/java/lesson22/FastjsonDemoTest.java) | 对象与数组互转、空值、序列化，22-A 区分未传和清空，22-B 响应摘要 | [Fastjson](../java-labs/src/test/java/lesson22/FastjsonAnswerTest.java) |
| 23 [static 和 final](https://cunyu1943.site/JavaPark/javase/20221203-oop-advance) | [StaticFinal](src/lesson23/StaticFinalDemo.java) | [Java27、28 和 23-A/B](src/lesson23/StaticFinalPractice.java) · 单例、静态初始化、final 方法和引用、工厂编号 | [StaticFinal](src/lesson23/StaticFinalAnswer.java) |
| 24 [抽象类、接口与内部类](https://cunyu1943.site/JavaPark/javase/20221211-abstract) | [Abstraction](src/lesson24/AbstractionDemo.java) | [Java25、26 和 24-A/B](src/lesson24/AbstractionPractice.java) · 抽象方法、接口、默认方法和内部类 | [Abstraction](src/lesson24/AbstractionAnswer.java) |
| 25 [Mockito 与 JUnit](https://cunyu1943.site/JavaPark/javase/20220722-mockito) | [Mockito](../java-labs/src/test/java/lesson25/MockitoDemoTest.java) | 模拟返回与抛错、捕获参数、校验调用顺序，25-A 拦截无效请求，25-B 重试与日志 | [Mockito](../java-labs/src/test/java/lesson25/MockitoAnswerTest.java) |

## 入门题补充知识

| 学到这里再做 | 示例 | 自测 | 参考答案 |
| --- | --- | --- | --- |
| 06 运算符和 07 循环之后 | [Random 和 Math](src/extra/MathDemo.java) | [Java32、33 · 随机数、数学函数、限幅与频次统计](src/extra/MathPractice.java) | [Math](src/extra/MathAnswer.java) |
| 14 字符串之后，记账本之前 | [日期与时区](src/extra/DateDemo.java) | [Java34、35 · 每月天数、日期换算、严格校验、夏令时](src/extra/DatePractice.java) | [Date](src/extra/DateAnswer.java) |
| 10 继承与 16 异常处理之后 | [捕获异常](src/extra/ExceptionDemo.java) | [Java36 · 自定义异常、异常分类与异常链](src/extra/ExceptionPractice.java) | [Exception](src/extra/ExceptionAnswer.java) |

题意依据 JavaPark 重新编写。为便于重复验证，键盘输入多数改为参数，输出改为返回值或集合。题目中的示例、简化规则、追加边界和测试用例以源码注释与 `main` 为准。想练控制台输入，可以给方法再接上 `Scanner(System.in)`。

做完再对照原题和解法，按原编号查找 [1～5](https://cunyu1943.site/JavaPark/rookie/20220625-1-5) · [6～10](https://cunyu1943.site/JavaPark/rookie/20220626-6-10) · [11～15](https://cunyu1943.site/JavaPark/rookie/20220627-11-15) · [16～20](https://cunyu1943.site/JavaPark/rookie/20220628-16-20) · [21～25](https://cunyu1943.site/JavaPark/rookie/20220629-21-25) · [26～30](https://cunyu1943.site/JavaPark/rookie/20220630-26-30) · [31～35](https://cunyu1943.site/JavaPark/rookie/20220701-31-35) · [36～40](https://cunyu1943.site/JavaPark/rookie/20220702-36-40)。站点打不开时可以直接看作者的 [基础章节](https://github.com/cunyu1943/JavaPark/tree/main/docs/src/javase)、[入门练习](https://github.com/cunyu1943/JavaPark/tree/main/docs/src/rookie)与[项目实践](https://github.com/cunyu1943/JavaPark/tree/main/docs/src/in-action)。

## 实战训练

按注释中的任务顺序实现。模型、样例数据和断言已给出，业务逻辑由你完成。前三个项目先让方法通过自测，再按注释接上控制台菜单。

| 教程 | 前置知识 | 项目代码与验收 | 参考答案 |
| --- | --- | --- | --- |
| [学生成绩管理](https://cunyu1943.site/JavaPark/in-action/20210405-stu-manage-sys) | 09 数组 → 10 封装 → 14 学号比较 → 15 列表 | [示例](src/projects/GradebookDemo.java) · [均分、增删改查、同分排序、批量导入后改分](src/projects/GradebookPractice.java) | [Gradebook](src/projects/GradebookAnswer.java) |
| [饭馆点菜](https://cunyu1943.site/JavaPark/in-action/20210731-order-system) | 07 分支循环 → 11 类 → 15 列表 | [示例](src/projects/RestaurantDemo.java) · [按编号点菜、按行撤销、连续结账、退出与恢复](src/projects/RestaurantPractice.java) | [Restaurant](src/projects/RestaurantAnswer.java) |
| [记账本](https://cunyu1943.site/JavaPark/in-action/20210801-tally-book) | 15 列表 → 日期 → 16 文件读写 | [示例](src/projects/LedgerDemo.java) · [流水维护、区间筛选、余额、文件导出再读回](src/projects/LedgerPractice.java) | [Ledger](src/projects/LedgerAnswer.java) |
| [MySQL + MyBatis 学生成绩管理](https://cunyu1943.site/JavaPark/in-action/20220307-mysql-mybatis-stu-manag-sys) | 18 注解 → 19 JDBC → 20 测试 | [按班级及成绩查询、转班、多步提交与回滚](../java-labs/src/test/java/projects/StudentMapperTest.java) | [StudentMapper](../java-labs/src/test/java/projects/StudentMapperAnswerTest.java) |

### 试跑菜单

默认运行参考类只会核对样例。加上 `console` 可操作完整菜单，每输入一个选项或一行数据后按回车。记账本默认导出到新建的临时文件，退出时显示路径。想继续练习，可在 `console` 后传入刚导出的练习文件路径，退出时会覆盖保存到该文件。

```bash
bash java-basic/run.sh projects.GradebookAnswer console
bash java-basic/run.sh projects.RestaurantAnswer console
bash java-basic/run.sh projects.LedgerAnswer console
```

- **成绩管理**　选 `1`，输入 `001,小林,一班,80,80,80,80,80,80,81`。选 `2` 输入 `001`，均分应显示 `80.14`。再选 `4` 输入 `001,100,100,100,100,100,100,100`，用 `6` 查看排名。
- **点菜**　依次输入 `2 → 2 → 2 → 2 → 2 → 1 → 4 → 2 → 5 → 5 → 0`。前六次输入点了两份汤和一份饭。撤掉第二行后，连续结账会显示 `14.50 元` 和 `0.00 元`。
- **记账本**　选 `1`，输入 `1,工资,卡,INCOME,90000,2026-12-01,兼职`。再分别添加 `2,交通,现金,EXPENSE,200,2026-12-02,公交` 和 `3,餐饮,卡,EXPENSE,2650,2026-12-03,午餐`。选 `5` 核对净额 `87150 分`，选 `0` 保存。重新读回后选 `4`，输入 `2026-12-02,,EXPENSE` 应能查到公交和午餐。

<details>
<summary>查看 Demo 中的思考题答案</summary>

| 示例 | 怎样核对 |
| --- | --- |
| [运行环境](src/lesson01/RuntimeDemo.java) | 对照终端 `java -version` 和 IDEA 运行输出的主版本。两者可以选择不同的 JDK，本项目用 17。 |
| [程序参数](src/lesson02/HelloDemo.java) | 传 `Vue` 后最后一行是“你好，Vue！”。传 `Java "Ada Lee"` 是两个参数，名字里的空格会保留。 |
| [断点](src/lesson03/DebugDemo.java) | 暂停在乘法前把数量改为 3，本次总价是 45。下一次普通运行重新赋值为 2，总价回到 30。 |
| [分页](src/lesson07/MethodDemo.java) | 0、20、21 条记录，每页 10 条，分别需要 0、2、3 页。只有余数非零时才另加一页。 |
| [网格](src/lesson08/ChallengeDemo.java) | 每行最多 3 张，10 张需 4 行，0 张需 0 行，9 张正好 3 行。 |
| [展示策略](src/lesson10/ObjectDemo.java) | 在 `substitution()` 内加 `print(row, text -> "【" + text + "】");`，由传入的函数负责新样式。 |
| [购物车](src/lesson11/ClassDemo.java) | 原车的数量为 1 + 2。给参数重新赋值后，新增的 10 件放在另一辆车里。 |
| [打包](src/lesson12/PackageDemo.java) | 传入字符串 `007` 会打印“学号 007”。JAR 内有 `lesson12/PackageDemo.class` 和 `lesson12/format/Label.class`。`import` 允许用类的简单名称，打包仍要包含对应类文件。 |
| [注解](src/lesson18/AnnotationDemo.java) | `max = 90` 时 100 和 101 都越界。把 `Range` 的保留策略改成 `CLASS` 后，反射查不到它，校验循环跳过该字段，所以 101 也会通过。 |
| [static 与 final](src/lesson23/StaticFinalDemo.java) | `final class Upper` 不能被继承，`final display` 不能被重写，静态方法中没有 `this`。 |

</details>
