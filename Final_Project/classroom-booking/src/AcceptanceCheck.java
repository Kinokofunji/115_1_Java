// 校園教室借用系統
// 對應規格：spec.md 的全部驗收條件（AC）。每個 acXX 方法對應一條 AC。

import java.util.ArrayList;

// 類別：AcceptanceCheck（驗收檢查程式）
// 意義：把 spec.md 的每一條 AC 寫成一段檢查，執行後逐條印出 PASS 或 FAIL，最後印出通過幾條。
// 作用：程式改過之後（不論是人改還是 AI 改），重新執行這支程式，看全部 AC 是否仍然 PASS。
//       只用 if 與 boolean 判斷；每條 AC 的「預期」寫成一個 true／false 條件。
// 注意：每條 AC 都建立一個全新的 BookingSystem，彼此互不影響。
public class AcceptanceCheck {
    // passed、total：目前通過幾條、總共檢查幾條。
    private static int passed = 0;
    private static int total = 0;

    // main：依規格順序執行每一條 AC，最後印出總結。
    public static void main(String[] args) {
        System.out.println("=== 校園教室借用系統 驗收檢查（spec v1.4）===");
        ac11();
        ac12();
        ac13();
        ac14();
        ac15();
        ac16();
        ac21();
        ac22();
        ac23();
        ac24();
        ac31();
        ac32();
        ac33();
        System.out.println("=== 通過 " + passed + " / " + total + " 條 ===");
    }

    // check：condition 為 true 印 PASS，否則印 FAIL。
    private static void check(String acId, String description, boolean condition) {
        total++;
        if (condition) {
            passed++;
            System.out.println("PASS " + acId + " " + description);
        } else {
            System.out.println("FAIL " + acId + " " + description);
        }
    }

    // newSystem：建立驗收用的四間教室（spec 第 3 節），每條 AC 都從同樣的初始狀態開始。
    private static BookingSystem newSystem() {
        BookingSystem system = new BookingSystem();
        system.addClassroom(new GeneralClassroom("A101", 60));
        system.addClassroom(new GeneralClassroom("A102", 40));
        system.addClassroom(new ComputerLab("C201", 40));
        system.addClassroom(new LectureHall("H301", 200));
        return system;
    }

    // 驗收用人員。每次呼叫都建立新物件；系統用編號判斷是不是同一個人。
    private static Student wang() {
        return new Student("S001", "王小明");
    }

    private static Student lee() {
        return new Student("S002", "李小華");
    }

    private static Staff chen() {
        return new Staff("T001", "陳老師");
    }

    // AC-1.1：沒有預約時，王小明預約 A101 第 3 天 第 1-2 節 30 人 → 成功，編號 B1。
    private static void ac11() {
        BookingSystem system = newSystem();
        BookingResult result = system.book(wang(), "A101", 3, 1, 2, 30);
        check("AC-1.1", "預約成功並配發編號B1",
                result.isSuccess()
                        && result.getMessage().equals("成功：B1 王小明 預約 A101 一般教室 第3天 第1-2節")
                        && system.getBookingCount() == 1);
    }

    // AC-1.2：A101 第 3 天 第 1-2 節已被借 → 第 2-3 節重疊被拒絕、筆數不變；第 3-4 節相鄰可以借。
    private static void ac12() {
        BookingSystem system = newSystem();
        system.book(wang(), "A101", 3, 1, 2, 30);
        BookingResult overlap = system.book(lee(), "A101", 3, 2, 3, 20);
        boolean overlapOk = !overlap.isSuccess()
                && overlap.getMessage().equals("拒絕：A101 第3天 第2-3節 時段已被預約")
                && system.getBookingCount() == 1;
        BookingResult adjacent = system.book(lee(), "A101", 3, 3, 4, 20);
        check("AC-1.2", "時段重疊被拒絕，相鄰時段可以預約",
                overlapOk && adjacent.isSuccess() && system.getBookingCount() == 2);
    }

    // AC-1.3：電腦教室單次最多 3 節 → 預約 4 節被拒絕。
    private static void ac13() {
        BookingSystem system = newSystem();
        BookingResult result = system.book(wang(), "C201", 3, 1, 4, 20);
        check("AC-1.3", "電腦教室單次超過3節被拒絕",
                !result.isSuccess()
                        && result.getMessage().equals("拒絕：電腦教室 單次最多 3 節")
                        && system.getBookingCount() == 0);
    }

    // AC-1.4：C201 容量 40 → 50 人被拒絕。
    private static void ac14() {
        BookingSystem system = newSystem();
        BookingResult result = system.book(wang(), "C201", 3, 1, 2, 50);
        check("AC-1.4", "人數超過容量被拒絕",
                !result.isSuccess()
                        && result.getMessage().equals("拒絕：C201 容量 40 人，不足 50 人")
                        && system.getBookingCount() == 0);
    }

    // AC-1.5：學生每天上限 4 節，而且每人分開算。
    // 王小明第 5 天已借 4 節，再借 1 節被拒絕、筆數不變；李小華借同一時段成功。
    private static void ac15() {
        BookingSystem system = newSystem();
        system.book(wang(), "A101", 5, 1, 4, 30);
        BookingResult wangResult = system.book(wang(), "A102", 5, 6, 6, 10);
        boolean wangOk = !wangResult.isSuccess()
                && wangResult.getMessage().equals("拒絕：王小明 第5天 已預約 4 節，學生每天上限 4 節")
                && system.getBookingCount() == 1;
        BookingResult leeResult = system.book(lee(), "A102", 5, 6, 6, 10);
        check("AC-1.5", "學生每天上限4節，每人分開算",
                wangOk && leeResult.isSuccess() && system.getBookingCount() == 2);
    }

    // AC-2.1：第 2 天取消第 3 天的 B1 → 成功；時段釋出，李小華可以借，編號 B2（不重複使用 B1）。
    private static void ac21() {
        BookingSystem system = newSystem();
        system.book(wang(), "A101", 3, 1, 2, 30);
        BookingResult result = system.cancel(wang(), "B1", 2);
        BookingResult again = system.book(lee(), "A101", 3, 1, 2, 20);
        check("AC-2.1", "取消成功後時段可以再借，新編號B2",
                result.isSuccess()
                        && result.getMessage().equals("成功：已取消 B1 A101 第3天 第1-2節")
                        && again.isSuccess()
                        && again.getMessage().equals("成功：B2 李小華 預約 A101 一般教室 第3天 第1-2節"));
    }

    // AC-2.2：沒有 B9 → 拒絕。
    private static void ac22() {
        BookingSystem system = newSystem();
        BookingResult result = system.cancel(wang(), "B9", 1);
        check("AC-2.2", "取消不存在的預約被拒絕",
                !result.isSuccess() && result.getMessage().equals("拒絕：查無預約 B9"));
    }

    // AC-2.3：李小華取消王小明的 B1 → 拒絕，B1 仍在。
    private static void ac23() {
        BookingSystem system = newSystem();
        system.book(wang(), "A101", 3, 1, 2, 30);
        BookingResult result = system.cancel(lee(), "B1", 2);
        check("AC-2.3", "不能取消別人的預約",
                !result.isSuccess()
                        && result.getMessage().equals("拒絕：B1 不是 李小華 的預約")
                        && system.hasBooking("B1"));
    }

    // AC-2.4：使用日當天（第 3 天）取消 → 拒絕，B1 仍在。
    private static void ac24() {
        BookingSystem system = newSystem();
        system.book(wang(), "A101", 3, 1, 2, 30);
        BookingResult result = system.cancel(wang(), "B1", 3);
        check("AC-2.4", "使用日當天不能取消",
                !result.isSuccess()
                        && result.getMessage().equals("拒絕：B1 已到使用日，不能取消")
                        && system.hasBooking("B1"));
    }

    // AC-3.1：陳老師先借第 13-14 節、王小明後借第 1-2 節 → 時段表依節次先後：第 1-2 節在前。
    // 用最後兩節（v1.2 起一天有 14 節），確認時段表會掃到最後一節。
    private static void ac31() {
        BookingSystem system = newSystem();
        system.book(chen(), "A101", 3, 13, 14, 40);
        system.book(wang(), "A101", 3, 1, 2, 30);
        ArrayList<String> lines = system.bookingLines("A101", 3);
        check("AC-3.1", "教室時段表依節次先後排列",
                lines.size() == 2
                        && lines.get(0).equals("B2｜A101 一般教室｜第3天 第1-2節｜王小明（學生）｜30 人")
                        && lines.get(1).equals("B1｜A101 一般教室｜第3天 第13-14節｜陳老師（教職員）｜40 人"));
    }

    // AC-3.2：王小明 2 筆、陳老師 1 筆 → 查詢王小明只列他的 2 筆，依預約先後。
    private static void ac32() {
        BookingSystem system = newSystem();
        system.book(wang(), "A101", 3, 1, 2, 30);
        system.book(chen(), "C201", 3, 1, 3, 35);
        system.book(wang(), "A102", 4, 7, 8, 15);
        ArrayList<String> lines = system.bookingLines(wang());
        check("AC-3.2", "查詢某人只列出自己的2筆",
                lines.size() == 2
                        && lines.get(0).equals("B1｜A101 一般教室｜第3天 第1-2節｜王小明（學生）｜30 人")
                        && lines.get(1).equals("B3｜A102 一般教室｜第4天 第7-8節｜王小明（學生）｜15 人"));
    }

    // AC-3.3：沒有任何預約 → 三種查詢都是空清單（print 版本會印規格的「沒有預約」訊息，見 DemoScenario）。
    private static void ac33() {
        BookingSystem system = newSystem();
        check("AC-3.3", "沒有預約時三種查詢都是空的",
                system.bookingLines("A101", 3).isEmpty()
                        && system.bookingLines(wang()).isEmpty()
                        && system.bookingLines().isEmpty());
    }

    // AC-1.6：教職員每天上限 8 節（和 AC-1.5 學生的 4 節對照）。
    // 陳老師第 5 天已借 4 節，再借 4 節（共 8 節）成功；再借第 9 節被拒絕、筆數不變。
    private static void ac16() {
        BookingSystem system = newSystem();
        system.book(chen(), "H301", 5, 1, 4, 100);
        BookingResult eighth = system.book(chen(), "A102", 5, 6, 9, 30);
        BookingResult ninth = system.book(chen(), "A102", 5, 10, 10, 30);
        check("AC-1.6", "教職員每天上限8節：剛好8節成功、第9節拒絕",
                eighth.isSuccess()
                        && !ninth.isSuccess()
                        && ninth.getMessage().equals("拒絕：陳老師 第5天 已預約 8 節，教職員每天上限 8 節")
                        && system.getBookingCount() == 2);
    }
}
