# AI 使用紀錄｜校園教室借用系統

> 只記錄真實發生的使用。下表第 1～4 列是本人使用 Claude Code（Claude Opus 5.5）建立初版的過程；之後的 G1 審查、變更單等階段請依實際情況續填，沒用 AI 的階段寫「未使用 AI」和人工驗證方式。

| 時機／階段 | 對應 | 來源與目的 | 需求或 Prompt 摘要 | 採納／拒絕及理由 | 人工驗證與最小修正 |
|---|---|---|---|---|---|
| 專題啟動／確認語法 | spec 第 0 節約定 1 | 本人使用 AI（Claude Code），盤點可用語法 | 「以校園教室借用系統為主題，在 115_1_Java 中確認可用語法後，用 IntelliJ IDEA 建立系統，做到目前能做的為止。」AI 搜尋第 1–10 週（115_09_18～115_12_11）所有 `.java` 用到的語法 | 採納盤點結果：可用類別、`private`/`final`、建構子、`extends`/`super`、抽象類別、介面、`@Override`、`ArrayList`、for／for-each、if、`static final`、過載、`null`。決定**不用** `Scanner`、`while`、try/catch、`String.format`、enum、`HashMap`、lambda、`startsWith`（課程範例都沒出現） | AI 原本在 AC-2.1 用了 `startsWith`，對照盤點結果後改成 `equals` 比對完整訊息。待組員逐檔再確認一次 |
| 專題啟動／spec | spec v1.0 | 本人使用 AI（Claude Code），起草規格 | 同上一列的需求；AI 參照範例 `spec_精簡版.md` 的格式，寫出 3 個故事、12 條 AC、規則 R1～R8、輸入契約與不做的事 | 部分採納，待全組討論：AC 數量 12 條比要求的 9–10 條多，保留是因為「相鄰時段不衝突」「使用日當天不能取消」是最容易寫錯的邊界。負責人欄位先寫「組員 A／B／C」，要換成真實姓名 | 尚未經 G1 他組審查。全組要逐條確認：兩個人照這條 AC 各寫程式，結果會一樣嗎？ |
| 實作／US-1～US-3 | AC-1.1～3.3 | 本人使用 AI（Claude Code），產生程式 | 依 spec v1.0 產生 `Classroom`（抽象）及三個子類別、`Applicant` 介面及 `Student`/`Staff`、`Booking`、`BookingResult`、`BookingSystem`、`AcceptanceCheck`、`DemoScenario`。**注意：這次是一次產生三個故事，沒有照約定 3「一次一個故事」** | 採納，但要補做：每位負責人必須能逐行解釋自己故事的程式（US-1 `book`、US-2 `cancel`、US-3 三個 `bookingLines` 過載） | 用 JDK 編譯（`javac -encoding UTF-8 -d out src/*.java`），`AcceptanceCheck` 結果為 `通過 12 / 12 條`；`DemoScenario` 輸出的每種訊息都和 spec 第 4 節格式相同 |
| 實作／驗證 AC 有效 | AC-1.2、AC-2.4 | 本人使用 AI（Claude Code），故意改錯，確認 AC 抓得到 | 在副本（不是正式 src）做兩次故意的錯誤：①把時段重疊判斷改成相鄰也算衝突（`<` 改 `<=`）；②把「使用日當天不能取消」改成當天可以取消（`>=` 改 `>`） | — | ①只有 `FAIL AC-1.2`（11/12）；②只有 `FAIL AC-2.4`（11/12）。兩個邊界錯誤都被對應的 AC 抓到；正式 src 沒有修改，仍是 12/12 |

## 反思（每人 3–5 句，待填）

- 組員 A：
- 組員 B：
- 組員 C：
