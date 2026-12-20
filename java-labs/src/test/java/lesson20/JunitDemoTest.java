package lesson20;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.abort;

class JunitDemoTest {
    private boolean passed(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("成绩越界");
        }
        return score >= 60;
    }

    @ParameterizedTest
    @CsvSource({"59,false", "60,true", "100,true"})
    void checkBoundary(int score, boolean expected) {
        assertEquals(expected, passed(score));
    }

    @Test
    void rejectTooHigh() {
        var error = assertThrows(IllegalArgumentException.class, () -> passed(101));
        assertEquals("成绩越界", error.getMessage());
    }

    @Test
    void practiceLowerBound() {
        // 自测  删除 abort，用断言验证 0 分合法但未通过，-1 分会抛出指定异常。
        // 再暂时把 passed 中的 < 0 改成 <= 0，观察新增测试能否发现错误，然后还原。
        abort("TODO 补齐下界测试");
    }

    private final List<Integer> history = new ArrayList<>();

    @BeforeEach
    void prepareExample() {
        history.add(60);
    }

    @AfterEach
    void releaseExample() {
        history.clear();
    }

    @Test
    void groupedAssertions() {
        // 每条用例都有独立准备过程。assertAll 会同时报告多处失败。
        history.add(59);
        assertAll("成绩记录",
                () -> assertIterableEquals(List.of(60, 59), history),
                () -> assertTrue(passed(history.get(0))),
                () -> assertFalse(passed(history.get(1))));
    }

    @Test
    void independentFixture() {
        assertEquals(List.of(60), history);
        assertArrayEquals(new int[]{60}, history.stream().mapToInt(Integer::intValue).toArray());
        assertEquals(2.0 / 3, 0.666667, 0.000001);
    }

    // 20-A 读懂参数化测试。返回“越界”“未通过”或“通过”。复用 passed，捕获越界异常。
    private String label(int score) {
        return abort("TODO 20-A");
    }

    @ParameterizedTest
    @CsvSource({"-1,越界", "59,未通过", "60,通过", "101,越界"})
    void practiceTable(int score, String expected) {
        assertEquals(expected, label(score));
    }

    // 20-B 综合。用 @BeforeEach 初始化的 history 作为起点，将每个合法成绩加入列表。
    // 验证失败不能改写历史。补写一组 @ParameterizedTest 覆盖 -1 和 101。
    private void record(int score) {
        abort("TODO 20-B");
    }

    @Test
    void practiceHistory() {
        record(0);
        assertThrows(IllegalArgumentException.class, () -> record(101));
        record(100);
        assertIterableEquals(List.of(60, 0, 100), history);
    }
}
