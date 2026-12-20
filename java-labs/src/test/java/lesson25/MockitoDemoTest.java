package lesson25;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.abort;
import static org.mockito.Mockito.*;

class MockitoDemoTest {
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

    @Test
    void practiceMissingAndZero() {
        // 自测  给 002 模拟未录入、003 模拟 0 分，断言标签分别是“未录入”和“重修”。
        // 提示  Mockito 对 Integer 默认返回 0。“未录入”要显式设为 null，两个学号都要配置。
        // 再验证每个学号只查了一次。把业务代码中的 >= 60 暂改为 > 60，看哪条用例能抓住它。
        abort("TODO 自己写两个场景，再删除本行");
    }

    interface Audit {
        void log(String text);
    }

    @Test
    void sequenceAndArguments() {
        Repository repo = mock(Repository.class);
        Audit audit = mock(Audit.class);
        when(repo.findScore(anyString())).thenReturn(59, 60);
        audit.log(badge(repo, "001"));
        audit.log(badge(repo, "001"));
        var text = ArgumentCaptor.forClass(String.class);
        verify(audit, times(2)).log(text.capture());
        assertEquals(List.of("重修", "通过"), text.getAllValues());
        verify(repo, times(2)).findScore("001");
        verifyNoMoreInteractions(repo, audit);
    }

    @Test
    void failureAndOrder() {
        Repository repo = mock(Repository.class);
        when(repo.findScore("B")).thenThrow(new IllegalStateException("查询超时"));
        when(repo.findScore("A")).thenReturn(90);
        assertEquals("通过", badge(repo, "A"));
        assertThrows(IllegalStateException.class, () -> badge(repo, "B"));
        var order = inOrder(repo);
        order.verify(repo).findScore("A");
        order.verify(repo).findScore("B");
        verify(repo, never()).findScore("C");
    }

    // 25-A 只查询非空白的学号，先去掉两端空白。非法学号直接返回“无效”，不能调用仓库。复用 badge。
    private String guarded(Repository repo, String id) {
        return abort("TODO 25-A");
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

    // 25-B 综合。调用 badge，查询超时（IllegalStateException）时只重试一次。
    // 成功后只记一条“学号/标签”日志，两次都失败时抛出第二次异常且不记日志。
    private String withRetry(Repository repo, Audit audit, String id) {
        return abort("TODO 25-B");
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
