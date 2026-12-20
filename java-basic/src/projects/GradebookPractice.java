package projects;

import java.util.ArrayList;
import java.util.List;

import static support.Check.*;

public class GradebookPractice {
    // record 为每个字段生成同名读取方法。例 student.scores() 和 student.id()。
    record Student(String id, String name, String group, List<Integer> scores) {
        Student {
            scores = List.copyOf(scores);
        }
    }

    private static final Student LIN = new Student("001", "小林", "一班", List.of(80, 80, 80, 80, 80, 80, 81));
    private static final Student ZHOU = new Student("002", "小周", "一班", List.of(95, 85, 90, 90, 90, 90, 90));
    private final List<Student> students = new ArrayList<>();

    // 成绩 1 · 数组、循环、类型转换
    // 成绩按数学、英语、体育、Java、C++、政治、算法的顺序存放。
    // 恰好有七科且每科都在 0 到 100 之间才算有效。先完成校验，再算有效学生的均分，不要向下取整。
    static boolean valid(List<Integer> scores) {
        throw todo(); // TODO
    }

    static double average(Student student) {
        throw todo(); // TODO
    }

    // 成绩 2 · 对象、String、列表
    // 按学号内容查找，没找到返回 null。添加成功返回 true，成绩无效或学号重复返回 false。
    // 重复提交不得覆盖原记录。学号 "001" 和 "1" 不同。
    Student find(String id) {
        throw todo(); // TODO
    }

    boolean add(Student student) {
        throw todo(); // TODO
    }

    // 成绩 3 · 修改和删除
    // 只更新七科成绩，保留姓名、班级和学号。分数无效或找不到学生时不修改并返回 false。
    // 按学号删除时返回是否确实删掉了一条。
    boolean update(String id, List<Integer> scores) {
        throw todo(); // TODO
    }

    boolean remove(String id) {
        throw todo(); // TODO
    }

    // 成绩 4 · 统计与排序
    // 返回包含全部学生的副本，按均分降序排列，同分按学号升序，原始列表保留录入顺序。
    // 加练  用 Scanner 和 switch 实现录入、均分统计、查找、改分、删除、排名、显示全部和退出。
    // 手动验收  录入两人，将其中一人的成绩改高，打印排名，再删除一人，最后输入 0 退出。
    List<Student> ranking() {
        throw todo(); // TODO
    }

    // 成绩 5 · 综合批量导入
    // 每行格式为学号,姓名,班级,七个整数成绩。去掉各列首尾空白，拒绝空字段、列数错误、非法分数和重复学号。
    // 复用 add，跳过错误行并按顺序返回它们的行号（从 1 开始）。导入前的记录不得丢失。
    List<Integer> importRows(List<String> lines) {
        throw todo(); // TODO
    }

    public static void main(String[] args) {
        test("成绩 1 · 数组、循环、类型转换", () -> {
            expect(true, valid(List.of(0, 100, 60, 70, 90, 88, 75)));
            expect(false, valid(List.of(60, 70)));
            expect(false, valid(List.of(60, 70, 80, 80, 90, 87, 101)));
            expect(false, valid(List.of(-1, 70, 80, 80, 90, 87, 20)));
            close(561.0 / 7, average(LIN));
        });
        test("成绩 2 · 对象、String、列表", () -> {
            var book = new GradebookPractice();
            expect(null, book.find("001"));
            expect(true, book.add(LIN));
            expect(false, book.add(new Student("001", "同号", "二班", ZHOU.scores())));
            expect(false, book.add(new Student("003", "缺考", "一班", List.of(90))));
            expect(LIN, book.find(new String("001")));
            expect(null, book.find("1"));
            expect(List.of(LIN), book.students);
        });
        test("成绩 3 · 修改和删除", () -> {
            var book = new GradebookPractice();
            book.students.add(LIN);
            expect(false, book.update("009", ZHOU.scores()));
            expect(false, book.update("001", List.of(101)));
            expect(List.of(LIN), book.students);
            expect(true, book.update("001", ZHOU.scores()));
            expect(new Student("001", "小林", "一班", ZHOU.scores()), book.students.get(0));
            expect(true, book.remove("001"));
            expect(false, book.remove("001"));
            expect(true, book.students.isEmpty());
        });
        test("成绩 4 · 统计与排序", () -> {
            var book = new GradebookPractice();
            expect(List.of(), book.ranking());
            Student tie = new Student("003", "小安", "二班", ZHOU.scores());
            book.students.addAll(List.of(LIN, tie, ZHOU));
            expect(List.of(ZHOU, tie, LIN), book.ranking());
            expect(List.of(LIN, tie, ZHOU), book.students);
        });
        test("成绩 5 · 综合批量导入", () -> {
            var book = new GradebookPractice();
            book.students.add(LIN);
            var bad = book.importRows(List.of(
                    "002, 小周 ,一班,95,85,90,90,90,90,90",
                    "001,同号,一班,90,90,90,90,90,90,90",
                    "003,缺列",
                    "003,小方,二班,0,1,x,3,4,5,6",
                    "003,小方,二班,0,1,2,3,4,5,101",
                    "003, ,二班,0,1,2,3,4,5,6",
                    "003,小方,二班,0,1,2,3,4,5,6"));
            expect(List.of(2, 3, 4, 5, 6), bad);
            expect(3, book.students.size());
            expect(LIN, book.find("001"));
            expect(ZHOU, book.ranking().get(0));
            expect(true, book.update("003", List.of(100, 100, 100, 100, 100, 100, 100)));
            expect("003", book.ranking().get(0).id());
            expect(true, book.remove("003"));
            expect(List.of(ZHOU, LIN), book.ranking());
        });
    }
}
