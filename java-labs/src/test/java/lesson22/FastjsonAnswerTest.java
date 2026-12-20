package lesson22;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/** 对照 {@link FastjsonDemoTest}，可单独运行每个 practice 测试。 */
class FastjsonAnswerTest {
    public static class Student {
        public String id;
        public Integer score;
    }

    // 答案 22-基础 用 Fastjson2 把 JSON 数组解析为指定类型，保持顺序、学号前导零和空分数。
    private List<Student> parseRows(String body) {
        // String 学号保留前导零，Integer 分数允许缺失。
        return JSON.parseArray(body, Student.class);
    }

    @Test
    void practiceRows() {
        var rows = parseRows("[{\"id\":\"001\"},{\"id\":\"002\",\"score\":0}]");
        assertEquals(2, rows.size());
        assertEquals("001", rows.get(0).id);
        assertNull(rows.get(0).score);
        assertEquals(0, rows.get(1).score);
        assertTrue(parseRows("[]").isEmpty());
    }

    // 答案 22-A 读取对象树。区分 score 缺失、显式 null 和数字 0，分别返回“未传”“清空”和数值文本。
    private String patch(String body) {
        JSONObject patch = JSON.parseObject(body);
        // 类似前端先检查属性是否存在，再判断值是否为 null。
        if (!patch.containsKey("score")) return "未传";
        if (patch.get("score") == null) return "清空";
        return patch.getString("score");
    }

    @Test
    void practicePatch() {
        assertEquals("未传", patch("{}"));
        assertEquals("清空", patch("{\"score\":null}"));
        assertEquals("0", patch("{\"score\":0}"));
        assertEquals("99", patch("{\"score\":99}"));
    }

    // 答案 22-B 综合。读 data 数组，过滤无成绩和分数不在 0～100 的行，保持顺序，返回 JSON 对象。
    // 对象含 ids 字符串数组和 count 数字。缺少 data 视为空数组。
    private String summarize(String response) {
        var data = JSON.parseObject(response).getJSONArray("data");
        List<String> ids = new ArrayList<>();
        if (data != null) {
            for (Student row : data.toJavaList(Student.class)) {
                if (row == null || row.score == null) continue;
                if (row.score >= 0 && row.score <= 100) ids.add(row.id);
            }
        }
        JSONObject result = new JSONObject();
        result.put("ids", ids);
        result.put("count", ids.size());
        return JSON.toJSONString(result);
    }

    @Test
    void practiceSummary() {
        String input = """
                {"data":[{"id":"007","score":0},{"id":"008"},{"id":"009","score":101},{"id":"X","score":100}]}
                """;
        var result = JSON.parseObject(summarize(input));
        assertEquals(List.of("007", "X"), result.getJSONArray("ids").toJavaList(String.class));
        assertEquals(2, result.getInteger("count"));
        assertTrue(JSON.parseObject(summarize("{}")).getJSONArray("ids").isEmpty());
    }
}
