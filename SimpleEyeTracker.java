// 🚀 簡單的眼動追蹤應用範例
// 這個範例展示如何連接真實眼動儀並獲取數據

import com.theeyetribe.clientsdk.GazeManager;
import com.theeyetribe.clientsdk.IGazeListener;
import com.theeyetribe.clientsdk.data.GazeData;
import javax.swing.*;
import java.awt.*;

public class SimpleEyeTracker extends JFrame implements IGazeListener {
    
    private JLabel statusLabel;
    private JLabel coordinatesLabel;
    private boolean isTracking = false;
    
    public SimpleEyeTracker() {
        setupUI();
        connectEyeTracker();
    }
    
    private void setupUI() {
        setTitle("簡單眼動追蹤器");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        statusLabel = new JLabel("狀態: 正在連接...", SwingConstants.CENTER);
        coordinatesLabel = new JLabel("眼動座標: 等待中...", SwingConstants.CENTER);
        
        statusLabel.setFont(new Font("微軟正黑體", Font.BOLD, 16));
        coordinatesLabel.setFont(new Font("微軟正黑體", Font.PLAIN, 14));
        
        add(statusLabel, BorderLayout.NORTH);
        add(coordinatesLabel, BorderLayout.CENTER);
        
        JButton calibrateButton = new JButton("開始校準");
        calibrateButton.addActionListener(e -> startCalibration());
        add(calibrateButton, BorderLayout.SOUTH);
        
        setSize(400, 200);
        setLocationRelativeTo(null);
    }
    
    private void connectEyeTracker() {
        try {
            // 1. 註冊監聽器 (接收眼動數據)
            GazeManager.getInstance().addGazeListener(this);
            
            // 2. 啟動眼動追蹤
            GazeManager.getInstance().activateAsync();
            
            statusLabel.setText("狀態: 已連接，請進行校準");
            
        } catch (Exception e) {
            statusLabel.setText("狀態: 連接失敗 - " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void startCalibration() {
        // 這裡應該實現校準流程
        // 實際使用時需要顯示校準點給使用者凝視
        statusLabel.setText("狀態: 校準中... (實際使用時需要實現校準點)");
        
        // 模擬校準完成
        SwingUtilities.invokeLater(() -> {
            try {
                Thread.sleep(2000);
                statusLabel.setText("狀態: 校準完成，正在追蹤眼動");
                isTracking = true;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
    }
    
    @Override
    public void onGazeUpdate(GazeData gazeData) {
        // ⭐ 這是最重要的方法！每次眼動更新都會被調用
        
        if (!isTracking || gazeData == null) return;
        
        SwingUtilities.invokeLater(() -> {
            if (gazeData.smoothedCoordinates != null) {
                double x = gazeData.smoothedCoordinates.x;
                double y = gazeData.smoothedCoordinates.y;
                
                coordinatesLabel.setText(String.format(
                    "眼動座標: (%.0f, %.0f) - 品質: %s", 
                    x, y, 
                    gazeData.isFixated ? "穩定" : "移動中"
                ));
                
                // 🎯 在這裡加入您的應用邏輯！
                // 例如：
                // - 移動游標到眼動位置
                // - 檢測是否看向特定按鈕
                // - 記錄眼動軌跡
                // - 觸發相應動作
                
                handleGazePosition(x, y);
            }
        });
    }
    
    private void handleGazePosition(double x, double y) {
        // 🚀 這裡是您的核心應用邏輯
        
        // 範例1: 移動滑鼠游標 (需要額外權限)
        // Robot robot = new Robot();
        // robot.mouseMove((int)x, (int)y);
        
        // 範例2: 檢測區域凝視
        Rectangle buttonArea = new Rectangle(100, 100, 200, 50);
        if (buttonArea.contains(x, y)) {
            System.out.println("使用者正在看向按鈕區域！");
        }
        
        // 範例3: 記錄數據
        // logGazeData(x, y, System.currentTimeMillis());
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SimpleEyeTracker().setVisible(true);
        });
    }
}

/* 
🎯 使用指南：

1. **連接真實眼動儀前：**
   - 確保 EyeTribe Server 正在運行
   - 眼動儀硬體已正確連接
   - IP設定正確 (預設 127.0.0.1:6555)

2. **校準是必須的！**
   - 每次使用前都要校準
   - 校準品質影響追蹤精度
   - 參考 SceneCalibrationController.java 實現完整校準

3. **關鍵方法：**
   - onGazeUpdate() = 接收眼動數據
   - handleGazePosition() = 您的應用邏輯
   - GazeManager.getInstance() = 眼動管理器

4. **擴展方向：**
   - 遊戲控制
   - 無障礙介面
   - 使用者行為分析
   - 注意力檢測
*/
