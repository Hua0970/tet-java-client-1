#!/bin/bash

echo "🎯 眼動追蹤模擬器 - 快速啟動指南"
echo "=================================="
echo ""

# 檢查 Java
if command -v java &> /dev/null; then
    echo "✅ Java Runtime 已安裝: $(java -version 2>&1 | head -n 1)"
else
    echo "❌ 未找到 Java，請先安裝 Java"
    exit 1
fi

# 檢查編譯器
if command -v javac &> /dev/null; then
    echo "✅ Java 編譯器可用"
    echo "🚀 嘗試編譯和運行完整版..."
    
    # 嘗試編譯
    if javac EyeTrackingDemo.java 2>/dev/null; then
        echo "✅ 編譯成功！啟動眼動模擬器..."
        java EyeTrackingDemo
    else
        echo "❌ 編譯失敗，需要安裝 JDK"
        show_alternatives
    fi
else
    echo "❌ 缺少 Java 編譯器 (javac)"
    show_alternatives
fi

function show_alternatives() {
    echo ""
    echo "🔧 解決方案："
    echo "1. 安裝 JDK 8："
    echo "   下載: https://adoptium.net/zh-CN/temurin/releases/?version=8"
    echo ""
    echo "2. 或者使用線上版本："
    echo "   複製 EyeTrackingDemo.java 到 https://replit.com/languages/java"
    echo ""
    echo "3. 檢查已複製的程式碼："
    echo "   cat EyeTrackingDemo.java | head -20"
}
