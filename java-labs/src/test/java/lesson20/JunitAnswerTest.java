package lesson20;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/** 对照 {@link JunitDemoTest}，可单独运行每个 practice 测试。 */
class JunitAnswerTest {
    private boolean passed(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("成绩越界");
        }
        return score >= 60;
    }

    // 答案 20-基础 同时验证合法的 0 分和越界的 -1 分
    @Test
    void practiceLowerBound() {
        // 0 分是有效成绩，-1 必须抛异常，不能把两种结果都处理成 false。
        // 再暂时把 passed 中的 < 0 改成 <= 0，观察新增测试能否发现错误，然后还原。
        assertFalse(passed(0));
        var error = assertThrows(IllegalArgumentException.class, () -> passed(-1));
        assertEquals("成绩越界", error.getMessage());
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

    // 答案 20-A 读懂参数化测试。返回“越界”“未通过”或“通过”。复用 passed，捕获越界异常。
    private String label(int score) {
        try {
            return passed(score) ? "通过" : "未通过";
        } catch (IllegalArgumentException error) {
            return "越界";
        }
    }

    @ParameterizedTest
    @CsvSource({"-1,越界", "59,未通过", "60,通过", "101,越界"})
    void practiceTable(int score, String expected) {
        assertEquals(expected, label(score));
    }

    // 答案 20-B 综合。用 @BeforeEach 初始化的 history 作为起点，将每个合法成绩加入列表。
    // 验证失败不能改写历史。补写一组 @ParameterizedTest 覆盖 -1 和 101。
    private void record(int score) {
        passed(score); // 校验通过后才能追加。即使不及格，合法分数也要保留。
        history.add(score);
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 101})
    void practiceRejectWithoutChangingHistory(int score) {
        assertThrows(IllegalArgumentException.class, () -> record(score));
        assertEquals(List.of(60), history);
    }

    @Test
    void practiceHistory() {
        record(0);
        assertThrows(IllegalArgumentException.class, () -> record(101));
        record(100);
        assertIterableEquals(List.of(60, 0, 100), history);
    }
}
