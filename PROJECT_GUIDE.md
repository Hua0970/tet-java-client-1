# 🎯 EyeTribe 眼動追蹤專案完整指南

## 📁 專案結構解析

這個專案分為兩個主要部分：

### 🔧 SDK 核心 (`sdk/` 資料夾)

**功能：** 與眼動儀硬體通訊的底層庫

### 🖥️ JavaFX 應用程式 (`javafx-sample/` 資料夾)

**功能：** 使用者介面和眼動追蹤視覺化

---

## 🏗️ 重要檔案解析

### ⭐ 最重要的核心檔案

#### 1. `sdk/src/main/java/com/theeyetribe/clientsdk/GazeManager.java`

**作用：** 眼動追蹤的主要管理器

```java
// 這是您使用眼動儀的主要入口點
GazeManager.getInstance().activateAsync();  // 啟動眼動追蹤
GazeManager.getInstance().addGazeListener(this);  // 註冊監聽器
```

#### 2. `sdk/src/main/java/com/theeyetribe/clientsdk/data/GazeData.java`

**作用：** 眼動數據結構

```java
// 包含眼動座標、時間戳、品質等資訊
public class GazeData {
    public Point2D rawCoordinates;  // 原始眼動座標
    public Point2D smoothedCoordinates;  // 平滑後座標
    public long timeStamp;  // 時間戳
    // ... 更多屬性
}
```

#### 3. `sdk/src/main/java/com/theeyetribe/clientsdk/IGazeListener.java`

**作用：** 接收眼動數據的介面

```java
public interface IGazeListener {
    void onGazeUpdate(GazeData gazeData);  // 每次眼動更新時被調用
}
```

### 🎮 使用者介面檔案

#### 4. `javafx-sample/src/main/java/com/theeyetribe/javafx/Main.java` (您現在看的)

**作用：** 主程式入口點

- 啟動 JavaFX 視窗
- 連接眼動追蹤系統
- 處理場景切換

#### 5. `javafx-sample/src/main/java/com/theeyetribe/javafx/scenes/`

**重要場景控制器：**

- `SceneMainController.java` - 主畫面
- `SceneCalibrationController.java` - 校準畫面
- `SceneEvaluationController.java` - 測試畫面

### 🔄 通訊檔案

#### 6. `sdk/src/main/java/com/theeyetribe/clientsdk/GazeApiManager.java`

**作用：** 與眼動儀硬體的網路通訊

- 處理 TCP Socket 連接
- 發送校準請求
- 接收眼動資料

---

## 🚀 連接真實眼動儀的步驟

### 第一步：確認眼動儀已連接

```bash
# 確認 EyeTribe Server 正在運行
# 預設連接：127.0.0.1:6555
```

### 第二步：修改連接設定 (如果需要)

在 `GazeApiManager.java` 中：

```java
static String DEFAULT_SERVER_HOST = "127.0.0.1";  // 眼動儀IP
static int DEFAULT_SERVER_PORT = 6555;             // 眼動儀端口
```

### 第三步：實現您的眼動監聽器

```java
public class MyGazeListener implements IGazeListener {
    @Override
    public void onGazeUpdate(GazeData gazeData) {
        // 處理眼動數據
        if (gazeData.smoothedCoordinates != null) {
            double x = gazeData.smoothedCoordinates.x;
            double y = gazeData.smoothedCoordinates.y;

            System.out.println("眼動座標: (" + x + ", " + y + ")");

            // 在這裡加入您的應用邏輯
            // 例如：移動游標、選擇按鈕等
        }
    }
}
```

### 第四步：啟動眼動追蹤

```java
public class MyApp {
    public static void main(String[] args) {
        // 1. 添加監聽器
        GazeManager.getInstance().addGazeListener(new MyGazeListener());

        // 2. 啟動眼動追蹤
        GazeManager.getInstance().activateAsync();

        // 3. 開始校準 (重要！)
        // 您需要實現校準流程
    }
}
```

---

## 🎯 校準流程 (必須執行)

眼動儀使用前必須校準！參考 `SceneCalibrationController.java`：

```java
// 1. 開始校準
GazeManager.getInstance().calibrationStart(9); // 9點校準

// 2. 顯示校準點
for (Point2D point : calibrationPoints) {
    GazeManager.getInstance().calibrationPointStart(
        (int)point.x, (int)point.y
    );
    Thread.sleep(2000); // 讓使用者凝視2秒
    GazeManager.getInstance().calibrationPointEnd();
}
```

---

## 🛠️ 開發建議

### 如果您要開發自己的應用：

1. **簡單開始** - 先使用我們的 `EyeTrackingDemo.java` (Swing 版本)
2. **學習數據結構** - 理解 `GazeData` 類別
3. **實現監聽器** - 創建自己的 `IGazeListener`
4. **添加校準** - 必須實現校準流程

### 測試流程：

```bash
# 1. 編譯專案
./gradlew build

# 2. 運行 JavaFX 範例
./gradlew :javafx-sample:run

# 3. 或運行我們的 Swing 模擬器
java EyeTrackingDemo
```

---

## 🔧 常見問題

**Q: 眼動儀連不上怎麼辦？**
A: 檢查 EyeTribe Server 是否運行，IP/端口是否正確

**Q: 沒有眼動數據？**
A: 必須先執行校準流程

**Q: 座標不準確？**
A: 重新校準，確保光線充足，眼睛與螢幕距離適當

**Q: 想要自己的 UI？**
A: 只使用 SDK 部分，不使用 JavaFX 範例

---

## 🎉 總結

**核心概念：**

1. `GazeManager` = 眼動追蹤控制中心
2. `IGazeListener` = 接收眼動數據
3. `GazeData` = 眼動座標和品質資訊
4. 校準 = 使用前必須執行

**您現在看的 `Main.java` 就是整個應用程式的啟動點！** 🚀
