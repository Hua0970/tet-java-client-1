import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * 🔍 簡單測試 JavaFX 是否能正常顯示
 */
public class SimpleJavaFXTest extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        System.out.println("✅ JavaFX 應用程式開始運行");
        
        primaryStage.setTitle("🎯 JavaFX 測試 - 您應該看到這個視窗");
        
        Label label = new Label("如果您看到這個視窗，JavaFX 就正常運作了！");
        label.setStyle("-fx-font-size: 16px; -fx-padding: 20px;");
        
        Button connectBtn = new Button("CONNECT (模擬)");
        connectBtn.setStyle("-fx-font-size: 14px; -fx-padding: 10px 20px; -fx-background-color: lightblue;");
        connectBtn.setOnAction(e -> {
            connectBtn.setText("已連接！");
            System.out.println("✅ CONNECT 按鈕被點擊了");
        });
        
        Button calibrateBtn = new Button("CALIBRATE (模擬)");
        calibrateBtn.setStyle("-fx-font-size: 14px; -fx-padding: 10px 20px; -fx-background-color: lightgreen;");
        calibrateBtn.setOnAction(e -> {
            calibrateBtn.setText("校準完成！");
            System.out.println("✅ CALIBRATE 按鈕被點擊了");
        });
        
        Button evaluateBtn = new Button("EVALUATE (測試畫面)");
        evaluateBtn.setStyle("-fx-font-size: 14px; -fx-padding: 10px 20px; -fx-background-color: lightcoral;");
        evaluateBtn.setOnAction(e -> {
            System.out.println("✅ 這就是測試畫面功能！");
            Label testLabel = new Label("🎯 測試畫面\n\n這裡會顯示:\n• 眼動追蹤數據\n• 校準結果\n• 追蹤精度測試");
            testLabel.setStyle("-fx-font-size: 16px; -fx-padding: 30px;");
            
            Scene testScene = new Scene(testLabel, 400, 300);
            Stage testStage = new Stage();
            testStage.setTitle("測試畫面");
            testStage.setScene(testScene);
            testStage.show();
        });
        
        VBox root = new VBox(20);
        root.getChildren().addAll(label, connectBtn, calibrateBtn, evaluateBtn);
        root.setStyle("-fx-padding: 30px; -fx-alignment: center;");
        
        Scene scene = new Scene(root, 500, 300);
        primaryStage.setScene(scene);
        primaryStage.show();
        
        // 強制置頂
        primaryStage.setAlwaysOnTop(true);
        primaryStage.toFront();
        
        System.out.println("✅ 視窗應該已經顯示！");
        System.out.println("如果您看不到視窗，請檢查 Dock 或最小化的視窗");
    }
    
    public static void main(String[] args) {
        System.out.println("🚀 啟動簡單 JavaFX 測試...");
        launch(args);
    }
}
