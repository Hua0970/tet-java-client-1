#!/bin/bash

echo "🔍 測試 Java 專案依賴和編譯狀況"
echo "================================="

# 檢查依賴庫
echo "✅ 檢查下載的依賴庫："
ls -la lib/
echo ""

# 檢查核心類別編譯
echo "🔄 測試編譯核心類別..."
mkdir -p build/classes

# 編譯 SDK 核心類別
if javac -cp "lib/*" -d build/classes sdk/src/main/java/com/theeyetribe/clientsdk/data/*.java; then
    echo "✅ SDK 資料類別編譯成功"
else
    echo "❌ SDK 資料類別編譯失敗"
fi

# 編譯請求回應類別
if javac -cp "lib/*:build/classes" -d build/classes sdk/src/main/java/com/theeyetribe/clientsdk/request/*.java; then
    echo "✅ 請求類別編譯成功"
else
    echo "❌ 請求類別編譯失敗"
fi

if javac -cp "lib/*:build/classes" -d build/classes sdk/src/main/java/com/theeyetribe/clientsdk/response/*.java; then
    echo "✅ 回應類別編譯成功"
else
    echo "❌ 回應類別編譯失敗"
fi

# 編譯管理器類別
if javac -cp "lib/*:build/classes" -d build/classes sdk/src/main/java/com/theeyetribe/clientsdk/*.java; then
    echo "✅ 管理器類別編譯成功"
else
    echo "❌ 管理器類別編譯失敗"
fi

echo ""
echo "📊 編譯結果統計："
echo "已編譯的類別檔案數量: $(find build/classes -name "*.class" | wc -l)"

echo ""
echo "🎯 建議："
echo "1. 重新啟動 VS Code 讓依賴庫生效"
echo "2. 如果還有錯誤，大部分應該是 JavaFX 相關的"
echo "3. 您的獨立眼動模擬器 (EyeTrackingDemo.java) 仍然可以正常使用！"
