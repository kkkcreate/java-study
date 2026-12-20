package projects;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static support.Check.*;

public class LedgerPractice {
    enum Kind { INCOME, EXPENSE }

    record Entry(int id, String category, String account, Kind kind, long cents, LocalDate date, String note) {}

    private static final LocalDate DAY = LocalDate.of(2026, 12, 1);
    private static final Entry PAY = new Entry(1, "工资", "卡", Kind.INCOME, 90000, DAY, "兼职");
    private static final Entry BUS = new Entry(2, "交通", "现金", Kind.EXPENSE, 200, DAY.plusDays(1), "公交");
    private static final Entry FOOD = new Entry(3, "餐饮", "卡", Kind.EXPENSE, 2650, DAY.plusDays(2), "午餐");
    private final List<Entry> entries = new ArrayList<>();

    // 记账 1 · 封装与校验
    // 为账本增加一笔流水。编号不能重复，金额按分存储且必须为正，收入或支出由 kind 表示。
    // 保存成功返回 true，校验失败返回 false，原账本保持不变。
    boolean add(Entry entry) {
        throw todo(); // TODO
    }

    // 记账 2 · 列表更新
    // 按 id 替换同编号的整笔账目，金额不合法时拒绝。按编号删除，找不到时返回 false。
    // 修改不能改变原来的排列位置。
    boolean update(Entry replacement) {
        throw todo(); // TODO
    }

    boolean remove(int id) {
        throw todo(); // TODO
    }

    // 记账 3 · LocalDate 与条件组合
    // 按起止日期和收支类型筛选，日期含首尾。每一项为 null 表示不限制该项，全部为空时返回所有记录。
    // 按原来的录入顺序返回，不修改账本。
    List<Entry> search(LocalDate start, LocalDate end, Kind kind) {
        throw todo(); // TODO
    }

    // 记账 4 · 汇总与文件读写
    // 返回收入减支出的净额，单位为分。没有记录时返回 0。
    // 加练  用 Scanner 做增删改查、按日期或类型筛选和退出。退出时把账目导出到自己指定的 UTF-8 文件。
    // 手动验收  用下面三条样例导出，再读回新账本。核对中文备注、笔数和净额 87150 分。
    long balance() {
        throw todo(); // TODO
    }

    // 记账 5 · 综合文件往返
    // 把当前账本按录入顺序覆盖写入 UTF-8 文件。字段按 Entry 顺序用制表符分隔，无标题。日期用 ISO 格式，收支用枚举名。
    // 字段不含制表符或换行，备注允许为空。load 将合法文件读入新账本，复用 add。测试会检查多次保存、空备注、中文和恢复后的筛选与余额。
    void save(Path target) throws IOException {
        throw todo(); // TODO
    }

    static LedgerPractice load(Path file) throws IOException {
        throw todo(); // TODO
    }

    public static void main(String[] args) {
        test("记账 1 · 封装与校验", () -> {
            var book = new LedgerPractice();
            expect(true, book.add(PAY));
            expect(false, book.add(PAY));
            expect(false, book.add(new Entry(9, "餐饮", "卡", Kind.EXPENSE, 0, DAY, "无效")));
            expect(false, book.add(new Entry(8, "餐饮", "卡", Kind.EXPENSE, -5, DAY, "无效")));
            expect(List.of(PAY), book.entries);
        });
        test("记账 2 · 列表更新", () -> {
            var book = new LedgerPractice();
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
            var book = new LedgerPractice();
            book.entries.addAll(List.of(PAY, BUS, FOOD));
            expect(List.of(PAY, BUS, FOOD), book.search(null, null, null));
            expect(List.of(PAY, BUS), book.search(DAY, DAY.plusDays(1), null));
            expect(List.of(BUS, FOOD), book.search(null, null, Kind.EXPENSE));
            expect(List.of(BUS), book.search(DAY, DAY.plusDays(1), Kind.EXPENSE));
            expect(List.of(), book.search(DAY.plusDays(2), null, Kind.INCOME));
        });
        test("记账 4 · 汇总与文件读写", () -> {
            var book = new LedgerPractice();
            expect(0L, book.balance());
            book.entries.add(FOOD);
            expect(-2650L, book.balance());
            book.entries.addAll(List.of(PAY, BUS));
            expect(87150L, book.balance());
        });
        test("记账 5 · 综合文件往返", () -> {
            Path file = Files.createTempFile("ledger-", ".tsv");
            try {
                var book = new LedgerPractice();
                book.entries.addAll(List.of(PAY, BUS, FOOD));
                book.save(file);
                book.save(file);
                expect(3, Files.readAllLines(file).size());
                expect("1\t工资\t卡\tINCOME\t90000\t2026-12-01\t兼职", Files.readAllLines(file).get(0));
                LedgerPractice restored = load(file);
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
