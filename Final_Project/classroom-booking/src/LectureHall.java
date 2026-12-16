// 校園教室借用系統
// 對應規格：R2（演講廳 單次最多 8 節）

// 類別：LectureHall（演講廳，繼承 Classroom）
// 意義：大型演講或活動用的場地，活動常需要一整天，所以單次可借較多節。
// 作用：只覆寫「種類名稱」與「單次最多節數」，其餘資料與容量檢查沿用 Classroom。
public class LectureHall extends Classroom {
    // 建構子：編號與容量交給父類別 Classroom 保存。
    public LectureHall(String id, int capacity) {
        super(id, capacity);
    }

    // getTypeName：種類名稱固定是「演講廳」。
    @Override
    public String getTypeName() {
        return "演講廳";
    }

    // getMaxPeriods：規格 R2 規定演講廳單次最多借 8 節。
    @Override
    public int getMaxPeriods() {
        return 8;
    }
}
