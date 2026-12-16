// 校園教室借用系統
// 對應規格：R1（容量）、R2（單次最多節數依教室種類）；AC-1.3、AC-1.4

// 類別：Classroom（教室的共同父類別，抽象類別）
// 意義：每間教室都有編號與容量；不同種類的教室「一次最多能借幾節」不同。
// 作用：共同的資料與檢查（容量）寫在這裡一次；節數上限與種類名稱交給子類別覆寫。
//       BookingSystem 只認得 Classroom，不必知道手上是一般教室、電腦教室還是演講廳（多型）。
public abstract class Classroom {
    // id：教室編號，例如 "A101"。建立後不會改變。
    private final String id;
    // capacity：教室最多能坐幾人。
    private final int capacity;

    // 建構子：建立一間教室，記下編號與容量。
    public Classroom(String id, int capacity) {
        this.id = id;
        this.capacity = capacity;
    }

    // getId：回傳教室編號。
    public String getId() {
        return id;
    }

    // getCapacity：回傳教室容量。
    public int getCapacity() {
        return capacity;
    }

    // canHold：人數不超過容量就回傳 true（R1）。例：容量 40，40 人 true、50 人 false。
    public boolean canHold(int people) {
        return people <= capacity;
    }

    // getTypeName：回傳教室種類的中文名稱，例如「電腦教室」。每個子類別回傳自己的名稱。
    public abstract String getTypeName();

    // getMaxPeriods：回傳這種教室單次最多能借幾節（R2）。一般教室 4、電腦教室 3、演講廳 8。
    public abstract int getMaxPeriods();

    // getLabel：顯示用文字，例如「A101 一般教室」。訊息與列表共用這個格式，要改只改這裡。
    public String getLabel() {
        return id + " " + getTypeName();
    }
}
