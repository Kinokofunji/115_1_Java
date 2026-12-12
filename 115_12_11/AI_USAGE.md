# 第 10 週 AI 使用與驗證紀錄

記錄本人實際操作。來源可填「教師模擬 AI」、「本人使用 AI」或「未使用真實 AI」。人工完成版先保存。

**規格（D1，先寫再看 AI）**：共用報表 `print(String, SampleSource)` 一律只印一行「<標籤> 樣本數=<數量>」，先讀數量再轉交 `print(String, int)`。車輛詳報 `print(String, Rover)` 印「<標籤> 樣本數=<數量> 能源=<能源>」。用哪一種格式由呼叫端引數的宣告型態在編譯時決定。報表只讀取，不改車輛狀態。
**預測**：同一台重型車（20/0 跑 `{1,1,2}`）以 `Rover` 參考呼叫印「重型探測車 樣本數=6 能源=8」，以 `SampleSource` 參考呼叫印「重型探測車 樣本數=6」。

| 來源與目的 | 需求或 Prompt 摘要 | 採納／拒絕及理由 | 人工驗證與最小修正 |
|---|---|---|---|
| 本人使用 AI（Claude Code），依投影片完成 TODO 1–4 | 「閱讀講義投影片與 AI 使用紀錄範本，完成所有 TODO，並完成 AI 使用紀錄」。AI 新增 `print(String, Rover)` 詳報、`print(String, int)`，共用版改為轉交 int 版；`SampleReportDemo` 改用 `SampleSource` 參考；`SampleOverloadDemo` 寫六個呼叫。 | 採納。Rover 版沒有呼叫 `print(label, rover)`（避免自我遞迴）；共用版只轉交 int 版，格式字串只在詳報與 int 版兩處。 | 只完成 TODO 1 時重跑舊入口，第一行變成「重型探測車 樣本數=6 能源=8」（新簽名搶走舊呼叫）。完成 TODO 2–3 後舊入口恢復 6／4／0；新入口六行和講義 C 相同；`CompareMissions` 6/5/3、8/6/2；`HeavyRoverTry` 全部「相符」。抓錯案例：副本把樣本盒改成 `SampleTray(9)`，第三行跟著變 9，確認沒有寫死，正式 src 維持 4。 |
| 教師模擬 AI（`ai/SampleReport.java`），檢查共用報表轉交 | 共用報表加了 `if (source instanceof Rover) { print(label, (Rover) source); return; }`，以實際物件再轉交詳報。 | 拒絕這段轉交。呼叫端以 `SampleSource` 參考選到共用簽名，方法本體又把它轉型成 `Rover` 轉交詳報，呼叫端刻意傳介面參考也拿不到共用一行，和規格不符。 | 在獨立 ai-check 副本（不在正式 src）編譯成功。`SampleOverloadDemo` 第二行錯成「重型探測車 樣本數=6 能源=8」，其他五行正確；舊入口 `SampleReportDemo` 第一行也多出能源。最小修正：只刪掉整個 `if`（含 `return`），保留 `print(label, source.getSamples())`。用同一入口重跑：第二行恢復「重型探測車 樣本數=6」，六行回到講義 C，舊入口恢復 6／4／0。 |
| 本人使用 AI（Claude Code），完成課後作業快速查詢 | 新增單參數 `print(SampleSource)`，固定標籤「快速查詢」並轉交共用報表；寫 `QuickSampleDemo` 以 `Rover` 參考與空樣本盒各呼叫一次；撰寫 `LAB_REPORT.md`。 | 採納。單參數版只做一件事：補標籤後轉交 `print(String, SampleSource)`，沒有新的輸出格式。 | 輸出「快速查詢 樣本數=6」「快速查詢 樣本數=0」，以 Rover 參考呼叫也沒有能源，符合預期；回歸 `SampleReportDemo`（3 行）、`SampleOverloadDemo`（6 行）、`CompareMissions`（6/5/3、8/6/2）皆與課堂一致。 |

驗證環境：IntelliJ IDEA 內建 JBR（OpenJDK 25），`javac -encoding UTF-8`。
