# 第 10 週作業：樣本快速查詢

## 新增內容

- `SampleReport.print(SampleSource source)`：單參數版本，補上固定標籤「快速查詢」後轉交 `print(String, SampleSource)` 共用報表。
- `QuickSampleDemo`：重型車 `Rover heavy = new HeavyRover(20, 0)` 跑 `{1, 1, 2}` 後查詢一次，再查詢空樣本盒 `new SampleTray(0)` 一次。

編譯與執行（在 `homework/`）：

```
javac -encoding UTF-8 -d out src/*.java
java -cp out QuickSampleDemo
```

## 每次呼叫

| 呼叫 | 引數個數 | 引數宣告型態 | 選到的簽名 | 預期 | 實際 |
|---|---|---|---|---|---|
| `SampleReport.print(heavy)` | 1 | `Rover` | `print(SampleSource)` → `print(String, SampleSource)` → `print(String, int)` | `快速查詢 樣本數=6` | `快速查詢 樣本數=6` |
| `SampleReport.print(empty)` | 1 | `SampleTray` | `print(SampleSource)` → `print(String, SampleSource)` → `print(String, int)` | `快速查詢 樣本數=0` | `快速查詢 樣本數=0` |

## 為何以 Rover 參考呼叫單參數版本時只顯示樣本數？

1. **呼叫行**（`QuickSampleDemo` 的 `SampleReport.print(heavy);`）：只有一個引數，而只有一個引數的 `print` 只有 `print(SampleSource)`。`Rover` 實作 `SampleSource`，所以選它；`print(String, Rover)` 要兩個引數，根本不在候選內。
2. **方法本體**（`SampleReport` 的 `print("快速查詢", source);`）：這裡的 `source` 宣告型態是 `SampleSource`，編譯器在編譯時只看宣告型態，`SampleSource` 放不進 `Rover` 參數，所以只能選 `print(String, SampleSource)` 共用報表，只印樣本數。
3. 過載在編譯時依宣告型態決定，執行時物件「其實是 HeavyRover」不會讓 `static print` 改選詳報。

## 回歸測試

| 入口 | 預期 | 實際 |
|---|---|---|
| `SampleReportDemo` | 3 行共用格式：6／4／0 | 相符 |
| `SampleOverloadDemo` | 6 行：`樣本數=6 能源=8`、`樣本數=6`、4、0、手動 7、手動 0 | 相符 |
| `CompareMissions` | 一般車 6/5/3、重型車 8/6/2 | 相符 |

（以 JDK 25（IntelliJ 內建 JBR）編譯執行。）

## 選做：過載呼叫 vs. 不同方法名稱

- 過載：`SampleReport.print("重型探測車", rover);`
- 不同名稱（假設）：`SampleReport.printVehicle("重型探測車", rover);`

用不同名稱較容易在呼叫處看出是車輛詳報；過載版本要先知道 `rover` 的宣告型態才知道會選到詳報，像 TODO 2 那樣新增簽名後也可能悄悄改變既有呼叫。
