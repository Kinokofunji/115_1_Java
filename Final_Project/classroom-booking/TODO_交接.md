# 校園教室借用系統｜交接待辦

> 更新日期：2026-12-17｜依據版本：commit `5e22ae2`（v1.1.1）
> 完成一項就把 `[ ]` 改成 `[x]`，並在後面寫上日期與完成人。

## 目前進度（一句話）

spec、程式、`AcceptanceCheck`、類別圖、`AI_USAGE.md` 都有初版，驗收結果 **通過 12 / 12 條**。但 v1.0 的規格與程式是由 Claude Code 一次產生的，還**沒有經過 G1 他組審查**，組員也還**沒有逐行讀懂自己負責的程式**。

| 故事 | 負責人 | 負責的程式 |
|---|---|---|
| US-1 預約教室（AC-1.1～1.5） | 許畯喬 | `BookingSystem.book`、`Classroom` 與三個子類別、`Applicant`／`Student`／`Staff` |
| US-2 取消預約（AC-2.1～2.4） | 楊以撒 | `BookingSystem.cancel`、`Booking.isOwnedBy` |
| US-3 查詢（AC-3.1～3.3） | 謝智璿 | 三個 `bookingLines` 過載、三個 `printBookings` 過載、`Booking.toLine` |

---

## 一、馬上要做（G1 之前）

### 全組
- [ ] **逐條讀 `spec.md` 第 2～4 節**，每條 AC 問自己：「兩個人照這條各寫程式，結果會一樣嗎？」不一樣就改寫。
- [ ] **決定 AC 數量**：目前 12 條，要求約 9–10 條。討論要保留還是刪減，把決定寫進 `AI_USAGE.md`。
- [ ] **修正版本號不一致**：
  - `spec.md` 標題還寫 `規格 v1.0`，但版本紀錄已到 v1.1.1。
  - `src/AcceptanceCheck.java` 第 18 行印的是 `spec v1.0`。
  - 兩處要和最新版本一致。
- [ ] **把版本紀錄寫具體**：現在 v1.1、v1.1.1 只寫「內容修正」，請改成實際改了什麼（例如「填入負責人姓名」）。
  - 注意：投影片把「v1.1」用在變更單。如果怕混淆，可以把這兩次小修改合併成 v1.0 的修訂說明。
- [ ] **確認規則是否貼近學校實際**：教室編號、一天幾節、借用規定（要不要提前幾天申請、週末能不能借）。改規則一定要照順序：**先改 spec → 再改 AC → 再改程式 → 跑驗收**。

### G1 規格審查（和另一組交換）
- [ ] 3 個故事，每個都有負責人和 3 條以上 AC
- [ ] 每條 AC 的預期都有具體的值或訊息
- [ ] 每個故事至少 1 條被拒絕的情況
- [ ] 有輸入契約、不做的事
- [ ] 規格的故事與 AC 裡**沒有**類別名稱或方法名稱（第 5 節「設計」除外）
- [ ] 他組的意見逐條決定採納或拒絕，理由寫進 `AI_USAGE.md`，修改後在版本紀錄加一列

---

## 二、各負責人（G2 之前）

每人都要做到：**能逐行解釋自己的程式、說得出每條 AC 由哪幾行負責、知道怎麼驗收。**

建議做法：把自己的方法本體刪掉（先備份），只看 `spec.md` 自己重寫，跑 `AcceptanceCheck` 直到全部 PASS。過程中失敗幾次、怎麼修，照實記進 `AI_USAGE.md`。

### 許畯喬（US-1）
- [ ] 讀懂 `book` 的 5 個檢查為什麼要照這個順序（spec 規則 R5）
- [ ] 讀懂 `Booking.overlaps` 為什麼相鄰時段（1-2 與 3-4）不算衝突
- [ ] 說得出「單次最多節數」為什麼放在子類別覆寫，而不是在 `book` 裡用 `if` 判斷教室種類
- [ ] 自己重寫 `book`，通過 AC-1.1～1.5
- [ ] 自己做一次故意改錯：先預測哪條 AC 會失敗，再執行比對

### 楊以撒（US-2）
- [ ] 讀懂 `cancel` 的 3 個檢查順序（規則 R6），以及為什麼是 `today >= 使用日` 才拒絕
- [ ] 說得出為什麼取消後編號不會重複使用（`nextNumber` 只增不減，規則 R7）
- [ ] 自己重寫 `cancel`，通過 AC-2.1～2.4
- [ ] 自己做一次故意改錯並記錄

### 謝智璿（US-3）
- [ ] 讀懂 `bookingLines(String, int)` 為什麼從第 1 節掃到第 10 節，就能不用排序而依節次排好
- [ ] 說得出三個 `bookingLines` 是**過載**：編譯時依引數個數與型態選版本（第 10 週）
- [ ] 自己重寫三個 `bookingLines`，通過 AC-3.1～3.3
- [ ] 負責類別圖：決定繼續用 PlantUML＋SVG（老師範例的格式），或改用 Mermaid（GitHub 和 VS Code 能直接畫圖）

---

## 三、G2 展示前

- [ ] 在正式 `src` 執行 `AcceptanceCheck`，結果全部 PASS
- [ ] 執行 `DemoScenario`，確認輸出符合 spec 第 4 節的格式
- [ ] `AI_USAGE.md`：之後每次用 AI 都補一列；沒用 AI 的階段寫「未使用 AI」和人工驗證方式
- [ ] `AI_USAGE.md`：每人寫 3–5 句反思（目前只有姓名）
- [ ] 每人準備 1 分鐘說明：自己故事的 AC 是什麼、程式在哪、怎麼驗收
- [ ] 對照「程式最低要求」：

| 要求 | 目前在哪裡 | 狀態 |
|---|---|---|
| 5 個以上類別，欄位 `private` | 12 個類別／介面 | 已有 |
| 繼承，至少一個 `@Override` | `Classroom` → 三種教室 | 已有 |
| 抽象類別或介面，2 種以上實作，放進同一個 `ArrayList` | `ArrayList<Classroom>` 放三種教室；`Applicant` 有兩種實作 | 已有 |
| 一組有意義的過載 | `bookingLines`／`printBookings` 各三個 | 已有 |

---

## 四、第 3 次課：變更單

老師會在課堂上發變更單（範例是「新增投影機」）。收到後照這個順序做：

1. [ ] 先改 `spec.md`：加新的故事或 AC，版本紀錄加一列
2. [ ] 在 `AcceptanceCheck` 加對應的 `acXX()` 方法，並在 `main` 呼叫
3. [ ] 改程式。如果是新增教室種類，**只需要新增一個子類別**，`BookingSystem` 不應該要改
4. [ ] 跑全部 AC：舊的仍 PASS、新的也 PASS
5. [ ] 記進 `AI_USAGE.md`，然後 commit

---

## 五、工作約定（交接時務必看）

**怎麼執行**

- IntelliJ IDEA：開啟 `classroom-booking` 資料夾，執行 `src/AcceptanceCheck.java`。若提示沒有 SDK，到 Project Structure 選 JDK 24。
- 命令列（在 `classroom-booking` 資料夾）：

```
javac -encoding UTF-8 -d out src/*.java
java -cp out AcceptanceCheck
java -cp out DemoScenario
```

**規矩**

- 只用第 1–10 週教過的語法。
  - 可以用：類別、`private`／`final`、`extends`／`super`、抽象類別、介面、`@Override`、`ArrayList`、for／for-each、if、`static final`、過載。
  - 不要用：`Scanner`、`while`、try/catch、`String.format`、enum、`HashMap`、lambda、`startsWith`、`instanceof`。
- 先改規格，再改程式；規格沒寫的不做。
- 一次只請 AI 做一個故事，並貼上該故事的 AC 和 spec 第 0 節約定。
- **commit 前一定要跑 `AcceptanceCheck`，全部 PASS 才 commit。**
- 不要提交 `out/`、`.class`、`.idea/workspace.xml`（已寫在 `.gitignore`）。
- 不要在 `classroom-booking` 裡再執行 `git init`。它現在屬於 `115_1_Java` repo，裡面再有 `.git` 就會變成「repo 裡的 repo」，commit 會失敗。

**待全組決定**

- [ ] 投影片建議一組一個獨立的 GitHub repo。目前專題放在個人的 `115_1_Java` repo 裡。如果要開組別 repo，把 `classroom-booking` 整個資料夾複製過去即可（不要連 `115_1_Java` 的 `.git` 一起複製）。
