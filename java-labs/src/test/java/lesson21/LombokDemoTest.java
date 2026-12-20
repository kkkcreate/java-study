package lesson21;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.Value;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.abort;

class LombokDemoTest {
    @Data
    static class ScoreForm {
        private String id;
        private int score;
    }

    @Value
    static class Row {
        String id;
        int score;
    }

    @Test
    void compareFormAndRow() {
        ScoreForm form = new ScoreForm();
        form.setId("001");
        form.setScore(85);
        Row saved = new Row(form.getId(), form.getScore());
        form.setScore(90);
        assertEquals(new Row("001", 85), saved);
        assertEquals(90, form.getScore());
    }

    // 自测  不手写方法，用 Lombok 为 Filter 生成公开的 getter 和 setter，保留无参构造。
    static class Filter {
        private Integer minScore;
    }

    @Test
    void practiceFilter() throws ReflectiveOperationException {
        abort("TODO 添加注解后删除本行，测试通过反射验证生成的方法");
        Filter filter = new Filter();
        var getter = Filter.class.getMethod("getMinScore");
        assertNull(getter.invoke(filter));
        Filter.class.getMethod("setMinScore", Integer.class).invoke(filter, 0);
        assertEquals(0, getter.invoke(filter));
    }

    // 必填字段进构造器，可变字段单独开放 setter。比较身份时只比较 id。
    @Getter
    @RequiredArgsConstructor
    @EqualsAndHashCode(onlyExplicitlyIncluded = true)
    @ToString
    static class Account {
        @NonNull @EqualsAndHashCode.Include private final String id;
        @Setter private String name;
        @Setter @ToString.Exclude private String internalNote;
    }

    @NoArgsConstructor
    @AllArgsConstructor
    @Getter
    static class Params {
        private Integer page;
        private Integer size;
    }

    @Test
    void constructorsEqualityAndPrinting() {
        Account row = new Account("001");
        row.setName("小林");
        row.setInternalNote("不要输出");
        assertEquals(new Account("001"), row);
        assertNotEquals(new Account("002"), row);
        assertFalse(row.toString().contains("不要输出"));
        assertThrows(NullPointerException.class, () -> new Account(null));
        assertNull(new Params().getPage());
        assertEquals(20, new Params(1, 20).getSize());
    }

    // 注解背后仍有 Java 代码。用 IDEA 查看生成的成员，比较 try-with-resources、显式锁和受检异常。
    @lombok.extern.java.Log
    static class ImportCount {
        private int count;

        @lombok.Synchronized
        @lombok.SneakyThrows(java.io.IOException.class)
        int read(String text) {
            @lombok.Cleanup java.io.BufferedReader reader =
                    new java.io.BufferedReader(new java.io.StringReader(text));
            while (reader.readLine() != null) {
                count++;
            }
            log.fine("读取完成");
            return count;
        }
    }

    @Test
    void resourceAndCounter() {
        var counter = new ImportCount();
        assertEquals(2, counter.read("a\nb"));
        assertEquals(3, counter.read("c"));
    }

    // 21-A 只用注解为 PageRequest 生成无参和全参构造器、getter。要求没有 setPage 方法。
    static class PageRequest {
        private Integer page;
        private Integer size;
    }

    @Test
    void practiceConstructors() throws ReflectiveOperationException {
        abort("TODO 21-A");
        Class<PageRequest> type = PageRequest.class;
        assertNotNull(type.getConstructor().newInstance());
        var row = type.getConstructor(Integer.class, Integer.class).newInstance(2, 25);
        assertEquals(2, type.getMethod("getPage").invoke(row));
        assertEquals(25, type.getMethod("getSize").invoke(row));
        assertThrows(NoSuchMethodException.class, () -> type.getMethod("setPage", Integer.class));
    }

    // 21-B 综合。用 Lombok 让 StudentKey 只按 id 比较和计算哈希值，toString 排除 note。
    // 两个构造参数的顺序不变。为 id 加非空约束。
    @AllArgsConstructor
    static class StudentKey {
        private String id;
        private String note;
    }

    @Test
    void practiceIdentity() {
        abort("TODO 21-B");
        var a = new StudentKey("001", "内部标记");
        var b = new StudentKey("001", "已改名");
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, new StudentKey("002", "内部标记"));
        assertTrue(a.toString().contains("001"));
        assertFalse(a.toString().contains("内部标记"));
        assertThrows(NullPointerException.class, () -> new StudentKey(null, "测试"));
    }
}
