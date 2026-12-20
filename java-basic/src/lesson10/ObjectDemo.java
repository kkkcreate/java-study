package lesson10;

public class ObjectDemo {
    // 封装  通过方法控制状态，调用者不能随意把分数改成 200。
    static class Student {
        private final String id;
        private int score;

        Student(String id) {
            this.id = id;
        }

        void changeScore(int score) {
            if (score < 0 || score > 100) {
                throw new IllegalArgumentException("成绩越界");
            }
            this.score = score;
        }

        String summary() {
            return id + " 得分 " + score;
        }
    }

    // 继承  子类可以扩展展示行为。
    static class Monitor extends Student {
        Monitor(String id) {
            super(id);
        }

        @Override
        String summary() {
            return "班长 " + super.summary();
        }
    }

    // 把“怎样展示”与“从学生取得信息”分开，试着再写一个实现而不改 print 方法。
    // 单一职责和接口隔离  展示器只负责一件事，只依赖一个方法。
    // 依赖倒置和开闭原则  print 接收接口，扩展一种格式时不用改已有流程。
    interface Formatter {
        String render(String text);
    }

    static class Brackets implements Formatter {
        @Override public String render(String text) {
            return "[" + text + "]";
        }
    }

    static class Emphasis implements Formatter {
        @Override public String render(String text) {
            return "*" + text + "*";
        }
    }

    // 里氏替换  传入 Monitor 时仍然应该遵守 Student 的成绩范围和摘要约定。
    static void print(Student row, Formatter formatter) {
        System.out.println(formatter.render(row.summary()));
    }

    static void substitution() {
        Student row = new Monitor("009");
        row.changeScore(85);
        print(row, new Brackets());
        print(row, new Emphasis());
        try {
            row.changeScore(101);
        } catch (IllegalArgumentException ex) {
            System.out.println("拒绝越界修改，原记录仍为 " + row.summary());
        }
    }

    public static void main(String[] args) {
        substitution();
        Student[] rows = {new Student("001"), new Monitor("002")};
        for (Student row : rows) {
            row.changeScore(90);
            // 多态  变量声明为 Student，调用哪个 summary 取决于实际对象。
            System.out.println(row.summary());
        }
    }
}
