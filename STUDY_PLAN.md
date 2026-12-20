# 从前端到 Java 的两周学习计划

**今天（2026 年 12 月 19 日，周六）用 8 小时学到[深入浅出注解](https://cunyu1943.site/JavaPark/javase/20220721-annotations)。** 已学过变量，跳过环境安装。先用两道题确认基础，再从[运算符](java-basic/src/lesson06/OperatorDemo.java)和[流程控制](https://cunyu1943.site/JavaPark/javase/20220707-control-process)开始。今天能独立给表单加上必填检查，就达到目标。

按周一到周五每天 2 小时、周六周日各 8 小时排，每周 **26 小时**。从本周六起连续 14 天共 **52 小时**，按星期排，不额外调整节假日。前两周完成 JavaPark 基础部分、40 道入门题、7 道闯关和 4 个项目。第 3 周可选，用熟悉的前端验证接口。

[按知识点找教程、示例、题目和参考答案](java-basic/README.md) · [怎么运行和自测](README.md) · [Maven 和数据库设置](#labs)

## 第 1 天 · 跑通表单校验

每段时间包含阅读、运行、改代码和自测。先预测 Demo 输出，再跑一次，最后关掉示例，在 Practice 里改 `throw todo();`。表中 **JavaXX 是原题号**。示例和练习都可以直接在 IDEA 里运行 `main`。做完再用 `bash java-basic/run.sh answer 18-D` 查看指定题的参考答案，把题号换成当前练习即可。

**补充题如何放进原来的时间表**　按下表完成当天代表题。已有答案通过时，用同一时段选做一题 [分项或综合练习](java-basic/README.md)。例如进制选 05-D，运算符选 06-F，循环选 07-E，数组选 09-C。遇到薄弱点就回到同节较早的题。首日不需要做完所有补充题。

| 打卡 | 分钟 | 学习内容 | 马上自测 |
| --- | ---: | --- | --- |
| [ ] | 15 | 看自己的[变量](java-basic/src/VariableDemo.java)与[进制](java-basic/src/BaseConversion.java)笔记 | [Java01](java-basic/src/lesson04/TypePractice.java) 截断负数、[Java31](java-basic/src/lesson05/RadixPractice.java) 转二进制 |
| [ ] | 25 | [运算符](java-basic/src/lesson06/OperatorDemo.java) · 对比 JS 的除法与短路 | [Java02](java-basic/src/lesson06/OperatorPractice.java) 交换参数顺序，整数商是否相同 |
| [ ] | 30 | [输入、if 与 switch](java-basic/src/lesson07/BranchDemo.java) | [Java07](java-basic/src/lesson07/BranchPractice.java) 给未知等级兜底 |
| [ ] | 40 | [循环](java-basic/src/lesson07/LoopDemo.java) · 跟踪 break 和 continue | [Java10](java-basic/src/lesson07/LoopPractice.java) 遇到 0 立即停 |
| [ ] | 15 | [循环边界](java-basic/src/lesson08/ChallengeDemo.java) | [闯关 1](java-basic/src/lesson08/ChallengePractice.java) 折纸，先统一单位 |
| [ ] | 45 | [数组与方法](java-basic/src/lesson09/ArrayDemo.java) · 比较引用和副本 | [Java16](java-basic/src/lesson09/ArrayPractice.java) 全负数也能找出最大值 |
| [ ] | 45 | [面向对象](java-basic/src/lesson10/ObjectDemo.java) · 封装、继承、多态 | [Java20](java-basic/src/lesson10/EncapsulationPractice.java) 保护年龄范围 |
| [ ] | 35 | [类、构造器、重载](java-basic/src/lesson11/ClassDemo.java) | [Java19](java-basic/src/lesson11/ConstructorPractice.java) 区分参数与同名字段 |
| [ ] | 15 | [包与 JAR](java-basic/src/lesson12/PackageDemo.java) | 执行注释里的命令，传入 007 |
| [ ] | 20 | [字段与局部变量](java-basic/src/lesson13/ScopeDemo.java) | [加练](java-basic/src/lesson13/ScopePractice.java) 区分页面与全站计数 |
| [ ] | 25 | [字符串](java-basic/src/lesson14/StringDemo.java) · 对比 equals 和 == | [Java30](java-basic/src/lesson14/StringPractice.java) 区分大小写 |
| [ ] | 30 | [ArrayList](java-basic/src/lesson15/ArrayListDemo.java) · 下标删除与按值删除 | [加练](java-basic/src/lesson15/ListPractice.java) 改副本、保留原列表 |
| [ ] | 35 | [字节流与字符流](java-basic/src/lesson16/IoDemo.java) | [加练](java-basic/src/lesson16/IoPractice.java) 读中文文件、跳过空行 |
| [ ] | 35 | [反射](java-basic/src/lesson17/ReflectionDemo.java) · 对照 JS 的 `form[key]` | [加练](java-basic/src/lesson17/ReflectionPractice.java) 按字段名取值 |
| [ ] | 50 | [注解](java-basic/src/lesson18/AnnotationDemo.java) · 先改 `@Range` 的上限 | [加练](java-basic/src/lesson18/AnnotationPractice.java) 先定义 `@Required`，再实现校验 |
| [ ] | 20 | 合上教程复盘 | 解释 `@Target`、`@Retention` 和校验方法各做了什么，验证空白姓名失败、空备注通过 |

**合计 480 分钟。** 如果你今天已经花时间学变量，把已用时间从前面几个时段扣掉。单题卡住超过 15 分钟，记录失败输入，放进明天复盘。尽量留出最后 140 分钟给文件、反射、注解和复盘。今天的重点是看懂并能改动这条校验流程。

## 第 2～7 天 · 写完入门题，开始第一个项目

工作日的 120 分钟包含读题和修正错误。先重做上次错题，再写新题，最后自己加一个测试。能复述思路并通过边界样例再打卡。

| 日期 | 时长 | 内容与分配 | 验收 |
| --- | ---: | --- | --- |
| [ ] 12/20 周日 | 8h | 按下表完成分支循环、闯关、数组、字符串和集合练习 | 不看答案解释停止条件，找出一道题的反例 |
| [ ] 12/21 周一 | 2h | 40 分钟 [Java21](java-basic/src/lesson11/ConstructorPractice.java)，80 分钟 [Java22～24](java-basic/src/lesson10/PolymorphismPractice.java) | 用父类引用调用子类方法，解释何时用 super |
| [ ] 12/22 周二 | 2h | 60 分钟 [static 与 final](java-basic/src/lesson23/StaticFinalDemo.java) 和 [Java27～28](java-basic/src/lesson23/StaticFinalPractice.java)，60 分钟 [抽象类与接口](java-basic/src/lesson24/AbstractionDemo.java) 和 [Java25～26](java-basic/src/lesson24/AbstractionPractice.java) | 单例两次取到同一对象，接口能正确比较两个负数 |
| [ ] 12/23 周三 | 2h | 40 分钟 [异常](java-basic/src/extra/ExceptionDemo.java)和 [Java36](java-basic/src/extra/ExceptionPractice.java)，80 分钟 [集合与队列](java-basic/src/lesson15/CollectionDemo.java)和 [Java37、39、40](java-basic/src/lesson15/CollectionPractice.java) | 0 分可录入，奇数人交替出队无人重复 |
| [ ] 12/24 周四 | 2h | 35 分钟 [数学函数](java-basic/src/extra/MathDemo.java)和 [Java32～33](java-basic/src/extra/MathPractice.java)，85 分钟 [日期换算](java-basic/src/extra/DateDemo.java)和 [Java34～35](java-basic/src/extra/DatePractice.java) | 闰年二月正确，跨年减 12 小时正确。说明题设固定时差的局限 |
| [ ] 12/25 周五 | 2h | 30 分钟检查 40 题，90 分钟 [成绩管理任务 1、2](java-basic/src/projects/GradebookPractice.java) | 学号保留前导零，重复添加不覆盖原记录 |

### 周日的 480 分钟

| 分钟 | 练习 | 重点 |
| ---: | --- | --- |
| 60 | [Java03](java-basic/src/lesson04/TypePractice.java)、[Java04](java-basic/src/lesson06/OperatorPractice.java)、[Java05、06](java-basic/src/lesson07/BranchPractice.java) | 临界点与区间 |
| 105 | [Java09、13、15](java-basic/src/lesson07/LoopPractice.java) 和 [Java11、12、14](java-basic/src/lesson07/MethodPractice.java) | long、终止条件、精度和方法返回值 |
| 105 | [闯关 2～7](java-basic/src/lesson08/ChallengePractice.java) | 复用质数判断，再给猜数接上键盘 |
| 60 | [Java17、18 与平均分加练](java-basic/src/lesson09/ArrayPractice.java) | 原地反转、空数组、有效分数 |
| 60 | [Java08、29](java-basic/src/lesson14/StringPractice.java) 和 [Java38](java-basic/src/lesson15/ListPractice.java) | 字符串边界、三种遍历 |
| 90 | 补昨天卡住的题，完成 [17-B 反射赋值](java-basic/src/lesson17/ReflectionPractice.java)和 [18-D 报名表导入](java-basic/src/lesson18/AnnotationPractice.java) | 先完成必填校验和 18-A。导入时排除缺列、空白姓名、非整数和越界分数 |

## 第 8～14 天 · 四个实战项目与后续工具

先运行[成绩导入](java-basic/src/projects/GradebookDemo.java)、[点菜命令](java-basic/src/projects/RestaurantDemo.java)和[按日记账](java-basic/src/projects/LedgerDemo.java)示例，再分步写对应的 Practice。把菜单和业务方法分开，方便将来把输入换成 HTTP 请求。

| 日期 | 时长 | 内容与分配 | 验收 |
| --- | ---: | --- | --- |
| [ ] 12/26 周六 | 8h | 3h [成绩管理任务 3～5](java-basic/src/projects/GradebookPractice.java)与菜单，3h [饭馆点菜](java-basic/src/projects/RestaurantPractice.java)，1h 点菜命令与菜单，1h 重测 | 批量导入跳过错行，成绩同分按学号排序。重复点菜、按行退菜后，第二次结账为 0 |
| [ ] 12/27 周日 | 8h | 4h [记账本](java-basic/src/projects/LedgerPractice.java)，2h 菜单和文件导入导出，2h 配置 Maven 并练 [JDBC](java-labs/src/test/java/lesson19/JdbcDemoTest.java) | 日期包含首尾，读回净额 87150 分。能演示回滚 |
| [ ] 12/28 周一 | 2h | 1h [JUnit](java-labs/src/test/java/lesson20/JunitDemoTest.java)，1h [Mockito](java-labs/src/test/java/lesson25/MockitoDemoTest.java) | 改坏及格条件时测试能报错，0 分和未录入有区别 |
| [ ] 12/29 周二 | 2h | 1h [Lombok](java-labs/src/test/java/lesson21/LombokDemoTest.java)，1h [Fastjson2](java-labs/src/test/java/lesson22/FastjsonDemoTest.java) | 把前端 JSON 数组转为 Java 对象，保留 "001" 和 null |
| [ ] 12/30 周三 | 2h | 45 分钟 [MyBatis 注解](https://cunyu1943.site/JavaPark/mybatis/20200721-annotation)，75 分钟 [数据库版成绩管理任务 1、2](java-labs/src/test/java/projects/StudentMapperTest.java) | 列表按学号排序，插入带单引号的姓名，回滚后查不到 |
| [ ] 12/31 周四 | 2h | 90 分钟 [数据库版任务 3、4](java-labs/src/test/java/projects/StudentMapperTest.java)，30 分钟复查 SQL | 只更新七科成绩，连续两次删除分别影响 1 行、0 行 |
| [ ] 01/01 周五 | 2h | 1h 完成 [MyBatis 任务 5、6](java-labs/src/test/java/projects/StudentMapperTest.java)并在独立 MySQL 练习库验证，1h 总复盘 | 按班级和分数筛选，确认回滚保留已提交的新增记录 |

<a id="labs"></a>

## 运行后续章节和 MyBatis 项目

在 IDEA 中打开 [java-labs/pom.xml](java-labs/pom.xml)，选择 **添加为 Maven 项目**，等待依赖同步。打开对应 `*Test.java`，点类名或方法左侧的运行按钮。首次运行会下载依赖。命令行已安装 Maven 时可从仓库根目录执行以下命令。

```bash
mvn -f java-labs/pom.xml test
mvn -f java-labs/pom.xml -Dtest=StudentMapperTest test
mvn -f java-labs/pom.xml '-Dtest=*AnswerTest' test
```

在 `*DemoTest.java` 和 `StudentMapperTest.java` 里替换 `abort(...)` 或带它的占位方法。原练习模块有 20 个演示用例和 24 个练习用例，保留占位符的练习显示 **Skipped**。参数化测试的每一组输入都会分别计数。

同目录的 `*AnswerTest.java` 是独立的参考答案，共 27 个用例。第一条命令会运行两套测试，第二条只测自己的 MyBatis 作答，第三条只测参考答案。对照时可直接查单题，例如 `bash java-basic/run.sh answer 20-B` 或 `bash java-basic/run.sh answer "数据库 6"`。

MyBatis 默认使用 H2 内存库的 MySQL 模式。切换 MySQL 时，在 IDEA 的测试运行配置里为该测试设置以下环境变量，使用有创建临时表和读写权限的独立练习库。每次测试使用连接私有的临时表，连接关闭后表消失。不要把密码写进源码或提交到仓库。

| 变量 | 填写内容 |
| --- | --- |
| `STUDY_MYSQL_URL` | 例如 `jdbc:mysql://127.0.0.1:3306/java_study`，先准备好练习库 |
| `STUDY_MYSQL_USER` | 练习账号 |
| `STUDY_MYSQL_PASSWORD` | 该账号的密码 |

## 可选第 3 周 · 把成绩管理接到前端

保留原计划的前后端联调目标。另建 `student-manager` 项目，用 Spring Boot、Spring Web、Validation、MyBatis 和熟悉的前端框架。先只展示 Java 单科分数，对外使用 `{ "id": "001", "name": "小林", "score": 85 }`。页面沿用字符串学号。

| 日期 | 时长 | 交付与验证 |
| --- | ---: | --- |
| 01/02 周六 | 8h | 2h 搭项目，3h 用内存列表做查询与新增，3h 写 `fetch` 页面。刷新能看到新增记录 |
| 01/03 周日 | 8h | 3h 做改分、删除与统一错误响应，3h 接 MyBatis 持久表，2h 验证重启后数据仍在。这里另建正式练习表 |
| 01/04 周一 | 2h | 增加最低分筛选、分数降序和同分学号升序。59 与 60 放在同一次请求里验证 |
| 01/05 周二 | 2h | 批量新增加事务。第二条学号重复时，第一条也不能写入 |
| 01/06 周三 | 2h | 用 JUnit 和 MockMvc 验证 0 分、101 分、重复学号和不存在的学号 |
| 01/07 周四 | 2h | 补齐加载、空列表和失败提示。删除返回 204 时跳过 `response.json()` |
| 01/08 周五 | 2h | 独立加姓名搜索。用浏览器 Network 和 IDEA 断点从输入框追到 SQL，补启动说明 |

接口约定沿用 `/api/students`。GET 列表或单人成功返回 200，POST 新增返回 201，PATCH 改分返回 200，DELETE 删除返回 204。格式错误返回 400，查无此人返回 404，学号重复返回 409。失败响应包含 `code` 和 `message`，页面先检查 `response.ok`。

[返回首页](README.md) · [按知识点查题](java-basic/README.md)
