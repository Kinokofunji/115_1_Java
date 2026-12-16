# 第五週 AI 使用紀錄

另存 AI_USAGE.md。每欄簡短填寫，不貼完整對話。使用真實服務、教師示範、模擬建議要據實標示。未使用 AI，第一欄寫「未使用」及原因，其餘可填不適用；本人課堂測試仍填 LAB_REPORT。不要上傳個資、密碼、憑證或未授權程式。

| 欄位 | 本人紀錄 |
|---|---|
| 使用工具／方式 | GitHub Copilot搭配本人執行 MissionLog 程式驗證|
| 目的與提問摘要 | 確認 MissionLog 回放步驟紀錄、指令計數與能源/樣本統計邏輯是否正確 |
| 建議與本人處理 | 採納符合 MissionLog 狀態與回放輸出規範的作法，確認 3 步驟執行（step 1: command=1, energy=14、step 2: command=1, energy=8、step 3: command=2, energy=6）與統計欄位（counts[0..3]=[0, 2, 1, 0]、steps=3, ok=3, rejected=0, ignored=0）皆正確|
| 本人實際驗證 | 實際執行 MissionLog 程式，重測回放結果為 lowest energy=6、final energy=6、samples=5、actionCount=3 -> SUCCESS、battery=30.0，與預期相符|

AI 的正確宣稱不能代替編譯執行。觀看教師展示只能記「教師示範觀察」；本人複驗才可記本人測試。

-------------------------------------------------------------------------
Todo1&2:https://picgocloud.com/m/x8dq0dj4/315d7490-7493-45d2-9b37-f85c012ac4e6.png
Todo3:https://picgocloud.com/m/x8dq0dj4/9d5344ae-ac59-42a1-8b17-ae869f656229.png
Todo5:https://picgocloud.com/m/x8dq0dj4/65b14e15-7185-4d31-bd94-bafc5a3e4127.png
Todo6:https://picgocloud.com/m/x8dq0dj4/fe712b19-61bc-4331-871a-6abc7799548d.png
皆已完成