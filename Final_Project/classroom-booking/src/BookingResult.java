// 校園教室借用系統
// 對應規格：第 4 節「訊息格式」；每條 AC 都用它判斷成功或拒絕

// 類別：BookingResult（一次預約或取消的結果）
// 意義：預約與取消都可能成功或被拒絕，拒絕時要說明原因。
// 作用：把「成功與否」和「要顯示的訊息」包成一個物件回傳，
//       呼叫端（DemoScenario、AcceptanceCheck）可以直接檢查 isSuccess()。
public class BookingResult {
    // success：true 代表成功，false 代表被拒絕。被拒絕時系統資料完全不變（R8）。
    private final boolean success;
    // message：要顯示的一行訊息，例如「拒絕：查無預約 B9」。
    private final String message;

    // 建構子：一次給齊兩項資料。
    public BookingResult(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    // isSuccess：回傳是否成功。
    public boolean isSuccess() {
        return success;
    }

    // getMessage：回傳要顯示的訊息。
    public String getMessage() {
        return message;
    }
}
