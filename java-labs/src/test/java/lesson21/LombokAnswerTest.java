package lesson21;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;
import lombok.ToString;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** 对照 {@link LombokDemoTest}，可单独运行每个 practice 测试。 */
class LombokAnswerTest {
    // 答案 21-基础 同时生成读写方法，Integer 允许区分 null 和 0。
    @Getter
    @Setter
    static class Filter {
        private Integer minScore;
    }

    @Test
    void practiceFilter() throws ReflectiveOperationException {
        Filter filter = new Filter();
        var getter = Filter.class.getMethod("getMinScore");
        assertNull(getter.invoke(filter));
        Filter.class.getMethod("setMinScore", Integer.class).invoke(filter, 0);
        assertEquals(0, getter.invoke(filter));
    }

    // 答案 21-A 两种构造器与只读访问器。这里不用 @Data，避免额外生成 setter。
    @NoArgsConstructor
    @AllArgsConstructor
    @Getter
    static class PageRequest {
        private Integer page;
        private Integer size;
    }

    @Test
    void practiceConstructors() throws ReflectiveOperationException {
        Class<PageRequest> type = PageRequest.class;
        assertNotNull(type.getConstructor().newInstance());
        var row = type.getConstructor(Integer.class, Integer.class).newInstance(2, 25);
        assertEquals(2, type.getMethod("getPage").invoke(row));
        assertEquals(25, type.getMethod("getSize").invoke(row));
        assertThrows(NoSuchMethodException.class, () -> type.getMethod("setPage", Integer.class));
    }

    // 答案 21-B 综合。用 Lombok 让 StudentKey 只按 id 比较和计算哈希值，toString 排除 note。
    // 两个构造参数的顺序不变。为 id 加非空约束。
    @AllArgsConstructor
    @EqualsAndHashCode(onlyExplicitlyIncluded = true)
    @ToString
    static class StudentKey {
        @NonNull
        @EqualsAndHashCode.Include
        private String id;

        @ToString.Exclude
        private String note;
    }

    @Test
    void practiceIdentity() {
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
