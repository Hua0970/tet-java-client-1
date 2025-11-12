#!/bin/bash

echo "🔧 批量修復剩餘的 Java 編譯問題"
echo "=================================="

# 設置classpath
CLASSPATH="lib/*:build/classes"

echo "📋 1. 檢查並創建構建目錄..."
mkdir -p build/classes

echo "📋 2. 編譯基礎工具類..."
# 先編譯 HashUtils（沒有依賴）
if javac -cp "$CLASSPATH" -d build/classes sdk/src/main/java/com/theeyetribe/clientsdk/utils/HashUtils.java; then
    echo "✅ HashUtils 編譯成功"
else
    echo "❌ HashUtils 編譯失敗"
fi

echo "📋 3. 編譯協議常數..."
if javac -cp "$CLASSPATH" -d build/classes sdk/src/main/java/com/theeyetribe/clientsdk/Protocol.java; then
    echo "✅ Protocol 編譯成功"
else
    echo "❌ Protocol 編譯失敗"
fi

echo "📋 4. 編譯資料類別..."
# 編譯順序：Point2D -> Point3D -> GazeData -> CalibrationResult
for class in Point2D Point3D GazeData CalibrationResult; do
    if javac -cp "$CLASSPATH" -d build/classes sdk/src/main/java/com/theeyetribe/clientsdk/data/${class}.java; then
        echo "✅ ${class} 編譯成功"
    else
        echo "❌ ${class} 編譯失敗"
    fi
done

echo "📋 5. 編譯工具類別..."
for class in GazeUtils CalibUtils; do
    if javac -cp "$CLASSPATH" -d build/classes sdk/src/main/java/com/theeyetribe/clientsdk/utils/${class}.java; then
        echo "✅ ${class} 編譯成功"
    else
        echo "❌ ${class} 編譯失敗"
    fi
done

echo "📋 6. 編譯請求和回應類別..."
# 編譯請求類別
if javac -cp "$CLASSPATH" -d build/classes sdk/src/main/java/com/theeyetribe/clientsdk/request/*.java; then
    echo "✅ 請求類別編譯成功"
else
    echo "❌ 請求類別編譯失敗"
fi

# 編譯回應類別
if javac -cp "$CLASSPATH" -d build/classes sdk/src/main/java/com/theeyetribe/clientsdk/response/*.java; then
    echo "✅ 回應類別編譯成功"
else
    echo "❌ 回應類別編譯失敗"
fi

echo "📋 7. 編譯核心管理類別..."
# 先編譯介面
if javac -cp "$CLASSPATH" -d build/classes sdk/src/main/java/com/theeyetribe/clientsdk/I*.java; then
    echo "✅ 介面類別編譯成功"
else
    echo "❌ 介面類別編譯失敗"
fi

# 編譯 GazeApiManager
if javac -cp "$CLASSPATH" -d build/classes sdk/src/main/java/com/theeyetribe/clientsdk/GazeApiManager.java; then
    echo "✅ GazeApiManager 編譯成功"
else
    echo "❌ GazeApiManager 編譯失敗"
fi

# 編譯 GazeManagerCore
if javac -cp "$CLASSPATH" -d build/classes sdk/src/main/java/com/theeyetribe/clientsdk/GazeManagerCore.java; then
    echo "✅ GazeManagerCore 編譯成功"
else
    echo "❌ GazeManagerCore 編譯失敗"
fi

# 編譯 GazeManager
if javac -cp "$CLASSPATH" -d build/classes sdk/src/main/java/com/theeyetribe/clientsdk/GazeManager.java; then
    echo "✅ GazeManager 編譯成功"
else
    echo "❌ GazeManager 編譯失敗"
fi

echo "📋 8. 編譯 JavaFX 範例..."
if javac -cp "$CLASSPATH" -d build/classes javafx-sample/src/main/java/com/theeyetribe/javafx/utils/*.java; then
    echo "✅ JavaFX 工具類編譯成功"
else
    echo "❌ JavaFX 工具類編譯失敗"
fi

if javac -cp "$CLASSPATH" -d build/classes javafx-sample/src/main/java/com/theeyetribe/javafx/ui/*.java; then
    echo "✅ JavaFX UI 類編譯成功"
else
    echo "❌ JavaFX UI 類編譯失敗"
fi

if javac -cp "$CLASSPATH" -d build/classes javafx-sample/src/main/java/com/theeyetribe/javafx/scenes/*.java; then
    echo "✅ JavaFX 場景類編譯成功"
else
    echo "❌ JavaFX 場景類編譯失敗"
fi

if javac -cp "$CLASSPATH" -d build/classes javafx-sample/src/main/java/com/theeyetribe/javafx/Main.java; then
    echo "✅ JavaFX 主程式編譯成功"
else
    echo "❌ JavaFX 主程式編譯失敗"
fi

echo ""
echo "📊 最終統計："
echo "已編譯的類別檔案: $(find build/classes -name "*.class" | wc -l | xargs)"
echo "JAR 依賴庫: $(ls lib/*.jar | wc -l | xargs) 個"

echo ""
echo "✨ 建議下一步："
echo "1. 重新啟動 VS Code 以識別新編譯的類別"
echo "2. 檢查錯誤數量是否大幅減少"
echo "3. 如有剩餘錯誤，大多數應該是非致命警告"
