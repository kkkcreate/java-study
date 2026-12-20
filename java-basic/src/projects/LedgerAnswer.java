package projects;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static java.nio.charset.StandardCharsets.UTF_8;
import static support.Check.*;

/** 对照 {@link LedgerPractice}。按题号查找解法，运行 main 核对样例。 */
public class LedgerAnswer {
    enum Kind { INCOME, EXPENSE }

    record Entry(int id, String category, String account, Kind kind, long cents, LocalDate date, String note) {}

    private static final LocalDate DAY = LocalDate.of(2026, 12, 1);
    private static final Entry PAY = new Entry(1, "工资", "卡", Kind.INCOME, 90000, DAY, "兼职");
    private static final Entry BUS = new Entry(2, "交通", "现金", Kind.EXPENSE, 200, DAY.plusDays(1), "公交");
    private static final Entry FOOD = new Entry(3, "餐饮", "卡", Kind.EXPENSE, 2650, DAY.plusDays(2), "午餐");
    private final List<Entry> entries = new ArrayList<>();

    // 答案 记账 1 · 封装与校验
    // 为账本增加一笔流水。编号不能重复，金额按分存储且必须为正，收入或支出由 kind 表示。
    // 保存成功返回 true，校验失败返回 false，原账本保持不变。
    boolean add(Entry entry) {
        if (entry.cents() <= 0 || entry.kind() == null) return false;
        for (Entry saved : entries) {
            if (entry.id() == saved.id()) return false;
        }
        entries.add(entry);
        return true;
    }

    // 答案 记账 2 · 列表更新
    // 按 id 替换同编号的整笔账目，金额不合法时拒绝。按编号删除，找不到时返回 false。
    // 修改不能改变原来的排列位置。
    boolean update(Entry replacement) {
        if (replacement.cents() <= 0 || replacement.kind() == null) return false;
        for (int i = 0; i < entries.size(); i++) {
            if (entries.get(i).id() == replacement.id()) {
                entries.set(i, replacement); // 原地替换，不改变流水顺序
                return true;
            }
        }
        return false;
    }

    boolean remove(int id) {
        return entries.removeIf(entry -> entry.id() == id);
    }

    // 答案 记账 3 · LocalDate 与条件组合
    // 按起止日期和收支类型筛选，日期含首尾。每一项为 null 表示不限制该项，全部为空时返回所有记录。
    // 按原来的录入顺序返回，不修改账本。
    List<Entry> search(LocalDate start, LocalDate end, Kind kind) {
        List<Entry> result = new ArrayList<>();
        for (Entry entry : entries) {
            // 只排除早于起点或晚于终点的记录，保留首尾日期。
            if (start != null && entry.date().isBefore(start)) continue;
            if (end != null && entry.date().isAfter(end)) continue;
            if (kind != null && entry.kind() != kind) continue;
            result.add(entry);
        }
        return result;
    }

    // 答案 记账 4 · 汇总与文件读写
    // 返回收入减支出的净额，单位为分。没有记录时返回 0。
    // 加练  用 Scanner 做增删改查、按日期或类型筛选和退出。退出时把账目导出到自己指定的 UTF-8 文件。
    // 手动验收  用下面三条样例导出，再读回新账本。核对中文备注、笔数和净额 87150 分。
    long balance() {
        long total = 0;
        for (Entry entry : entries) {
            total += entry.kind() == Kind.INCOME ? entry.cents() : -entry.cents();
        }
        return total;
    }

    // 答案 记账 5 · 综合文件往返
    // 把当前账本按录入顺序覆盖写入 UTF-8 文件。字段按 Entry 顺序用制表符分隔，无标题。日期用 ISO 格式，收支用枚举名。
    // 字段不含制表符或换行，备注允许为空。load 将合法文件读入新账本，复用 add。测试会检查多次保存、空备注、中文和恢复后的筛选与余额。
    void save(Path target) throws IOException {
        // newBufferedWriter 默认创建或覆盖，连续保存不会追加出重复流水。
        try (var writer = Files.newBufferedWriter(target, UTF_8)) {
            for (Entry entry : entries) {
                String row = String.join("\t", Integer.toString(entry.id()), entry.category(),
                        entry.account(), entry.kind().name(), Long.toString(entry.cents()),
                        entry.date().toString(), entry.note());
                writer.write(row);
                writer.newLine();
            }
        }
    }

    static LedgerAnswer load(Path file) throws IOException {
        LedgerAnswer result = new LedgerAnswer();
        for (String row : Files.readAllLines(file, UTF_8)) {
            // split 不加 -1 会丢掉空备注，导致最后一列消失。
            Entry entry = parseEntry(row.split("\t", -1));
            if (!result.add(entry)) throw new IllegalArgumentException("流水重复或金额有误");
        }
        return result;
    }

    private static Entry parseEntry(String[] fields) {
        if (fields.length != 7) throw new IllegalArgumentException("需要七列数据");
        return new Entry(Integer.parseInt(fields[0]), fields[1], fields[2], Kind.valueOf(fields[3]),
                Long.parseLong(fields[4]), LocalDate.parse(fields[5]), fields[6]);
    }

    // 答案 记账 菜单
    // console 后可指定练习文件。省略路径时使用新的临时文件。
    void menu(Scanner input) {
        while (true) {
            System.out.println("1 新增  2 修改  3 删除  4 查询  5 余额  0 保存并退出");
            if (!input.hasNextLine()) return;
            String command = input.nextLine().strip();
            try {
                switch (command) {
                    case "0" -> { return; }
                    case "1", "2" -> {
                        System.out.println("输入编号,分类,账户,INCOME或EXPENSE,分,年-月-日,备注");
                        if (!input.hasNextLine()) return;
                        String line = input.nextLine();
                        if (line.contains("\t")) throw new IllegalArgumentException("不能含制表符");
                        Entry row = parseEntry(line.split(",", 7));
                        boolean changed = command.equals("1") ? add(row) : update(row);
                        System.out.println(changed ? "已保存到列表" : "编号或金额有误");
                    }
                    case "3" -> {
                        System.out.println("输入编号");
                        if (!input.hasNextLine()) return;
                        int id = Integer.parseInt(input.nextLine().strip());
                        System.out.println(remove(id) ? "已删除" : "未找到");
                    }
                    case "4" -> {
                        System.out.println("输入起始日,结束日,类型。不限的项留空，查询全部输入两个英文逗号");
                        if (!input.hasNextLine()) return;
                        String[] fields = input.nextLine().split(",", -1);
                        if (fields.length != 3) throw new IllegalArgumentException("需要三个筛选条件");
                        LocalDate from = fields[0].isBlank() ? null : LocalDate.parse(fields[0].strip());
                        LocalDate to = fields[1].isBlank() ? null : LocalDate.parse(fields[1].strip());
                        Kind kind = fields[2].isBlank() ? null : Kind.valueOf(fields[2].strip());
                        search(from, to, kind).forEach(System.out::println);
                    }
                    case "5" -> System.out.println("净额 " + balance() + " 分");
                    default -> System.out.println("请输入 0～5");
                }
            } catch (IllegalArgumentException | DateTimeException error) {
                System.out.println("请检查编号、金额、类型和日期格式");
            }
        }
    }

    // 核对样例
    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("console")) {
            try {
                Path file = args.length > 1 ? Path.of(args[1]) : Files.createTempFile("ledger-", ".tsv");
                LedgerAnswer book = Files.exists(file) ? load(file) : new LedgerAnswer();
                book.menu(new Scanner(System.in));
                book.save(file);
                System.out.println("已保存到 " + file.toAbsolutePath());
            } catch (IOException | IllegalArgumentException | DateTimeException error) {
                System.err.println("账本读写失败，" + error.getMessage());
            }
            return;
        }
        test("记账 1 · 封装与校验", () -> {
            var book = new LedgerAnswer();
            expect(true, book.add(PAY));
            expect(false, book.add(PAY));
            expect(false, book.add(new Entry(9, "餐饮", "卡", Kind.EXPENSE, 0, DAY, "无效")));
            expect(false, book.add(new Entry(8, "餐饮", "卡", Kind.EXPENSE, -5, DAY, "无效")));
            expect(List.of(PAY), book.entries);
        });
        test("记账 2 · 列表更新", () -> {
            var book = new LedgerAnswer();
            book.entries.addAll(List.of(PAY, BUS));
            expect(false, book.update(FOOD));
            expect(false, book.update(new Entry(1, "工资", "卡", Kind.INCOME, 0, DAY, "")));
            expect(List.of(PAY, BUS), book.entries);
            Entry fixed = new Entry(1, "工资", "卡", Kind.INCOME, 80000, DAY, "已核实");
            expect(true, book.update(fixed));
            expect(List.of(fixed, BUS), book.entries);
            expect(true, book.remove(2));
            expect(false, book.remove(2));
            expect(List.of(fixed), book.entries);
        });
        test("记账 3 · LocalDate 与条件组合", () -> {
            var book = new LedgerAnswer();
            book.entries.addAll(List.of(PAY, BUS, FOOD));
            expect(List.of(PAY, BUS, FOOD), book.search(null, null, null));
            expect(List.of(PAY, BUS), book.search(DAY, DAY.plusDays(1), null));
            expect(List.of(BUS, FOOD), book.search(null, null, Kind.EXPENSE));
            expect(List.of(BUS), book.search(DAY, DAY.plusDays(1), Kind.EXPENSE));
            expect(List.of(), book.search(DAY.plusDays(2), null, Kind.INCOME));
        });
        test("记账 4 · 汇总与文件读写", () -> {
            var book = new LedgerAnswer();
            expect(0L, book.balance());
            book.entries.add(FOOD);
            expect(-2650L, book.balance());
            book.entries.addAll(List.of(PAY, BUS));
            expect(87150L, book.balance());
        });
        test("记账 5 · 综合文件往返", () -> {
            Path file = Files.createTempFile("ledger-", ".tsv");
            try {
                var book = new LedgerAnswer();
                book.entries.addAll(List.of(PAY, BUS, FOOD));
                book.save(file);
                book.save(file);
                expect(3, Files.readAllLines(file).size());
                expect("1\t工资\t卡\tINCOME\t90000\t2026-12-01\t兼职", Files.readAllLines(file).get(0));
                LedgerAnswer restored = load(file);
                expect(87150L, restored.balance());
                expect(List.of(BUS, FOOD), restored.search(null, null, Kind.EXPENSE));
                var noNote = new Entry(2, "交通", "卡", Kind.EXPENSE, 300, DAY, "");
                expect(true, restored.update(noNote));
                restored.save(file);
                expect(List.of(PAY, noNote, FOOD), load(file).entries);
                expect(BUS, book.entries.get(1));
            } finally {
                Files.deleteIfExists(file);
            }
        });
    }
}
