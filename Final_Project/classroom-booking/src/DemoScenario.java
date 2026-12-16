// 校園教室借用系統
// 對應規格：US-1～US-3 的主控台展示（G2 展示用）

// 類別：DemoScenario（展示入口）
// 意義：模擬系辦櫃台一週內的操作，把每次預約、取消、查詢的訊息印出來。
// 作用：讓人直接看到規格第 4 節的訊息格式；驗收請執行 AcceptanceCheck。
public class DemoScenario {
    // main：建立教室與人員，依序操作並印出結果。
    public static void main(String[] args) {
        BookingSystem system = new BookingSystem();
        system.addClassroom(new GeneralClassroom("A101", 60));
        system.addClassroom(new GeneralClassroom("A102", 40));
        system.addClassroom(new ComputerLab("C201", 40));
        system.addClassroom(new LectureHall("H301", 200));

        Student wang = new Student("S001", "王小明");
        Student lee = new Student("S002", "李小華");
        Staff chen = new Staff("T001", "陳老師");

        System.out.println("=== 查詢（還沒有預約）===");
        system.printBookings();
        system.printBookings("A101", 3);
        system.printBookings(wang);

        System.out.println("=== 預約 ===");
        System.out.println(system.book(chen, "A101", 3, 5, 6, 40).getMessage());
        System.out.println(system.book(wang, "A101", 3, 1, 2, 30).getMessage());
        System.out.println(system.book(lee, "A101", 3, 2, 3, 20).getMessage());
        System.out.println(system.book(lee, "A101", 3, 3, 4, 20).getMessage());
        System.out.println(system.book(chen, "C201", 4, 1, 4, 20).getMessage());
        System.out.println(system.book(chen, "C201", 4, 1, 3, 50).getMessage());
        System.out.println(system.book(chen, "H301", 4, 1, 8, 150).getMessage());
        System.out.println(system.book(wang, "A102", 3, 6, 8, 10).getMessage());
        System.out.println(system.book(wang, "Z999", 3, 1, 1, 10).getMessage());

        System.out.println("=== 取消 ===");
        System.out.println(system.cancel(lee, "B2", 2).getMessage());
        System.out.println(system.cancel(wang, "B2", 3).getMessage());
        System.out.println(system.cancel(lee, "B3", 2).getMessage());
        System.out.println(system.cancel(wang, "B9", 2).getMessage());

        System.out.println("=== 查詢 A101 第3天 ===");
        system.printBookings("A101", 3);
        System.out.println("=== 查詢 王小明 ===");
        system.printBookings(wang);
        System.out.println("=== 查詢 全部 ===");
        system.printBookings();
    }
}
