package lesson14;

import static support.Check.*;

public class StringPractice {
    static final String EMAIL_RULE = "[a-zA-Z0-9]+@[a-zA-Z0-9]+\\.[a-zA-Z0-9]+";

    // Java08 邮箱格式
    // 只按下面的 EMAIL_RULE 判断整串是否匹配。返回“邮箱格式合法”或“邮箱格式不合法”。
    // 这是本题的简化规则，三段都限英文字母与数字。
    static String validateEmail(String input) {
        throw todo(); // TODO 在这里写你的答案
    }

    // Java29 动态字符串
    // 给英文字母串，从右往左每三个字母分一组，用英文逗号连接。尝试用 StringBuilder 完成。
    static String group(String letters) {
        throw todo(); // TODO 在这里写你的答案
    }

    // Java30 统计字母
    // 逐个字符统计指定字母出现了多少次，区分大小写。
    static int occurrences(String text, char target) {
        throw todo(); // TODO 在这里写你的答案
    }

    // 14-A 比较和清理
    // 判断去掉首尾空白后是否等于 admin，忽略大小写。null 或中间有空格都不能匹配。
    static boolean admin(String raw) {
        throw todo(); // TODO 在这里写你的答案
    }

    // 14-B 定位与截取
    // 返回文件最后一个点之后的小写扩展名。只有开头有点、以点结尾或无点时返回空串。假设文件名仅含英文、数字和点。
    static String extension(String name) {
        throw todo(); // TODO 在这里写你的答案
    }

    // 14-C 分隔符与空字段
    // 以字面量 | 分割每行，保留包括末尾在内的所有空字段。每列去掉两端空白，用短横线替换其中的下划线。
    static String[] columns(String line) {
        throw todo(); // TODO 在这里写你的答案
    }

    // 14-D 可变文本
    // 用 char 数组或 StringBuilder 将英文标识符中除首尾以外的字符替换为 *。长度不足 3 时保持原文。
    static String mask(String input) {
        throw todo(); // TODO 在这里写你的答案
    }

    // 14-E 综合 · 标签摘要
    // 按英文逗号切分标签，去掉首尾空白、跳过空项、按原顺序保留首次出现的标签，忽略大小写但保留首次拼写。用 StringJoiner 输出 [A / b]，没有标签时输出“无标签”。
    static String tags(String raw) {
        throw todo(); // TODO 在这里写你的答案
    }

    public static void main(String[] args) {
        test("Java08 邮箱格式", () -> {
            expect("邮箱格式合法", validateEmail("ab3@xy.cn"));
            expect("邮箱格式不合法", validateEmail("ab3@xy_cn"));
            expect("邮箱格式不合法", validateEmail(" a@b.cc"));
            expect("邮箱格式不合法", validateEmail("a@bXcn"));
        });
        test("Java29 动态字符串", () -> {
            expect("ab,cde,fgh", group("abcdefgh"));
            expect("abc,def", group("abcdef"));
            expect("xy", group("xy"));
            expect("", group(""));
        });
        test("Java30 统计字母", () -> {
            expect(2, occurrences("AaBa", 'a'));
            expect(0, occurrences("xyz", 'a'));
            expect(0, occurrences("", 'a'));
        });
        test("14-A 比较和清理", () -> {
            expect(true, admin(new String(" ADMIN ")));
            expect(false, admin(null));
            expect(false, admin("ad min"));
        });
        test("14-B 定位与截取", () -> {
            expect("gz", extension("App.tar.GZ"));
            expect("", extension(".env"));
            expect("", extension("readme"));
            expect("", extension("x."));
        });
        test("14-C 分隔符与空字段", () -> {
            expect(new String[]{"a-b", "", "c", ""}, columns(" a_b ||c|"));
            expect(new String[]{"", ""}, columns("|"));
            expect(new String[]{"x"}, columns("x"));
        });
        test("14-D 可变文本", () -> {
            expect("A***z", mask("AbcDz"));
            expect("ab", mask("ab"));
            expect("", mask(""));
        });
        test("14-E 综合 · 标签摘要", () -> {
            expect("[Vue / Java]", tags(" Vue, Java  ,vue, ,JAVA "));
            expect("无标签", tags(" , , "));
            expect("[A / b / C]", tags("A,b,a,C,B"));
        });
    }
}
