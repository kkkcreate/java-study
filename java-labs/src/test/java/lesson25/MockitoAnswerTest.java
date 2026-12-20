package lesson25;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/** 对照 {@link MockitoDemoTest}，可单独运行每个 practice 测试。 */
class MockitoAnswerTest {
    interface Repository {
        Integer findScore(String id);
    }

    // 类似前端测试给请求函数传入 mock，实现不依赖真实数据库。
    private String badge(Repository repo, String id) {
        Integer score = repo.findScore(id);
        if (score == null) {
            return "未录入";
        }
        return score >= 60 ? "通过" : "重修";
    }

    @Test
    void showPass() {
        Repository repo = mock(Repository.class);
        when(repo.findScore("001")).thenReturn(60);
        assertEquals("通过", badge(repo, "001"));
        verify(repo).findScore("001");
    }

    // 答案 25-基础 分别模拟未录入和零分
    @Test
    void practiceMissingAndZero() {
        // 自测  给 002 模拟未录入、003 模拟 0 分，断言标签分别是“未录入”和“重修”。
        // 提示  Mockito 对 Integer 默认返回 0。“未录入”要显式设为 null，两个学号都要配置。
        // 再验证每个学号只查了一次。把业务代码中的 >= 60 暂改为 > 60，看哪条用例能抓住它。
        Repository repo = mock(Repository.class);
        when(repo.findScore("002")).thenReturn(null);
        when(repo.findScore("003")).thenReturn(0);

        assertEquals("未录入", badge(repo, "002"));
        assertEquals("重修", badge(repo, "003"));
        verify(repo).findScore("002");
        verify(repo).findScore("003");
        verifyNoMoreInteractions(repo);
    }

    interface Audit {
        void log(String text);
    }

    // 答案 25-A 只查询非空白的学号，先去掉两端空白。非法学号直接返回“无效”，不能调用仓库。复用 badge。
    private String guarded(Repository repo, String id) {
        if (id == null || id.isBlank()) return "无效";
        return badge(repo, id.strip());
    }

    @Test
    void practiceNoUnnecessaryRequest() {
        Repository repo = mock(Repository.class);
        assertEquals("无效", guarded(repo, null));
        assertEquals("无效", guarded(repo, "  "));
        verifyNoInteractions(repo);
        when(repo.findScore("007")).thenReturn(61);
        assertEquals("通过", guarded(repo, " 007 "));
        verify(repo).findScore("007");
    }

    // 答案 25-B 综合。调用 badge，查询超时（IllegalStateException）时只重试一次。
    // 成功后只记一条“学号/标签”日志，两次都失败时抛出第二次异常且不记日志。
    private String withRetry(Repository repo, Audit audit, String id) {
        String result;
        try {
            result = badge(repo, id);
        } catch (IllegalStateException timeout) {
            result = badge(repo, id); // 第二次失败时异常向上传递，不会执行下面的日志。
        }
        audit.log(id + "/" + result);
        return result;
    }

    @Test
    void practiceRetry() {
        Repository repo = mock(Repository.class);
        Audit audit = mock(Audit.class);
        when(repo.findScore("A")).thenThrow(new IllegalStateException()).thenReturn(85);
        assertEquals("通过", withRetry(repo, audit, "A"));
        var order = inOrder(repo, audit);
        order.verify(repo, times(2)).findScore("A");
        order.verify(audit).log("A/通过");
        when(repo.findScore("B")).thenThrow(new IllegalStateException("一次"), new IllegalStateException("两次"));
        var error = assertThrows(IllegalStateException.class, () -> withRetry(repo, audit, "B"));
        assertEquals("两次", error.getMessage());
        verify(repo, times(2)).findScore("B");
        verifyNoMoreInteractions(repo, audit);
    }
}
