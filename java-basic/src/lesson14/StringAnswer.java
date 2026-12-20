package lesson14;

import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.StringJoiner;

import static support.Check.*;

/** 对照 {@link StringPractice}。按题号查找解法，运行 main 核对样例。 */
public class StringAnswer {
    static final String EMAIL_RULE = "[a-zA-Z0-9]+@[a-zA-Z0-9]+\\.[a-zA-Z0-9]+";

    // 答案 Java08 邮箱格式
    // 只按下面的 EMAIL_RULE 判断整串是否匹配。返回“邮箱格式合法”或“邮箱格式不合法”。
    // 这是本题的简化规则，三段都限英文字母与数字。
    static String validateEmail(String input) {
        // matches 要求整个字符串匹配，所以前后空白不会被忽略。
        return input.matches(EMAIL_RULE) ? "邮箱格式合法" : "邮箱格式不合法";
    }

    // 答案 Java29 动态字符串
    // 给英文字母串，从右往左每三个字母分一组，用英文逗号连接。尝试用 StringBuilder 完成。
    static String group(String letters) {
        StringBuilder result = new StringBuilder(letters);
        // 从右往左插入，左边未处理的下标不会改变。
        for (int i = letters.length() - 3; i > 0; i -= 3) {
            result.insert(i, ',');
        }
        return result.toString();
    }

    // 答案 Java30 统计字母
    // 逐个字符统计指定字母出现了多少次，区分大小写。
    static int occurrences(String text, char target) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == target) count++;
        }
        return count;
    }

    // 答案 14-A 比较和清理
    // 判断去掉首尾空白后是否等于 admin，忽略大小写。null 或中间有空格都不能匹配。
    static boolean admin(String raw) {
        return raw != null && raw.strip().equalsIgnoreCase("admin");
    }

    // 答案 14-B 定位与截取
    // 返回文件最后一个点之后的小写扩展名。只有开头有点、以点结尾或无点时返回空串。假设文件名仅含英文、数字和点。
    static String extension(String name) {
        int dot = name.lastIndexOf('.');
        if (dot <= 0 || dot == name.length() - 1) return "";
        return name.substring(dot + 1).toLowerCase(Locale.ROOT);
    }

    // 答案 14-C 分隔符与空字段
    // 以字面量 | 分割每行，保留包括末尾在内的所有空字段。每列去掉两端空白，用短横线替换其中的下划线。
    static String[] columns(String line) {
        // split 的第一个参数是正则，竖线要转义。负数限制使结尾的空列也留下来。
        String[] fields = line.split("\\|", -1);
        for (int i = 0; i < fields.length; i++) {
            fields[i] = fields[i].strip().replace('_', '-');
        }
        return fields;
    }

    // 答案 14-D 可变文本
    // 用 char 数组或 StringBuilder 将英文标识符中除首尾以外的字符替换为 *。长度不足 3 时保持原文。
    static String mask(String input) {
        char[] chars = input.toCharArray();
        for (int i = 1; i < chars.length - 1; i++) {
            chars[i] = '*';
        }
        return new String(chars);
    }

    // 答案 14-E 综合 · 标签摘要
    // 按英文逗号切分标签，去掉首尾空白、跳过空项、按原顺序保留首次出现的标签，忽略大小写但保留首次拼写。用 StringJoiner 输出 [A / b]，没有标签时输出“无标签”。
    static String tags(String raw) {
        Set<String> seen = new HashSet<>();
        StringJoiner result = new StringJoiner(" / ", "[", "]");
        result.setEmptyValue("无标签");
        for (String item : raw.split(",")) {
            String tag = item.strip();
            // 标准化后的值用于判重，显示时保留第一次出现的大小写。
            if (!tag.isEmpty() && seen.add(tag.toLowerCase(Locale.ROOT))) {
                result.add(tag);
            }
        }
        return result.toString();
    }

    // 核对样例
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
