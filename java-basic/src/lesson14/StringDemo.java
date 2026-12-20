package lesson14;

import java.util.Arrays;

public class StringDemo {
    static void compareText() {
        String a = "Java";
        String b = new String("Java");
        String original = "  java  ";
        String normalized = original.strip().replace('j', 'J');
        System.out.println("原串 [" + original + "]，新串 [" + normalized + "]");
        System.out.println("同一对象 " + (a == b) + "，同内容 " + a.equals(b));
        System.out.println("忽略大小写 " + a.equalsIgnoreCase("JAVA"));
        System.out.println("空串 " + " ".isEmpty() + "，空白串 " + " ".isBlank());
        System.out.println("安全比较可能为 null 的字段 " + "Java".equals(null));
    }

    static void parseText() {
        String file = "avatar.final.png";
        int dot = file.lastIndexOf('.');
        System.out.println("扩展名 " + file.substring(dot + 1) + "，是否为图片 " + file.endsWith(".png"));
        System.out.println("转义点号 " + Arrays.toString(file.split("\\.")));
        System.out.println("保留末尾空列 " + Arrays.toString("A,,B,".split(",", -1)));
        char[] chars = "java".toCharArray();
        chars[0] = Character.toUpperCase(chars[0]);
        System.out.println(new String(chars) + "，末字符 " + file.charAt(file.length() - 1));
        String icon = "A😀";
        System.out.println("UTF-16 单元 " + icon.length() + "，码点 " + icon.codePointCount(0, icon.length()));
    }

    static void buildText() {
        StringBuilder b = new StringBuilder("ac");
        b.insert(1, "b").append("!");
        System.out.println("插入和追加 " + b);
        b.deleteCharAt(3).replace(0, 1, "A").reverse();
        System.out.println("删除、替换和反转 " + b);
        java.util.StringJoiner names = new java.util.StringJoiner(" / ", "[", "]");
        names.setEmptyValue("无人报名");
        System.out.println(names);
        names.add("小林").add("小周");
        System.out.println(names + "，长度 " + names.length());
    }

    public static void main(String[] args) {
        compareText();
        parseText();
        buildText();
        String fromForm = new String("001");
        System.out.println("比较对象 " + (fromForm == "001"));
        System.out.println("比较内容 " + "001".equals(fromForm));

        String line = "  001,小林,85  ";
        String[] fields = line.strip().split(",", -1);
        System.out.println("原文仍有空格 [" + line + "]");
        System.out.println(Arrays.toString(fields));
        System.out.println("学号三位数字 " + fields[0].matches("\\d{3}"));
        System.out.println("姓氏 " + fields[1].substring(0, 1));
        System.out.println("分隔符位置 " + line.indexOf(','));

        StringBuilder label = new StringBuilder();
        for (String field : fields) {
            label.append('[').append(field).append(']');
        }
        System.out.println(label);
    }
}
