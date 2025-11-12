# 🚀 JavaFX 下載與安裝指南

## 📥 下載 JavaFX

### 🔗 官方下載連結

**推薦下載位置：**

1. **OpenJFX 官網** (推薦): https://openjfx.io/
2. **Oracle JavaFX**: https://www.oracle.com/java/technologies/javase/javafx-overview.html
3. **Gluon JavaFX**: https://gluonhq.com/products/javafx/

### 🎯 具體下載步驟

#### 方案 1: OpenJFX (最簡單)

1. 前往: https://openjfx.io/
2. 點擊 "Download"
3. 選擇您的系統版本:
   - **macOS**: JavaFX 17.0.2 (或最新版)
   - 選擇 **SDK** 版本 (不是 jmods)
   - 下載 `.zip` 檔案

#### 方案 2: 直接下載連結 (macOS)

```bash
# JavaFX 17 for macOS
wget https://download2.gluonhq.com/openjfx/17.0.2/openjfx-17.0.2_osx-x64_bin-sdk.zip

# 或用 curl
curl -O https://download2.gluonhq.com/openjfx/17.0.2/openjfx-17.0.2_osx-x64_bin-sdk.zip
```

## 📁 安裝步驟

### 1. 解壓縮

```bash
# 創建 JavaFX 目錄
mkdir -p ~/javafx
cd ~/javafx

# 解壓縮下載的檔案
unzip ~/Downloads/openjfx-*-sdk.zip
```

### 2. 設定環境變數

在您的 `~/.zshrc` 或 `~/.bash_profile` 中添加：

```bash
# JavaFX 路徑
export JAVAFX_HOME=~/javafx/javafx-sdk-17.0.2
export PATH_TO_FX=$JAVAFX_HOME/lib
```

### 3. 重新載入設定

```bash
source ~/.zshrc
```

## 🚀 測試 JavaFX 安裝

### 快速測試指令

```bash
cd /Users/chenqianhua/Downloads/tet-java-client-master

# 使用 JavaFX 運行
java --module-path $PATH_TO_FX --add-modules javafx.controls,javafx.fxml \
     -cp "lib/*:javafx-sample/src/main/java:sdk/src/main/java:javafx-sample/src/main/resources" \
     com.theeyetribe.javafx.Main
```

## 🔧 替代方案 (如果下載有問題)

### 使用 Homebrew (推薦 macOS 用戶)

```bash
# 安裝 Homebrew (如果還沒有)
/bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"

# 安裝 OpenJDK 含 JavaFX
brew install --cask temurin8

# 或安裝 OpenJFX
brew install openjfx
```

### 使用 Maven/Gradle 依賴 (最簡單)

在您的專案中，修改 `build.gradle`:

```gradle
dependencies {
    implementation 'org.openjfx:javafx-base:17.0.2'
    implementation 'org.openjfx:javafx-controls:17.0.2'
    implementation 'org.openjfx:javafx-fxml:17.0.2'
    implementation 'org.openjfx:javafx-graphics:17.0.2'
}
```

## 🎯 針對您的專案的快速解決方案

### 最快的方法 - 創建啟動腳本

讓我為您創建一個啟動腳本：

```bash
#!/bin/bash
# 自動下載並設定 JavaFX

JAVAFX_VERSION="17.0.2"
JAVAFX_DIR="$HOME/javafx"
JAVAFX_SDK="javafx-sdk-$JAVAFX_VERSION"

# 檢查是否已下載
if [ ! -d "$JAVAFX_DIR/$JAVAFX_SDK" ]; then
    echo "📥 下載 JavaFX..."
    mkdir -p $JAVAFX_DIR
    cd $JAVAFX_DIR
    curl -O "https://download2.gluonhq.com/openjfx/$JAVAFX_VERSION/openjfx-${JAVAFX_VERSION}_osx-x64_bin-sdk.zip"
    unzip "openjfx-${JAVAFX_VERSION}_osx-x64_bin-sdk.zip"
    echo "✅ JavaFX 下載完成！"
fi

# 設定路徑
export PATH_TO_FX="$JAVAFX_DIR/$JAVAFX_SDK/lib"

# 運行程式
echo "🚀 啟動 EyeTribe JavaFX..."
cd /Users/chenqianhua/Downloads/tet-java-client-master

java --module-path $PATH_TO_FX --add-modules javafx.controls,javafx.fxml \
     -cp "lib/*:javafx-sample/src/main/java:sdk/src/main/java:javafx-sample/src/main/resources" \
     com.theeyetribe.javafx.Main
```

## 🎉 總結

**最簡單的方法：**

1. 前往 https://openjfx.io/
2. 下載 JavaFX SDK
3. 解壓縮到 `~/javafx/`
4. 使用我提供的啟動腳本

您想要我為您創建這個自動安裝腳本嗎？
