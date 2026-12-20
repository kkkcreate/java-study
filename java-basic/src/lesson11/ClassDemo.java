package lesson11;

public class ClassDemo {
    static class Cart {
        private final String owner;
        private int items;

        Cart() {
            this("游客"); // 同一个类的另一个构造器
        }

        Cart(String owner) {
            this.owner = owner;
        }

        void add() {
            add(1); // 重载看参数列表，不能只改返回类型。
        }

        void add(int quantity) {
            items += quantity;
        }

        @Override
        public String toString() {
            return owner + " 的购物车有 " + items + " 件";
        }
    }

    static void fill(Cart cart) {
        cart.add(2);
        cart = new Cart(); // 参数接收引用的副本，重新赋值不会替换调用者的变量。
        cart.add(10);
    }

    // JavaBean 通常提供 public 无参构造器、私有属性和规范的访问器。
    // boolean 的 getter 可以用 is 开头。普通方法与构造器不同，要写返回类型。
    public static class Product {
        private String code;
        private boolean available;

        public Product() {
            this("待分配", false);
        }

        public Product(String code, boolean available) {
            this.code = code;
            this.available = available;
        }

        public String getCode() { return code; }
        public void setCode(String code) { this.code = code; }
        public boolean isAvailable() { return available; }
        public void setAvailable(boolean available) { this.available = available; }
    }

    static void beanExample() {
        Product first = new Product();
        Product alias = first;
        Product other = new Product("A", true);
        alias.setCode("A");
        first.setAvailable(true);
        System.out.println(first.getCode() + " 上架 " + first.isAvailable());
        System.out.println("同一引用 " + (first == alias) + "，同编号不同实例 " + (first != other));
    }

    public static void main(String[] args) {
        beanExample();
        Cart cart = new Cart("小林");
        cart.add();
        fill(cart);
        System.out.println(cart); // 小林有 3 件。试着解释 10 去了哪里。
    }
}
