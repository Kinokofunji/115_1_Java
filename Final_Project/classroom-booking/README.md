# 校園教室借用系統（期末專題｜精簡版 SDD）

系辦人員用來登記教室預約與取消的主控台程式：檢查時段衝突、教室容量、各種教室的單次節數上限、各身分的每日節數上限，並可查詢教室時段表與個人預約。規格見 [spec.md](spec.md)。

## 檔案

| 路徑 | 內容 |
|---|---|
| `spec.md` | 約定、規則、使用者故事與 AC、訊息格式、設計 |
| `src/` | 程式；`AcceptanceCheck` 是驗收程式，`DemoScenario` 是展示入口 |
| `diagrams/` | 類別圖（`.puml` 原始檔與 `.svg`） |
| `AI_USAGE.md` | AI 使用紀錄 |

## 用 IntelliJ IDEA 開啟

1. File → Open，選 `classroom-booking` 資料夾。
2. 若提示沒有 SDK：File → Project Structure → Project → SDK 選已安裝的 JDK（課堂用 24）。
3. 開啟 `src/AcceptanceCheck.java`，按 `main` 左邊的綠色箭頭執行，應看到 `通過 12 / 12 條`。

## 用命令列執行

```
javac -encoding UTF-8 -d out src/*.java
java -cp out AcceptanceCheck
java -cp out DemoScenario
```

`out/` 與 `.class` 不要提交（已寫在 `.gitignore`）。
