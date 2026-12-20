package lesson22;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONWriter;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.abort;

class FastjsonDemoTest {
    public static class Student {
        public String id;
        public Integer score;
    }

    @Test
    void roundTrip() {
        // 对照前端 JSON.parse 和 JSON.stringify，注意缺少分数与 0 分的区别。
        String body = "{\"id\":\"001\",\"score\":0}";
        Student row = JSON.parseObject(body, Student.class);
        assertEquals("001", row.id);
        assertEquals(0, row.score);
        JSONObject result = JSON.parseObject(JSON.toJSONString(row));
        assertEquals("001", result.getString("id"));
        assertNull(JSON.parseObject("{}", Student.class).score);
    }

    // 自测  用 Fastjson2 把 JSON 数组解析为指定类型，保持顺序、学号前导零和空分数。
    private List<Student> parseRows(String body) {
        return abort("TODO 解析列表");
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

    @Test
    void treeAndTypedArrays() {
        // JSONObject 适合逐层读取接口外壳，内部数组可以再转成确定的类型。
        JSONObject root = JSON.parseObject("""
                {"data":[{"id":"007","score":0},{"id":"008","score":null}],"total":2}
                """);
        var data = root.getJSONArray("data");
        assertEquals(2, root.getIntValue("total"));
        assertEquals("007", data.getJSONObject(0).getString("id"));
        assertTrue(data.getJSONObject(1).containsKey("score"));
        assertNull(data.getJSONObject(1).getInteger("score"));
        assertFalse(data.getJSONObject(1).containsKey("name"));
        List<Student> rows = data.toJavaList(Student.class);
        assertEquals(0, rows.get(0).score);
        assertNull(rows.get(1).score);
        assertEquals(2, JSON.parseArray(JSON.toJSONString(rows)).size());
    }

    @Test
    void writeNullAndEscapeStrings() {
        Student row = new Student();
        row.id = "A\"B";
        String json = JSON.toJSONString(row, JSONWriter.Feature.WriteNulls);
        assertTrue(JSON.parseObject(json).containsKey("score"));
        assertEquals(row.id, JSON.parseObject(json, Student.class).id);
        assertThrows(JSONException.class, () -> JSON.parseObject("{"));
    }

    // 22-A 读取对象树。区分 score 缺失、显式 null 和数字 0，分别返回“未传”“清空”和数值文本。
    private String patch(String body) {
        return abort("TODO 22-A");
    }

    @Test
    void practicePatch() {
        assertEquals("未传", patch("{}"));
        assertEquals("清空", patch("{\"score\":null}"));
        assertEquals("0", patch("{\"score\":0}"));
        assertEquals("99", patch("{\"score\":99}"));
    }

    // 22-B 综合。读 data 数组，过滤无成绩和分数不在 0～100 的行，保持顺序，返回 JSON 对象。
    // 对象含 ids 字符串数组和 count 数字。缺少 data 视为空数组。
    private String summarize(String response) {
        return abort("TODO 22-B");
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
