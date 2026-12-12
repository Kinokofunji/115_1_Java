// 類別：SampleReport（樣本報表）
// 意義：地面站的報表工具，所有方法都叫 print，靠「參數不同」區分（過載）。
// 作用：呼叫時，編譯器依引數的個數與宣告型態，選出要用哪一個 print。
// 本週共有三個過載：共用報表（SampleSource）、車輛詳報（Rover）、手動清點（int）。
public class SampleReport {
    // print（共用報表）：印出一行「<標籤> 樣本數=<數量>」。任何實作 SampleSource 的物件都能傳入。
    public static void print(String label, SampleSource source) {
        // 共用報表只讀取樣本數，適用於車輛及樣本盒；先讀數量，再轉交 int 版印出（格式只寫一次）。
        // 轉交方向是 SampleSource → int；不依實際物件再轉交詳報。
        print(label, source.getSamples());
    }

    // print（車輛詳報）：印出一行「<標籤> 樣本數=<數量> 能源=<能源>」。
    // 只用公開 getter 讀取，不改車輛狀態。
    // 不能在這裡寫 print(label, rover)：rover 宣告為 Rover，會再選到自己而無限遞迴。
    public static void print(String label, Rover rover) {
        System.out.println(label + " 樣本數=" + rover.getSamples() + " 能源=" + rover.getEnergy());
    }

    // print（手動清點）：印出共用格式「<標籤> 樣本數=<數量>」。數量由呼叫端直接提供。
    public static void print(String label, int samples) {
        System.out.println(label + " 樣本數=" + samples);
    }

    // print（快速查詢，作業新增）：只收一個來源，補上固定標籤「快速查詢」後轉交共用報表。
    // 參數宣告為 SampleSource，所以方法本體的轉交一定選到共用版，只印樣本數。
    public static void print(SampleSource source) {
        print("快速查詢", source);
    }
}
