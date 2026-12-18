# AI 使用紀錄｜校園教室借用系統

> 只記錄真實發生的使用。下表第 1～4 列是本人使用 Claude Code（Claude Opus 5.5）建立初版的過程；之後的 G1 審查、變更單等階段請依實際情況續填，沒用 AI 的階段寫「未使用 AI」和人工驗證方式。

| 時機／階段 | 對應 | 來源與目的 | 需求或 Prompt 摘要 | 採納／拒絕及理由 | 人工驗證與最小修正 |
|---|---|---|---|---|---|
| 專題啟動／確認語法 | spec 第 0 節約定 1 | 本人使用 AI（Claude Code），盤點可用語法 | 「以校園教室借用系統為主題，在 115_1_Java 中確認可用語法後，用 IntelliJ IDEA 建立系統，做到目前能做的為止。」AI 搜尋第 1–10 週（115_09_18～115_12_11）所有 `.java` 用到的語法 | 採納盤點結果：可用類別、`private`/`final`、建構子、`extends`/`super`、抽象類別、介面、`@Override`、`ArrayList`、for／for-each、if、`static final`、過載、`null`。決定**不用** `Scanner`、`while`、try/catch、`String.format`、enum、`HashMap`、lambda、`startsWith`（課程範例都沒出現） | AI 原本在 AC-2.1 用了 `startsWith`，對照盤點結果後改成 `equals` 比對完整訊息。待組員逐檔再確認一次 |
| 專題啟動／spec | spec v1.0 | 本人使用 AI（Claude Code），起草規格 | 同上一列的需求；AI 參照範例 `spec_精簡版.md` 的格式，寫出 3 個故事、12 條 AC、規則 R1～R8、輸入契約與不做的事 | 部分採納，待全組討論：AC 數量 12 條比要求的 9–10 條多，保留是因為「相鄰時段不衝突」「使用日當天不能取消」是最容易寫錯的邊界。負責人欄位先寫「組員 A／B／C」，要換成真實姓名 | 尚未經 G1 他組審查。全組要逐條確認：兩個人照這條 AC 各寫程式，結果會一樣嗎？ |
| 實作／US-1～US-3 | AC-1.1～3.3 | 本人使用 AI（Claude Code），產生程式 | 依 spec v1.0 產生 `Classroom`（抽象）及三個子類別、`Applicant` 介面及 `Student`/`Staff`、`Booking`、`BookingResult`、`BookingSystem`、`AcceptanceCheck`、`DemoScenario`。**注意：這次是一次產生三個故事，沒有照約定 3「一次一個故事」** | 採納，但要補做：每位負責人必須能逐行解釋自己故事的程式（US-1 `book`、US-2 `cancel`、US-3 三個 `bookingLines` 過載） | 用 JDK 編譯（`javac -encoding UTF-8 -d out src/*.java`），`AcceptanceCheck` 結果為 `通過 12 / 12 條`；`DemoScenario` 輸出的每種訊息都和 spec 第 4 節格式相同 |
| 實作／驗證 AC 有效 | AC-1.2、AC-2.4 | 本人使用 AI（Claude Code），故意改錯，確認 AC 抓得到 | 在副本（不是正式 src）做兩次故意的錯誤：①把時段重疊判斷改成相鄰也算衝突（`<` 改 `<=`）；②把「使用日當天不能取消」改成當天可以取消（`>=` 改 `>`） | — | ①只有 `FAIL AC-1.2`（11/12）；②只有 `FAIL AC-2.4`（11/12）。兩個邊界錯誤都被對應的 AC 抓到；正式 src 沒有修改，仍是 12/12 |
| 實作／US-3 重寫 | AC-3.1～3.3 | 謝智璿（US-3 查詢負責人）重寫，過程中有使用 AI；導入時使用 Claude Code | 先對照規格與原本程式，理解方法過載與「依起始節次掃描就能依節次排好」的原理（當時為 1～10 節）。借助 AI 檢視寫法與註解是否太像 AI 生成，再由本人實際重寫 `bookingLines(Applicant)`、`bookingLines(String, int)` 與三個 `printBookings`，並逐行檢查，確保每段邏輯都能自己解釋。完成後請 Claude Code 把這段換進 `BookingSystem.java` | 採納組員版本。重寫版沒有附上不帶參數的 `bookingLines()`，但它的 `printBookings()` 會呼叫它，所以保留原本的版本；原本三個 `printBookings` 共用的 `printLines` 已經沒有人呼叫，一併移除 | 改前先保存 `DemoScenario` 的輸出。換入後編譯沒有警告，`AcceptanceCheck` 結果 `通過 12 / 12 條`；`DemoScenario` 的 28 行輸出和改前逐行相同，包括 AC-3.3 的三種「沒有預約」訊息 |
| 實作／US-3 重寫第二版 | AC-3.1～3.3 | 謝智璿（US-3 查詢負責人）重寫，過程中有使用 AI；導入時使用 Claude Code | 整理 US-3 查詢區塊時，本人先對照規格釐清三個 `bookingLines` 的過載差異，以及 `bookingLines(String, int)` 透過依序掃描節次而免排序的原理（當時為第 1～10 節，v1.2 起為第 1～14 節）。過程中借助 AI：①檢視原本註解是否過於制式／像 AI 生成；②討論「保留 `printLines` 共用」與「各自印出」兩種寫法的取捨；③輔助整理上台逐行講解的重點。最終由本人確認 `BookingSystem.java` 的實際版本並逐行讀懂。提供完整區塊：`bookingLines()`、`bookingLines(Applicant)`、`bookingLines(String, int)`、三個 `printBookings` 與 `printLines`，請 Claude Code 換進 `BookingSystem.java` | 採納第二版。和第一版不同的地方：①附上了不帶參數的 `bookingLines()`；②討論取捨後，三個 `printBookings` 改回共用 `printLines`，「沒有資料就印提示、否則逐行印出」只寫一次，要改輸出方式時只改一處 | 換入前保存 v1.2 的 `DemoScenario` 輸出。換入後編譯沒有警告，`AcceptanceCheck` 結果 `通過 12 / 12 條`；`DemoScenario` 的查詢結果與三種「沒有預約」提示訊息，和換入前逐行相同。註解修正：`bookingLines(String, int)` 的註解原寫「掃到第 10 節」，但 v1.2 起 `LAST_PERIOD` 是 14（程式用常數，行為正確，只有註解過時），已由 Claude Code 改為「掃到第 14 節（LAST_PERIOD）」，只改註解、不動程式 |
| 變更／spec v1.2 | 規則說明、輸入契約、AC-3.1 | 本人使用 AI（Claude Code），修改節次範圍 | 「將原專案裡的節次改成 1–14」 | 採納，並照 SDD 順序：先改 spec（第 2 節、第 4 節輸入契約、版本紀錄），再改 AC，最後改程式。AI 起草時在 spec 寫了「日間部第 1～10 節、夜間第 11～14 節」，這是 AI 自己推測的學校節次，沒有查證，已刪除，只保留「第 1～14 節」 | 先只改 AC-3.1（陳老師的預約改為第 13-14 節），舊程式跑出 `FAIL AC-3.1`（11/12），證明這條 AC 抓得到「時段表只掃到第 10 節」。再把 `LAST_PERIOD` 改成 14，重跑 `通過 12 / 12 條`，`DemoScenario` 輸出不變 |

## 反思（每人 3–5 句，待填）

- 許畯喬：AI還是太強大了，很多東西只要動動手指下下指令轉瞬之間即可完成，願意付錢的話甚至能做的更多，但有時候AI可能不會照規矩辦事，像是明知道不能一次做完全部，卻又還是先全做完了才來參考使用者意見，但有時候如果AI不先協助使用者看清全貌的話，使用者可能也不會想到這麼多。

- 楊以撒：負責 US-2 取消預約後，我發現最容易出錯的不是取消本身，而是邊界條件，例如「使用日當天能不能取消」只差一個 >= 和 >，故意改錯時就只有 AC-2.4 抓得到。因為規格先寫清楚取消時要依「查無預約 → 不是本人 → 已到使用日」的順序檢查，AI 產生的 cancel 才有標準可以對照，而不是看起來對就接受。我也理解了為什麼取消後編號不能重複使用：nextNumber 只增不減，才不會讓兩筆預約搞混。這次讓我體會到，AI 能很快寫出程式，但要靠 AC 和自己逐行讀懂，才能確定它真的符合規格。

- 謝智璿：善用 AI 可以加快建立類別架構與初步實作的速度，但前提是必須把規格與限制講清楚，不能讓它自由發揮。團隊約定 AI 寫的程式負責人要能一一解釋，也讓我更仔細核對每個條件是否符合第 1–10 週教過的語法與規則。當遇到不符合預期的狀況時，讓我知道一一檢查的重要性。這讓我學到，AI 是很好的輔助工具，但不能全靠AI要有自己的判斷。
