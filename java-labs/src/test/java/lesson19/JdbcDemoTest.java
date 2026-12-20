package lesson19;

import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.abort;

class JdbcDemoTest {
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

    @Test
    void updateThenRollback() throws SQLException {
        try (Connection db = open()) {
            assertEquals(85, find(db, "001"));
            assertNull(find(db, "002"));
            db.setAutoCommit(false);
            try (var update = db.prepareStatement("UPDATE student SET score = ? WHERE id = ?")) {
                update.setInt(1, 90);
                update.setString(2, "001");
                assertEquals(1, update.executeUpdate());
                assertEquals(90, find(db, "001"));
            }
            db.rollback();
            assertEquals(85, find(db, "001"));
        }
    }

    // 自测  使用 PreparedStatement 按学号删除，返回影响的行数。不能拼接用户传入的学号。
    private int delete(Connection db, String id) throws SQLException {
        return abort("TODO 完成删除方法");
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

    @Test
    void batchInsertAndSelect() throws SQLException {
        try (Connection db = open()) {
            db.setAutoCommit(false);
            try (var add = db.prepareStatement("INSERT INTO student VALUES (?, ?)")) {
                for (String id : new String[]{"002", "003"}) {
                    add.setString(1, id);
                    add.setInt(2, 60);
                    add.addBatch();
                }
                assertArrayEquals(new int[]{1, 1}, add.executeBatch());
                db.commit();
            } catch (SQLException error) {
                db.rollback();
                throw error;
            }

            try (var select = db.prepareStatement("SELECT id FROM student WHERE score >= ? ORDER BY id")) {
                select.setInt(1, 60);
                try (var rows = select.executeQuery()) {
                    var ids = new ArrayList<String>();
                    while (rows.next()) {
                        ids.add(rows.getString("id"));
                    }
                    assertEquals(List.of("001", "002", "003"), ids);
                }
            }
        }
    }

    // 连接池复用连接。两个连接使用同一内存库，读已提交级别下，读者应先看到旧值，提交后看到新值。
    @Test
    void isolationAndPool() throws SQLException {
        var pool = org.h2.jdbcx.JdbcConnectionPool.create("jdbc:h2:mem:pool_demo", "sa", "");
        pool.setMaxConnections(2);
        try {
            try (Connection writer = pool.getConnection();
                 Connection reader = pool.getConnection();
                 var sql = writer.createStatement()) {
                assertEquals(2, pool.getActiveConnections());
                sql.execute("CREATE TABLE student (id VARCHAR(20) PRIMARY KEY, score INT)");
                sql.executeUpdate("INSERT INTO student VALUES ('007', 60)");
                reader.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);
                writer.setAutoCommit(false);
                sql.executeUpdate("UPDATE student SET score = 80 WHERE id = '007'");
                assertEquals(60, find(reader, "007"));
                writer.commit();
                assertEquals(80, find(reader, "007"));
            }
            assertEquals(0, pool.getActiveConnections());
        } finally {
            pool.dispose();
        }
    }

    // 19-A 参数查询。返回最低分以上（含）的学号，分数降序，同分按学号升序。必须关闭查询和结果集，保留调用方的连接。
    private List<String> passing(Connection db, int min) throws SQLException {
        return abort("TODO 19-A");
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

    // 19-B 综合。先新增 first 和 80 分，再新增 second 和 90 分。成功一起提交。
    // 第二条主键冲突时回滚整批并把 SQLException 抛给调用者。传入连接初始自动提交，结束后恢复。
    private void importPair(Connection db, String first, String second) throws SQLException {
        abort("TODO 19-B");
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
