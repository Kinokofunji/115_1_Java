// 類別：QuickSampleDemo（快速查詢入口，作業）
// 意義：用單參數的 print 查詢一台車與一個樣本盒的樣本數。
// 作用：確認以 Rover 參考呼叫單參數版本時，仍只印共用格式（沒有能源）。
public class QuickSampleDemo {
    // main：程式進入點。重型車 20/0 跑 {1, 1, 2} 後查詢一次，再查詢一個空樣本盒（零樣本）。
    public static void main(String[] args) {
        Rover heavy = new HeavyRover(20, 0);
        Mission mission = new Mission(heavy);
        mission.run(new int[] {1, 1, 2});

        SampleTray empty = new SampleTray(0);

        SampleReport.print(heavy);  // 1 個引數，宣告型態 Rover → 只有 print(SampleSource) 適用
        SampleReport.print(empty);  // 1 個引數，宣告型態 SampleTray → print(SampleSource)
    }
}
