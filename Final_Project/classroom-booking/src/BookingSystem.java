// 校園教室借用系統
// 對應規格：US-1 預約（AC-1.1～1.5）、US-2 取消（AC-2.1～2.4）、US-3 查詢（AC-3.1～3.3）

import java.util.ArrayList;

// 類別：BookingSystem（教室預約櫃台）
// 意義：整個系統的櫃台，管理「有哪些教室」與「目前有哪些預約」。
// 作用：提供預約、取消、查詢三個功能，並負責檢查規格裡的每一條規則。
//       它只透過 Classroom 與 Applicant 這兩個型態工作，新增教室種類或申請人身分時，這個類別不必修改。
public class BookingSystem {
    // FIRST_PERIOD、LAST_PERIOD：一天的節次範圍（第 1～10 節），查詢時段表時用。
    public static final int FIRST_PERIOD = 1;
    public static final int LAST_PERIOD = 10;

    // classrooms：所有登記的教室。三種教室都放在同一個 ArrayList<Classroom> 裡。
    private final ArrayList<Classroom> classrooms = new ArrayList<>();
    // bookings：目前有效的預約，依預約成功的先後排列。取消成功後會從這裡移除。
    private final ArrayList<Booking> bookings = new ArrayList<>();
    // nextNumber：下一筆預約的編號數字。只增不減，所以取消後編號不會重複使用（R7）。
    private int nextNumber = 1;

    // addClassroom：登記一間教室。new GeneralClassroom、new ComputerLab、new LectureHall 都能傳進來。
    public void addClassroom(Classroom classroom) {
        classrooms.add(classroom);
    }

    // findClassroom：用編號找教室；找不到回傳 null。
    private Classroom findClassroom(String roomId) {
        for (Classroom classroom : classrooms) {
            if (classroom.getId().equals(roomId)) {
                return classroom;
            }
        }
        return null;
    }

    // indexOfBooking：用預約編號找它在 bookings 的位置；找不到回傳 -1。
    private int indexOfBooking(String bookingId) {
        for (int i = 0; i < bookings.size(); i++) {
            if (bookings.get(i).getId().equals(bookingId)) {
                return i;
            }
        }
        return -1;
    }

    // getBookingCount：目前有效預約的筆數。驗收用它確認「被拒絕時資料沒有改變」。
    public int getBookingCount() {
        return bookings.size();
    }

    // hasBooking：這個預約編號目前是否還有效。驗收用它確認取消被拒絕時預約仍在。
    public boolean hasBooking(String bookingId) {
        return indexOfBooking(bookingId) != -1;
    }

    // periodsOnDay：某人在某天已預約的節數加總（R4）。
    public int periodsOnDay(Applicant applicant, int day) {
        int total = 0;
        for (Booking booking : bookings) {
            if (booking.isOwnedBy(applicant) && booking.getDay() == day) {
                total += booking.getPeriodCount();
            }
        }
        return total;
    }

    // book：預約教室。
    // 依 R5 的順序檢查，第一個不通過就拒絕並結束，不改任何資料（R8）：
    //   1. 查無教室            → 「拒絕：查無教室 <編號>」
    //   2. 人數超過容量（R1）   → AC-1.4
    //   3. 超過單次節數（R2）   → AC-1.3，上限由實際教室種類覆寫的 getMaxPeriods() 決定
    //   4. 時段衝突（R3）       → AC-1.2
    //   5. 超過每日上限（R4）   → AC-1.5，上限由實際身分實作的 getDailyPeriodLimit() 決定
    // 全部通過才建立 Booking、配發編號（AC-1.1）。
    public BookingResult book(Applicant applicant, String roomId, int day,
                              int startPeriod, int endPeriod, int people) {
        Classroom classroom = findClassroom(roomId);
        if (classroom == null) {
            return new BookingResult(false, "拒絕：查無教室 " + roomId);
        }
        if (!classroom.canHold(people)) {
            return new BookingResult(false, "拒絕：" + roomId + " 容量 " + classroom.getCapacity()
                    + " 人，不足 " + people + " 人");
        }
        int periodCount = endPeriod - startPeriod + 1;
        if (periodCount > classroom.getMaxPeriods()) {
            return new BookingResult(false, "拒絕：" + classroom.getTypeName() + " 單次最多 "
                    + classroom.getMaxPeriods() + " 節");
        }
        for (Booking booking : bookings) {
            if (booking.overlaps(roomId, day, startPeriod, endPeriod)) {
                return new BookingResult(false, "拒絕：" + roomId + " 第" + day + "天 "
                        + Booking.periodText(startPeriod, endPeriod) + " 時段已被預約");
            }
        }
        int used = periodsOnDay(applicant, day);
        if (used + periodCount > applicant.getDailyPeriodLimit()) {
            return new BookingResult(false, "拒絕：" + applicant.getName() + " 第" + day + "天 已預約 "
                    + used + " 節，" + applicant.getTypeName() + "每天上限 "
                    + applicant.getDailyPeriodLimit() + " 節");
        }

        Booking booking = new Booking("B" + nextNumber, applicant, classroom,
                day, startPeriod, endPeriod, people);
        nextNumber++;
        bookings.add(booking);
        return new BookingResult(true, "成功：" + booking.getId() + " " + applicant.getName() + " 預約 "
                + classroom.getLabel() + " " + booking.getTimeText());
    }

    // cancel：取消預約。today 是辦理取消的那一天。
    // 依 R6 的順序檢查：
    //   1. 查無預約                → AC-2.2
    //   2. 不是本人的預約          → AC-2.3
    //   3. 已到使用日（today >= 使用日）→ AC-2.4
    // 全部通過才移除預約，時段立刻可以再借（AC-2.1）。
    public BookingResult cancel(Applicant applicant, String bookingId, int today) {
        int index = indexOfBooking(bookingId);
        if (index == -1) {
            return new BookingResult(false, "拒絕：查無預約 " + bookingId);
        }
        Booking booking = bookings.get(index);
        if (!booking.isOwnedBy(applicant)) {
            return new BookingResult(false, "拒絕：" + bookingId + " 不是 " + applicant.getName() + " 的預約");
        }
        if (today >= booking.getDay()) {
            return new BookingResult(false, "拒絕：" + bookingId + " 已到使用日，不能取消");
        }
        bookings.remove(index);
        return new BookingResult(true, "成功：已取消 " + bookingId + " "
                + booking.getClassroom().getId() + " " + booking.getTimeText());
    }

    // bookingLines（不帶參數）：全部有效預約，依預約先後，一筆一行。
    public ArrayList<String> bookingLines() {
        ArrayList<String> lines = new ArrayList<>();
        for (Booking booking : bookings) {
            lines.add(booking.toLine());
        }
        return lines;
    }

    // bookingLines（帶 Applicant）：只列這個人的預約，依預約先後（AC-3.2）。
    // 和上一個方法同名、參數不同，這是第 10 週學的「過載」。
    public ArrayList<String> bookingLines(Applicant applicant) {
        ArrayList<String> lines = new ArrayList<>();
        for (Booking booking : bookings) {
            if (booking.isOwnedBy(applicant)) {
                lines.add(booking.toLine());
            }
        }
        return lines;
    }

    // bookingLines（帶教室編號與天數）：某間教室某天的時段表，依節次先後（AC-3.1）。
    // 從第 1 節掃到第 10 節，找「從這一節開始」的預約；同一間教室同一天不會重疊，所以每節最多一筆。
    // 這樣不用排序，就能得到依節次排好的結果。
    public ArrayList<String> bookingLines(String roomId, int day) {
        ArrayList<String> lines = new ArrayList<>();
        for (int period = FIRST_PERIOD; period <= LAST_PERIOD; period++) {
            for (Booking booking : bookings) {
                if (booking.getClassroom().getId().equals(roomId) && booking.getDay() == day
                        && booking.getStartPeriod() == period) {
                    lines.add(booking.toLine());
                }
            }
        }
        return lines;
    }

    // printBookings 三個過載：各自取得對應的清單，清單是空的就印規格規定的「沒有預約」訊息（AC-3.3）。
    public void printBookings() {
        printLines(bookingLines(), "目前沒有任何預約");
    }

    public void printBookings(Applicant applicant) {
        printLines(bookingLines(applicant), applicant.getName() + " 目前沒有預約");
    }

    public void printBookings(String roomId, int day) {
        printLines(bookingLines(roomId, day), roomId + " 第" + day + "天 沒有預約");
    }

    // printLines：三個 printBookings 共用的輸出步驟。
    private void printLines(ArrayList<String> lines, String emptyMessage) {
        if (lines.isEmpty()) {
            System.out.println(emptyMessage);
            return;
        }
        for (String line : lines) {
            System.out.println(line);
        }
    }
}
