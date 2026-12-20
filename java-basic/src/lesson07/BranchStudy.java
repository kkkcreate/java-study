package lesson07;

import java.util.Scanner;

public class BranchStudy {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("输入整型：");
        int age = scanner.nextInt();
//        System.out.println("输出：" + age);
        System.out.printf("输出：%d", age);

        System.out.println("输入单精度浮点型：");
        float n1 = scanner.nextFloat();
//        System.out.println("输出：" + n1);
        System.out.printf("输出：%f", n1);

        System.out.println("输入双精度浮点型：");
        double n2 = scanner.nextDouble();
//        System.out.println("输出：" + n2);
        System.out.printf("输出：%f", n2);

        System.out.println("输入字符：");
        String str = scanner.next();
//        System.out.println("输出：" + str);
        System.out.printf("输出：%s", str);
    }
}
