package lesson16;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

import static java.nio.charset.StandardCharsets.UTF_8;

public class IoDemo {
    // 目录、路径、追加写入和文件属性。在临时目录内重复操作，不影响已有文件。
    static void fileTree() throws IOException {
        Path dir = Files.createTempDirectory("java-io-");
        Path sub = dir.resolve("reports");
        Path file = sub.resolve("result.txt");
        try {
            Files.createDirectories(sub);
            Files.writeString(file, "甲\n", UTF_8);
            Files.writeString(file, "乙\n", UTF_8, java.nio.file.StandardOpenOption.APPEND);
            java.io.File legacy = file.toFile();
            System.out.println("相对路径 " + dir.relativize(file));
            System.out.printf("目录 %b，普通文件 %b，存在 %b，字节数 %d%n",
                    Files.isDirectory(sub), legacy.isFile(), Files.exists(file), legacy.length());
            try (var files = Files.list(sub)) {
                files.forEach(path -> System.out.println("找到 " + path.getFileName()));
            }
            System.out.println("追加后 " + Files.readAllLines(file, UTF_8));
        } finally {
            Files.deleteIfExists(file);
            Files.deleteIfExists(sub);
            Files.deleteIfExists(dir);
        }
    }

    // 小缓冲区会把一个汉字拆到两次读取中。复制字节按实际长度写，文本解码交给 Reader。
    static void chunks() throws IOException {
        byte[] bytes = "A中文B".getBytes(UTF_8);
        var copy = new java.io.ByteArrayOutputStream();
        try (InputStream in = new java.io.ByteArrayInputStream(bytes)) {
            byte[] buffer = new byte[3];
            int length;
            while ((length = in.read(buffer)) != -1) {
                copy.write(buffer, 0, length);
                System.out.println("本次复制 " + length + " 字节");
            }
        }
        try (var in = new java.io.ByteArrayInputStream(copy.toByteArray());
             var reader = new BufferedReader(new java.io.InputStreamReader(in, UTF_8))) {
            System.out.println("还原文本 " + reader.readLine());
        }
    }

    public static void main(String[] args) throws IOException {
        fileTree();
        chunks();
        // 模拟把表单数据导出到文件，再由后端读取。只使用本次创建的临时文件。
        Path file = Files.createTempFile("scores-", ".txt");
        try {
            System.out.println("文件位置 " + file.toAbsolutePath());
            try (BufferedWriter writer = Files.newBufferedWriter(file, UTF_8)) {
                writer.write("001,小林,85");
                writer.newLine();
                writer.write("002,小周,101");
            } // 离开 try 时自动刷出缓冲区并关闭文件。
            try (BufferedReader reader = Files.newBufferedReader(file, UTF_8)) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println("读取一行 " + line);
                }
            }

            // 同样的内容按字节读取。中文的字符数与 UTF-8 字节数不同。
            try (InputStream input = Files.newInputStream(file)) {
                byte[] bytes = input.readAllBytes();
                String text = new String(bytes, UTF_8);
                System.out.printf("%d 字节，String.length() 为 %d%n", bytes.length, text.length());
            }
            try (OutputStream output = Files.newOutputStream(file)) {
                output.write("完成".getBytes(UTF_8)); // 默认覆盖文件
            }
            System.out.println(Files.readString(file, UTF_8));
        } finally {
            Files.deleteIfExists(file);
        }
    }
}
