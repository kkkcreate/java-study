package projects;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.datasource.unpooled.UnpooledDataSource;
import org.apache.ibatis.mapping.Environment;
import org.apache.ibatis.session.Configuration;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.apache.ibatis.transaction.jdbc.JdbcTransactionFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.abort;

/**
 * 实战四  把成绩管理从内存列表迁移到 MyBatis。
 * 默认使用 H2 的 MySQL 模式。配置专用练习库见 STUDY_PLAN.md。
 * 每次测试独占一个连接和一张临时表。只在下面的 Mapper 中写 SQL。
 */
class StudentMapperTest {
    record Student(String id, String name, String grade, int math, int english,
                   int sport, int javaScore, int cpp, int politics, int algorithm) {}

    interface StudentMapper {
        // 示例  按记录的构造器顺序取列。用 #{} 绑定参数，把学号当作字符串。
        String COLUMNS = "id, name, grade, math, english, sport, java_score, cpp, politics, algorithm";

        @Select("SELECT " + COLUMNS + " FROM study_scores WHERE id = #{id}")
        Student find(@Param("id") String id);

        // 同时绑定班级和最低分。参数名字与 SQL 的占位符一致。
        @Select("SELECT COUNT(*) FROM study_scores WHERE grade = #{group} AND java_score >= #{min}")
        int count(@Param("group") String group, @Param("min") int minimum);

        @org.apache.ibatis.annotations.Update("UPDATE study_scores SET grade = #{grade} WHERE id = #{id}")
        int transfer(@Param("id") String id, @Param("grade") String grade);

        // 练习方法的改法  去掉 default 和整个方法体，以分号结尾，在方法上加 SQL 注解。
        // 任务 1 · 查询  用 @Select 查全部学生，按学号升序，空表应返回空列表。
        default List<Student> list() {
            return abort("TODO 查询全部");
        }

        // 任务 2 · 新增  用 @Insert 写入十列，返回受影响的行数。注意 javaScore 对应 java_score。
        default int add(Student row) {
            return abort("TODO 新增");
        }

        // 任务 3 · 修改  用 @Update 按学号同时更新七科成绩，不能改动姓名、年级或其他学生。
        default int updateScores(Student row) {
            return abort("TODO 修改");
        }

        // 任务 4 · 删除  用 @Delete 按学号删除。学号不存在时返回 0。
        default int remove(@Param("id") String id) {
            return abort("TODO 删除");
        }

        // 任务 5 · 综合查询。按班级和 Java 最低分（含）过滤。分数降序，同分按学号升序。
        // 返回完整 Student 列表，用 @Param 绑定两个参数。复用 COLUMNS 保证构造器参数顺序。
        default List<Student> filter(@Param("grade") String grade, @Param("min") int min) {
            return abort("TODO 班级筛选");
        }
    }

    private SqlSession session;
    private StudentMapper mapper;
    private static final Student LIN = new Student("001", "小林", "一班", 80, 81, 82, 83, 84, 85, 86);
    private static final Student HE = new Student("002", "O'He", "二班", 70, 71, 72, 73, 74, 75, 76);

    @Test
    void demoFind() {
        assertEquals(LIN, mapper.find("001"));
        assertNull(mapper.find("1"));
    }

    @Test
    void demoCountAndTransfer() {
        assertEquals(1, mapper.count("一班", 83));
        assertEquals(0, mapper.count("一班", 84));
        assertEquals(1, mapper.transfer("001", "二班"));
        assertEquals("二班", mapper.find("001").grade());
        session.rollback();
        assertEquals("一班", mapper.find("001").grade());
    }

    @Test
    void practiceByClass() throws SQLException {
        try (var sql = session.getConnection().createStatement()) {
            sql.executeUpdate("""
                    INSERT INTO study_scores VALUES
                    ('002','小安','一班',70,71,72,83,74,75,76),
                    ('003','小周','一班',70,71,72,94,74,75,76),
                    ('004','小李','二班',70,71,72,98,74,75,76)
                    """);
        }
        var result = mapper.filter("一班", 83);
        assertEquals(List.of("003", "001", "002"), result.stream().map(Student::id).toList());
        assertEquals(LIN, result.get(1));
        assertEquals(1, mapper.filter("一班", 84).size());
        assertTrue(mapper.filter("三班", 0).isEmpty());
    }

    // 任务 6 · 复用 1～4 的方法通过整段流程。先提交新增，再验证多步操作的回滚边界。
    @Test
    void practiceCommittedAndRolledBackChanges() {
        mapper.add(HE);
        session.commit();
        assertEquals(2, mapper.list().size());
        mapper.updateScores(new Student("002", "保留原名", "保留原班", 1, 2, 3, 4, 5, 6, 7));
        assertEquals(4, mapper.find("002").javaScore());
        assertEquals(1, mapper.remove("001"));
        assertNull(mapper.find("001"));
        session.rollback();
        assertEquals(List.of(LIN, HE), mapper.list());
        mapper.remove("001");
        mapper.remove("002");
        assertTrue(mapper.list().isEmpty());
    }

    @Test
    void practiceList() throws SQLException {
        assertEquals(List.of(LIN), mapper.list());
        session.clearCache();
        try (var sql = session.getConnection().createStatement()) {
            sql.executeUpdate("INSERT INTO study_scores VALUES ('000','小安','一班',0,1,2,3,4,5,6)");
        }
        assertEquals(List.of("000", "001"), mapper.list().stream().map(Student::id).toList());
    }

    @Test
    void practiceInsertAndRollback() {
        assertEquals(1, mapper.add(HE));
        assertEquals(HE, mapper.find("002"));
        session.rollback();
        assertNull(mapper.find("002"));
        assertEquals(LIN, mapper.find("001"));
    }

    @Test
    void practiceUpdate() {
        assertEquals(0, mapper.updateScores(HE));
        Student change = new Student("001", "不能改名", "不能改班", 90, 91, 92, 93, 94, 95, 96);
        assertEquals(1, mapper.updateScores(change));
        assertEquals(new Student("001", "小林", "一班", 90, 91, 92, 93, 94, 95, 96), mapper.find("001"));
    }

    @Test
    void practiceDelete() {
        assertEquals(0, mapper.remove("999"));
        assertEquals(1, mapper.remove("001"));
        assertNull(mapper.find("001"));
        assertEquals(0, mapper.remove("001"));
    }

    @BeforeEach
    void prepare() throws SQLException {
        String url = System.getenv("STUDY_MYSQL_URL");
        boolean mysql = url != null && !url.isBlank();
        UnpooledDataSource db = mysql
                ? new UnpooledDataSource("com.mysql.cj.jdbc.Driver", url,
                    System.getenv("STUDY_MYSQL_USER"), System.getenv("STUDY_MYSQL_PASSWORD"))
                : new UnpooledDataSource("org.h2.Driver", "jdbc:h2:mem:;MODE=MySQL", "sa", "");

        Environment env = new Environment("practice", new JdbcTransactionFactory(), db);
        Configuration config = new Configuration(env);
        config.addMapper(StudentMapper.class);
        session = new SqlSessionFactoryBuilder().build(config).openSession(false);
        mapper = session.getMapper(StudentMapper.class);
        try (var sql = session.getConnection().createStatement()) {
            sql.execute("""
                    CREATE TEMPORARY TABLE study_scores (
                        id VARCHAR(20) PRIMARY KEY, name VARCHAR(50), grade VARCHAR(20),
                        math INT, english INT, sport INT, java_score INT, cpp INT, politics INT, algorithm INT
                    )
                    """);
            sql.executeUpdate("INSERT INTO study_scores VALUES ('001','小林','一班',80,81,82,83,84,85,86)");
        }
        session.commit(true);
    }

    @AfterEach
    void close() {
        if (session != null) {
            session.close();
        }
    }
}
