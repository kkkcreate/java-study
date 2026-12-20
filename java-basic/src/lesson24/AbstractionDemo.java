package lesson24;

public class AbstractionDemo {
    interface Renderer {
        String render(String text);

        default void show(String text) {
            System.out.println(render(text));
        }
    }

    // 抽象类集中处理通用流程，子类决定具体标签。
    abstract static class Element implements Renderer {
        abstract String tag();

        @Override
        public final String render(String text) {
            return "<" + tag() + ">" + text + "</" + tag() + ">";
        }
    }

    private final String title = "成绩";

    class Heading extends Element {
        @Override String tag() { return "h2"; }
        void display() { show(title); } // 成员内部类可以读外部实例的字段
    }

    interface Caption {
        String PREFIX = "标题"; // 隐含 public static final

        static String clean(String text) {
            return text == null ? "" : text.strip();
        }

        private String wrap(String text) {
            return PREFIX + " [" + text + "]";
        }

        default String caption(String text) {
            return wrap(clean(text));
        }
    }

    // 静态嵌套类无需外部实例。一个类可以实现多个接口。
    static class TextRenderer implements Renderer, Caption {
        @Override public String render(String text) {
            return caption(text);
        }
    }

    static void localRenderer(String prefix) {
        // 局部类只在这个方法中可见，能够读取没有被重新赋值的局部变量。
        class Local implements Renderer {
            @Override public String render(String text) {
                return prefix + Caption.clean(text);
            }
        }
        Renderer renderer = new Local();
        renderer.show(" 结算 ");
        new TextRenderer().show(" 详情 ");
    }

    public static void main(String[] args) {
        localRenderer("导航/");
        AbstractionDemo page = new AbstractionDemo();
        page.new Heading().display();
        Renderer plain = new Renderer() {
            @Override public String render(String text) {
                return "[" + text + "]";
            }
        };
        plain.show("及格");
    }
}
