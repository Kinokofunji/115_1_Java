// 校園教室借用系統
// 對應規格：R4（每日節數上限依身分）；AC-1.5

// 介面：Applicant（申請人）
// 意義：凡是能來借教室的人，都要能回答「你是誰」「你是哪種身分」「你每天最多能借幾節」。
// 作用：BookingSystem 只透過 Applicant 和申請人打交道，不必知道對方是學生還是教職員。
//       學生與教職員沒有共同的資料要繼承，只是「都會回答這幾個問題」，所以用介面。
public interface Applicant {
    // getId：回傳編號，例如學號 "S001"。BookingSystem 用它判斷是不是同一個人。
    String getId();

    // getName：回傳姓名，訊息與列表顯示用。
    String getName();

    // getTypeName：回傳身分名稱，例如「學生」。
    String getTypeName();

    // getDailyPeriodLimit：回傳每天最多能預約幾節。學生 4 節、教職員 8 節。
    int getDailyPeriodLimit();
}
