package extra;

public class ExceptionDemo {
    static int parsePage(String raw) {
        int page = Integer.parseInt(raw);
        if (page < 1) {
            throw new IllegalArgumentException("页码至少为 1");
        }
        return page;
    }

    static class InvalidPage extends Exception {
        private static final long serialVersionUID = 1L;
        InvalidPage(String input, Throwable cause) {
            super("无法读取页码 " + input, cause);
        }
    }

    static int read(String input) throws InvalidPage {
        try {
            return parsePage(input);
        } catch (IllegalArgumentException error) {
            throw new InvalidPage(input, error); // 转成业务异常并保留底层原因
        } finally {
            System.out.println("处理结束 " + input); // 成功返回和抛出异常都会执行
        }
    }

    static void inspectCause() {
        try {
            System.out.println(read("2"));
            read("abc");
        } catch (InvalidPage error) {
            System.out.println(error.getMessage() + "，原因为 " + error.getCause().getClass().getSimpleName());
        }
    }

    public static void main(String[] args) {
        inspectCause();
        for (String value : new String[]{"2", "0", "abc"}) {
            try {
                System.out.println("加载第 " + parsePage(value) + " 页");
            } catch (NumberFormatException ex) {
                System.out.println("请输入整数");
            } catch (IllegalArgumentException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }
}
