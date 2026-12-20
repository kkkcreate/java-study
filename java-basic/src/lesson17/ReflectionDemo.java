package lesson17;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class ReflectionDemo {
    public static class ScoreForm {
        public String id;
        public int score;

        public String preview() {
            return id + " 得分 " + score;
        }
    }

    static class Parent {
        public String source = "表单";
    }

    static class Message extends Parent {
        private String text;
        private Message(String text) { this.text = text; }

        private String preview(int limit) {
            return text.substring(0, Math.min(limit, text.length()));
        }
    }

    static void inspect() throws ReflectiveOperationException {
        Class<Message> type = Message.class;
        System.out.println("全名 " + type.getName() + "，简单名 " + type.getSimpleName());
        // getFields 包含继承的 public 字段。getDeclaredFields 包含本类声明的非公开字段。
        for (Field field : type.getFields()) {
            System.out.println("公开字段 " + field.getName() + " 来自 " + field.getDeclaringClass().getSimpleName());
        }
        for (Field field : type.getDeclaredFields()) {
            System.out.println("本类声明 " + field.getName());
        }

        Constructor<Message> constructor = type.getDeclaredConstructor(String.class);
        Message message = constructor.newInstance("欢迎报名");
        Field text = type.getDeclaredField("text");
        // 本例操作自己定义的嵌套类。其他模块可能拒绝开放私有成员。
        if (text.trySetAccessible()) {
            System.out.println("原值 " + text.get(message));
            text.set(message, "修改成功");
        }
        Method preview = type.getDeclaredMethod("preview", int.class); // int.class 和 Integer.class 不同
        System.out.println("带参调用 " + preview.invoke(message, 2));
        try {
            type.getMethod("preview", int.class);
        } catch (NoSuchMethodException ex) {
            System.out.println("getMethod 只能查找公开方法");
        }
    }

    public static void main(String[] args) throws ReflectiveOperationException {
        inspect();
        Class<ScoreForm> type = ScoreForm.class;
        Constructor<ScoreForm> constructor = type.getDeclaredConstructor();
        ScoreForm form = constructor.newInstance();
        System.out.println("同一个类型 " + (form.getClass() == Class.forName(type.getName())));

        // 模拟按表单字段名赋值。与 JS 的 form[key] 类似，字段名和类型都要在运行时核对。
        String[] cells = "001,小林,85".split(",");
        Field id = type.getField("id");
        id.set(form, cells[0]);
        Field score = type.getField("score");
        score.setInt(form, Integer.parseInt(cells[2]));
        System.out.println(score.getName() + " 的类型 " + score.getType().getSimpleName());

        Method preview = type.getMethod("preview");
        System.out.println("反射调用 " + preview.invoke(form));
        System.out.println("直接调用 " + form.preview());
    }
}
