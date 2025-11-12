# 🎯 連接真實眼動儀的修改指南

## 📝 您的 Main.java 檔案已經準備好了！

**好消息：** 您當前的 `Main.java` 已經包含了連接眼動儀的核心程式碼，只需要少量修改。

## 🔧 需要的修改

### 1. 增強眼動數據處理 (第 151 行)

**原始程式碼：**

```java
@Override
public void onGazeUpdate(GazeData gazeData) {
    // Update gaze cache as long as program runs
    GazeFrameCache.getInstance().update(gazeData);
}
```

**建議修改為：**

```java
@Override
public void onGazeUpdate(GazeData gazeData) {
    // Update gaze cache as long as program runs
    GazeFrameCache.getInstance().update(gazeData);

    // 🚀 添加您的自定義處理邏輯
    if (gazeData != null && gazeData.smoothedCoordinates != null) {
        double x = gazeData.smoothedCoordinates.x;
        double y = gazeData.smoothedCoordinates.y;

        // 在這裡加入您的應用邏輯
        // 例如：記錄軌跡、觸發事件、移動游標等
        handleGazePosition(x, y);

        // 調試輸出 (可選)
        if (System.currentTimeMillis() % 100 == 0) {  // 每100ms輸出一次
            System.out.println("眼動座標: (" + x + ", " + y + ")");
        }
    }
}

private void handleGazePosition(double x, double y) {
    // 🎯 您的核心邏輯在這裡實現
    // 例如：檢測凝視區域、觸發按鈕點擊等
}
```

### 2. 添加連接狀態檢查

在 `start()` 方法中添加：

```java
@Override
public void start(Stage primaryStage) throws Exception {
    // ...existing code...

    GazeManager.getInstance().addGazeListener(this);

    // 🚀 添加連接狀態檢查
    if (GazeManager.getInstance().activateAsync()) {
        System.out.println("✅ 眼動儀連接成功！");
    } else {
        System.out.println("❌ 眼動儀連接失敗，請檢查：");
        System.out.println("1. EyeTribe Server 是否運行");
        System.out.println("2. 眼動儀硬體是否連接");
        System.out.println("3. IP:端口是否正確 (127.0.0.1:6555)");
    }
}
```

## 🎮 使用流程

### 連接真實眼動儀後：

1. **啟動 EyeTribe Server** (眼動儀軟體)
2. **運行您的程式：**
   ```bash
   cd /Users/chenqianhua/Downloads/tet-java-client-master
   ./gradlew :javafx-sample:run
   ```
3. **進行校準** (點擊校準按鈕)
4. **開始使用** (眼動數據會自動流入 `onGazeUpdate`)

## 🔧 進階自定義

### 如果您想要自己的應用邏輯：

```java
private void handleGazePosition(double x, double y) {
    // 範例1: 檢測按鈕凝視
    if (isLookingAtButton(x, y)) {
        triggerButtonClick();
    }

    // 範例2: 記錄軌跡
    recordGazePath(x, y, System.currentTimeMillis());

    // 範例3: 遊戲控制
    if (isGameMode) {
        moveCharacter(x, y);
    }
}

private boolean isLookingAtButton(double x, double y) {
    // 定義按鈕區域
    Rectangle buttonArea = new Rectangle(100, 100, 200, 50);
    return buttonArea.contains(x, y);
}
```

## 🚨 重要注意事項

1. **必須校準** - 每次使用前都要校準
2. **光線條件** - 確保光線充足且穩定
3. **距離適當** - 使用者與螢幕距離約 50-70 公分
4. **效能考量** - `onGazeUpdate` 會頻繁被調用（每秒 30-60 次）

## 🎯 測試建議

**無眼動儀測試：**

- 使用我們的 `EyeTrackingDemo.java` (滑鼠模擬)

**真實眼動儀測試：**

- 先運行原始程式確認連接
- 再逐步添加自定義功能

您的 `Main.java` 已經是一個完整的眼動追蹤應用程式了！🚀
