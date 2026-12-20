package extra;

import static support.Check.*;

public class ExceptionPractice {
    static class ScoreException extends Exception {
        private static final long serialVersionUID = 1L;

        ScoreException(String message) {
            super(message);
        }
    }

    // Java36 自定义成绩异常
    // 在 0 到 100 之间原样返回成绩。超出范围时抛出 ScoreException，消息为“分数不合法”。
    // 测试调用方会捕获并检查消息。完成后尝试让页面提示区显示这条消息。
    static int validate(int score) throws ScoreException {
        throw todo(); // TODO 在这里写你的答案
    }

    // 异常 A 格式与业务规则
    // 去掉文本两端空白后转为 int，再复用 Java36。遇到非整数返回“格式错误”，越界返回异常消息，合法值返回十进制文本。
    static String display(String raw) {
        throw todo(); // TODO 在这里写你的答案
    }

    // 异常 B 综合 · 保留错误原因
    // 批量读取若干分数并返回总和。遇到第一个无效值时抛 IllegalArgumentException，消息为“第N行”，行号从 1 起。保留 NumberFormatException 或 ScoreException 作为 cause。
    static int sum(String... lines) {
        throw todo(); // TODO 在这里写你的答案
    }

    public static void main(String[] args) {
        test("Java36 自定义成绩异常", () -> {
            expect(0, validate(0));
            expect(100, validate(100));
            expect(75, validate(75));
            for (int bad : new int[]{-1, 101}) {
                try {
                    validate(bad);
                    throw new AssertionError("越界成绩应抛出 ScoreException");
                } catch (ScoreException error) {
                    expect("分数不合法", error.getMessage());
                }
            }
        });
        test("异常 A 格式与业务规则", () -> {
            expect("75", display(" 075 "));
            expect("分数不合法", display("101"));
            expect("格式错误", display("??"));
        });
        test("异常 B 综合 · 保留错误原因", () -> {
            expect(175, sum("75", "100"));
            var error = expectThrows(IllegalArgumentException.class, () -> sum("1", "x", "101"));
            expect("第2行", error.getMessage());
            expect(NumberFormatException.class, error.getCause().getClass());
            var range = expectThrows(IllegalArgumentException.class, () -> sum("-1"));
            expect(ScoreException.class, range.getCause().getClass());
        });
    }
}
