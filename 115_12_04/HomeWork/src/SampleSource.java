// 介面：SampleSource（可提供樣本數的資料來源）
// 作用：讓 Mission 或其他流程可用統一方式讀取目前樣本數。
public interface SampleSource {
    int getSamples();
}

