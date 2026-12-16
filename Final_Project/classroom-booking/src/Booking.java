// 校園教室借用系統
// 對應規格：R3（時段衝突）、R4（節數加總）、第 4 節「列表一行」格式

// 類別：Booking（一筆預約）
// 意義：「誰、在第幾天、借哪間教室的第幾節到第幾節、幾個人用」合起來就是一筆預約。
// 作用：預約成功時由 BookingSystem 建立；取消時從清單移除。建立後內容不會改變。
public class Booking {
    // id：預約編號，例如 "B1"。由 BookingSystem 依成功順序產生（R7）。
    private final String id;
    // applicant：申請人。型態是 Applicant 介面，學生或教職員都能放進來。
    private final Applicant applicant;
    // classroom：借用的教室。型態是 Classroom，三種教室都能放進來。
    private final Classroom classroom;
    // day：使用日，第幾天。
    private final int day;
    // startPeriod、endPeriod：起訖節次，兩端都包含。例：第 1-2 節 → 1 和 2。
    private final int startPeriod;
    private final int endPeriod;
    // people：使用人數。
    private final int people;

    // 建構子：一次給齊預約的所有資料。
    public Booking(String id, Applicant applicant, Classroom classroom,
                   int day, int startPeriod, int endPeriod, int people) {
        this.id = id;
        this.applicant = applicant;
        this.classroom = classroom;
        this.day = day;
        this.startPeriod = startPeriod;
        this.endPeriod = endPeriod;
        this.people = people;
    }

    public String getId() {
        return id;
    }

    public Applicant getApplicant() {
        return applicant;
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public int getDay() {
        return day;
    }

    public int getStartPeriod() {
        return startPeriod;
    }

    public int getEndPeriod() {
        return endPeriod;
    }

    public int getPeople() {
        return people;
    }

    // getPeriodCount：這筆預約共幾節，起訖都算。例：第 1-2 節 → 2 節；第 6 節 → 1 節。
    public int getPeriodCount() {
        return endPeriod - startPeriod + 1;
    }

    // isOwnedBy：這筆預約是不是這個人的。用編號比對。
    public boolean isOwnedBy(Applicant other) {
        return applicant.getId().equals(other.getId());
    }

    // overlaps：同一間教室、同一天，節次範圍有任何一節重疊就回傳 true（R3）。
    // 兩段範圍「不重疊」只有兩種情況：對方整段在我之前，或整段在我之後；其他都是重疊。
    // 例：本筆第 1-2 節。對方第 2-3 節 → 重疊；第 3-4 節 → 相鄰不重疊。
    public boolean overlaps(String roomId, int otherDay, int otherStart, int otherEnd) {
        if (!classroom.getId().equals(roomId) || day != otherDay) {
            return false;
        }
        return !(otherEnd < startPeriod || otherStart > endPeriod);
    }

    // getTimeText：把使用時間排成「第3天 第1-2節」；只有一節時寫「第3天 第6節」。
    public String getTimeText() {
        return "第" + day + "天 " + periodText(startPeriod, endPeriod);
    }

    // periodText：節次文字。訊息裡另外也要用（拒絕訊息），所以寫成 static 讓 BookingSystem 共用。
    public static String periodText(int start, int end) {
        if (start == end) {
            return "第" + start + "節";
        }
        return "第" + start + "-" + end + "節";
    }

    // toLine：排成規格第 4 節的列表一行。
    // 例：「B1｜A101 一般教室｜第3天 第1-2節｜王小明（學生）｜30 人」
    public String toLine() {
        return id + "｜" + classroom.getLabel() + "｜" + getTimeText() + "｜"
                + applicant.getName() + "（" + applicant.getTypeName() + "）｜" + people + " 人";
    }
}
