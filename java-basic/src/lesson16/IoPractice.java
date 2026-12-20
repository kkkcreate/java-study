package lesson16;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static java.nio.charset.StandardCharsets.UTF_8;
import static support.Check.*;

public class IoPractice {
    // 加练 读取报名表
    // 用 UTF-8 逐行读取给定文件，忽略空行和只有空白的行，去掉每行两端空白，保留原顺序。
    // 输入已由测试写入临时文件。处理完要关闭读取器，不要删除或修改原文件。
    static List<String> rows(Path file) throws IOException {
        throw todo(); // TODO 在这里写你的答案
    }

    // 16-A 目录和文件属性
    // 返回指定目录第一层的普通 .txt 文件名，按自然顺序排列。忽略子目录与其他扩展名，注意关闭目录流。
    static List<String> listText(Path dir) throws IOException {
        throw todo(); // TODO 在这里写你的答案
    }

    // 16-B 字节流复制
    // 用长度为 3 的缓冲区把任意二进制输入完整复制到输出流，返回实际字节总数。不得按字符串转换。两个流由调用者关闭。
    static long copy(InputStream source, OutputStream target) throws IOException {
        throw todo(); // TODO 在这里写你的答案
    }

    // 16-C 综合 · UTF-8 导出
    // 把列表写入 UTF-8 文件，每项后加一个换行符 LF。append 为真时追加，为假时覆盖，文件不存在时创建。关闭流后中文和表情必须能完整读回。
    static void export(Path path, List<String> lines, boolean append) throws IOException {
        throw todo(); // TODO 在这里写你的答案
    }

    public static void main(String[] args) {
        test("加练 读取报名表", () -> {
            Path file = Files.createTempFile("signup-", ".txt");
            try {
                Files.writeString(file, " 001,小林,85 \n  \n\n002,小周,101\n");
                expect(List.of("001,小林,85", "002,小周,101"), rows(file));
                Files.writeString(file, "");
                expect(List.of(), rows(file));
            } finally {
                Files.deleteIfExists(file);
            }
        });
        test("16-A 目录和文件属性", () -> {
            Path dir = Files.createTempDirectory("files-");
            try {
                expect(List.of(), listText(dir));
                for (String name : List.of("z.txt", "a.txt", "b.csv")) {
                    Files.createFile(dir.resolve(name));
                }
                Files.createDirectory(dir.resolve("other.txt"));
                expect(List.of("a.txt", "z.txt"), listText(dir));
            } finally {
                for (String name : List.of("z.txt", "a.txt", "b.csv", "other.txt")) {
                    Files.deleteIfExists(dir.resolve(name));
                }
                Files.deleteIfExists(dir);
            }
        });
        test("16-B 字节流复制", () -> {
            for (byte[] bytes : new byte[][]{new byte[0], {0, -1, 10, 20}, "前端Java".getBytes(UTF_8)}) {
                var out = new ByteArrayOutputStream();
                expect((long) bytes.length, copy(new ByteArrayInputStream(bytes), out));
                expect(bytes, out.toByteArray());
            }
        });
        test("16-C 综合 · UTF-8 导出", () -> {
            Path dir = Files.createTempDirectory("export-");
            Path file = dir.resolve("list.txt");
            try {
                export(file, List.of("007,小林"), true);
                export(file, List.of("008,😀"), true);
                expect("007,小林\n008,😀\n", Files.readString(file, UTF_8));
                export(file, List.of("结束"), false);
                expect("结束\n", Files.readString(file, UTF_8));
                export(file, List.of(), false);
                expect(0L, Files.size(file));
            } finally {
                Files.deleteIfExists(file);
                Files.deleteIfExists(dir);
            }
        });
    }
}
