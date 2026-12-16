// 校園教室借用系統
// 對應規格：R2（一般教室 單次最多 4 節）

// 類別：GeneralClassroom（一般教室，繼承 Classroom）
// 意義：一般上課用的教室，可借來開會、補課或社團活動。
// 作用：只覆寫「種類名稱」與「單次最多節數」，其餘資料與容量檢查沿用 Classroom。
public class GeneralClassroom extends Classroom {
    // 建構子：編號與容量交給父類別 Classroom 保存。
    public GeneralClassroom(String id, int capacity) {
        super(id, capacity);
    }

    // getTypeName：種類名稱固定是「一般教室」。
    @Override
    public String getTypeName() {
        return "一般教室";
    }

    // getMaxPeriods：規格 R2 規定一般教室單次最多借 4 節。
    @Override
    public int getMaxPeriods() {
        return 4;
    }
}
