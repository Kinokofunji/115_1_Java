// 校園教室借用系統
// 對應規格：R4（學生每天最多預約 4 節）；AC-1.5

// 類別：Student（學生，實作 Applicant 介面）
// 意義：來借教室的學生。
// 作用：保存編號與姓名，並告訴 BookingSystem「學生每天最多預約 4 節」。
public class Student implements Applicant {
    // id：編號，例如 "S001"。
    private final String id;
    // name：姓名。
    private final String name;

    // 建構子：記下編號與姓名。
    public Student(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // getId：回傳編號。
    @Override
    public String getId() {
        return id;
    }

    // getName：回傳姓名。
    @Override
    public String getName() {
        return name;
    }

    // getTypeName：身分名稱固定是「學生」。
    @Override
    public String getTypeName() {
        return "學生";
    }

    // getDailyPeriodLimit：規格 R4 規定學生每天最多預約 4 節。
    @Override
    public int getDailyPeriodLimit() {
        return 4;
    }
}
