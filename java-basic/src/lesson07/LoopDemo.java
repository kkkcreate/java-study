package lesson07;

import java.util.Scanner;

public class LoopDemo {
    static void seating() {
        // 嵌套循环。普通 break 只退出内层，带标签的 break 可以结束整场搜索。
        rows:
        for (int row = 1; row <= 3; row++) {
            for (int column = 1; column <= 4; column++) {
                if (column == 2) {
                    continue; // 过道
                }
                if (row == 2 && column == 3) {
                    System.out.println("找到预订座位，结束搜索");
                    break rows;
                }
                System.out.printf("检查 %d 排 %d 座%n", row, column);
            }
        }
    }

    static void compareLoops(int remaining) {
        int checks = 0;
        while (checks < remaining) {
            checks++;
        }
        int attempts = 0;
        do {
            attempts++;
        } while (attempts < remaining);
        System.out.printf("上限 %d，while 执行 %d 次，do-while 执行 %d 次%n", remaining, checks, attempts);
    }

    public static void main(String[] args) {
        seating();
        compareLoops(0);
        compareLoops(3);
        for (int page = 1; page <= 3; page++) {
            System.out.println("加载第 " + page + " 页");
        }

        int sum = 0;
        int count = 0;
        try (Scanner scores = new Scanner("60 101 61 -1 90")) {
            while (scores.hasNextInt()) {
                int score = scores.nextInt();
                if (score == -1) {
                    break; // 整个循环结束，90 不会读入。
                }
                if (score < 0 || score > 100) {
                    continue; // 只跳过本次，下一轮继续读。
                }
                sum += score;
                count++;
            }
        }
        if (count > 0) {
            System.out.println("有效平均分 " + (double) sum / count);
        }

        int attempts = 0;
        do {
            System.out.println("发起请求，第 " + ++attempts + " 次");
        } while (attempts < 2); // do 块至少执行一次。
    }
}
