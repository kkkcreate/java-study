package lesson13;

public class ScopeDemo {
    private static int visits; // 所有页面实例共享
    private final String title;
    private int clicks;        // 每个页面实例各有一份，默认值 0

    ScopeDemo(String title) {
        this.title = title;
    }

    void click() {
        int before = clicks;   // 局部变量，离开方法后就不可见
        clicks++;
        visits++;
        System.out.printf("%s 从 %d 到 %d，全部页面共 %d 次%n", title, before, clicks, visits);
    }

    // 不写初值时，字段会先得到默认值。局部变量读取前必须赋值。
    static class Draft {
        int count;
        boolean saved;
        String owner;

        void submit(String owner) {
            this.owner = owner; // 参数遮蔽同名字段
            if (!saved) {
                int revision = ++count; // 只在此代码块可用
                System.out.println("首次提交版本 " + revision);
                saved = true;
            }
        }
    }

    static void defaults() {
        Draft draft = new Draft();
        System.out.printf("初始字段 %d %b %s%n", draft.count, draft.saved, draft.owner);
        draft.submit("小周");
        draft.submit("小林");
        System.out.println("最终版本 " + draft.count + "，所有者 " + draft.owner);
    }

    public static void main(String[] args) {
        defaults();
        ScopeDemo home = new ScopeDemo("首页");
        ScopeDemo cart = new ScopeDemo("购物车");
        home.click();
        cart.click();
        home.click();
    }
}
