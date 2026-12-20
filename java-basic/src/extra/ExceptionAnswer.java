package extra;

import static support.Check.*;

/** 对照 {@link ExceptionPractice}。按题号查找解法，运行 main 核对样例。 */
public class ExceptionAnswer {
    static class ScoreException extends Exception {
        private static final long serialVersionUID = 1L;

        ScoreException(String message) {
            super(message);
        }
    }

    // 答案 Java36 自定义成绩异常
    // 在 0 到 100 之间原样返回成绩。超出范围时抛出 ScoreException，消息为“分数不合法”。
    // 测试调用方会捕获并检查消息。完成后尝试让页面提示区显示这条消息。
    static int validate(int score) throws ScoreException {
        if (score < 0 || score > 100) {
            throw new ScoreException("分数不合法");
        }
        return score;
    }

    // 答案 异常 A 格式与业务规则
    // 去掉文本两端空白后转为 int，再复用 Java36。遇到非整数返回“格式错误”，越界返回异常消息，合法值返回十进制文本。
    static String display(String raw) {
        try {
            int score = Integer.parseInt(raw.strip());
            return String.valueOf(validate(score));
        } catch (NumberFormatException error) {
            return "格式错误";
        } catch (ScoreException error) {
            return error.getMessage();
        }
    }

    // 答案 异常 B 综合 · 保留错误原因
    // 批量读取若干分数并返回总和。遇到第一个无效值时抛 IllegalArgumentException，消息为“第N行”，行号从 1 起。保留 NumberFormatException 或 ScoreException 作为 cause。
    static int sum(String... lines) {
        int total = 0;
        for (int i = 0; i < lines.length; i++) {
            try {
                total += validate(Integer.parseInt(lines[i].strip()));
            } catch (NumberFormatException | ScoreException error) {
                // 第二个参数保留原异常，调用方可以通过 getCause() 找到根因。
                throw new IllegalArgumentException("第" + (i + 1) + "行", error);
            }
        }
        return total;
    }

    // 核对样例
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
