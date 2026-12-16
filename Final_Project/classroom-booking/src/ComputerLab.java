// 校園教室借用系統
// 對應規格：R2（電腦教室 單次最多 3 節）

// 類別：ComputerLab（電腦教室，繼承 Classroom）
// 意義：有電腦設備的教室，為了讓更多課程能輪流使用，單次借用時間較短。
// 作用：只覆寫「種類名稱」與「單次最多節數」，其餘資料與容量檢查沿用 Classroom。
public class ComputerLab extends Classroom {
    // 建構子：編號與容量交給父類別 Classroom 保存。
    public ComputerLab(String id, int capacity) {
        super(id, capacity);
    }

    // getTypeName：種類名稱固定是「電腦教室」。
    @Override
    public String getTypeName() {
        return "電腦教室";
    }

    // getMaxPeriods：規格 R2 規定電腦教室單次最多借 3 節。
    @Override
    public int getMaxPeriods() {
        return 3;
    }
}
