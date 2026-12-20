package lesson19;

import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/** 对照 {@link JdbcDemoTest}，可单独运行每个 practice 测试。 */
class JdbcAnswerTest {
    // 未命名的 H2 内存库只属于这次连接。关闭后数据消失，反复运行不冲突。
    private Connection open() throws SQLException {
        Connection db = DriverManager.getConnection("jdbc:h2:mem:");
        try (var sql = db.createStatement()) {
            sql.execute("CREATE TABLE student (id VARCHAR(20) PRIMARY KEY, score INT NOT NULL)");
            sql.executeUpdate("INSERT INTO student VALUES ('001', 85)");
        }
        return db;
    }

    private Integer find(Connection db, String id) throws SQLException {
        try (var query = db.prepareStatement("SELECT score FROM student WHERE id = ?")) {
            query.setString(1, id); // 参数从 1 开始
            try (var rows = query.executeQuery()) {
                return rows.next() ? rows.getInt("score") : null;
            }
        }
    }

    // 答案 19-基础 使用 PreparedStatement 按学号删除，返回影响的行数。不能拼接用户传入的学号。
    private int delete(Connection db, String id) throws SQLException {
        // 学号只作为参数传入，即使包含单引号也不会改变语句结构。
        try (var statement = db.prepareStatement("DELETE FROM student WHERE id = ?")) {
            statement.setString(1, id);
            return statement.executeUpdate();
        }
    }

    @Test
    void practiceDelete() throws SQLException {
        try (Connection db = open()) {
            assertEquals(0, delete(db, "0'01"));
            assertEquals(1, delete(db, "001"));
            assertNull(find(db, "001"));
            assertEquals(0, delete(db, "001"));
        }
    }

    // 答案 19-A 参数查询。返回最低分以上（含）的学号，分数降序，同分按学号升序。必须关闭查询和结果集，保留调用方的连接。
    private List<String> passing(Connection db, int min) throws SQLException {
        String sql = "SELECT id FROM student WHERE score >= ? ORDER BY score DESC, id ASC";
        List<String> ids = new ArrayList<>();
        // 只关闭本方法创建的资源。连接由调用方管理。
        try (var query = db.prepareStatement(sql)) {
            query.setInt(1, min);
            try (var rows = query.executeQuery()) {
                while (rows.next()) {
                    ids.add(rows.getString("id"));
                }
            }
        }
        return ids;
    }

    @Test
    void practiceFilter() throws SQLException {
        try (var db = open(); var sql = db.createStatement()) {
            sql.executeUpdate("INSERT INTO student VALUES ('003',60), ('002',60), ('004',59)");
            assertEquals(List.of("001", "002", "003"), passing(db, 60));
            assertEquals(List.of(), passing(db, 100));
            assertFalse(db.isClosed());
        }
    }

    // 答案 19-B 综合。先新增 first 和 80 分，再新增 second 和 90 分。成功一起提交。
    // 第二条主键冲突时回滚整批并把 SQLException 抛给调用者。传入连接初始自动提交，结束后恢复。
    private void importPair(Connection db, String first, String second) throws SQLException {
        boolean original = db.getAutoCommit();
        db.setAutoCommit(false);
        try {
            try (var add = db.prepareStatement("INSERT INTO student (id, score) VALUES (?, ?)")) {
                add.setString(1, first);
                add.setInt(2, 80);
                add.executeUpdate();
                add.setString(1, second);
                add.setInt(2, 90);
                add.executeUpdate();
            }
            db.commit(); // 两次写入都成功才提交
        } catch (SQLException error) {
            db.rollback();
            throw error;
        } finally {
            db.setAutoCommit(original);
        }
    }

    @Test
    void practiceTransaction() throws SQLException {
        try (var db = open()) {
            importPair(db, "002", "003");
            assertEquals(80, find(db, "002"));
            assertEquals(90, find(db, "003"));
            assertTrue(db.getAutoCommit());
            assertThrows(SQLException.class, () -> importPair(db, "004", "001"));
            assertNull(find(db, "004"));
            assertEquals(85, find(db, "001"));
            assertTrue(db.getAutoCommit());
        }
    }
}
