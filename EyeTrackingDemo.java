import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

/**
 * 🎯 獨立眼動追蹤模擬器
 * 
 * 功能：
 * - 滑鼠追蹤模擬眼動
 * - 視覺化注視點
 * - 校準模擬
 * - 熱點追蹤
 */
public class EyeTrackingDemo extends JFrame {
    
    // 視窗元件
    private JPanel mainPanel;
    private JLabel gazePoint;
    private JLabel statusLabel;
    private JButton calibrateBtn;
    private JButton startBtn;
    private JTextArea logArea;
    
    // 追蹤狀態
    private boolean isTracking = false;
    private boolean isCalibrating = false;
    private Point currentGaze = new Point(400, 300);
    private List<Point> calibrationPoints = new ArrayList<>();
    private List<Point> gazeHistory = new ArrayList<>();
    
    // 視覺效果
    private Timer animationTimer;
    private Color gazeColor = Color.RED;
    private int gazeSize = 20;
    
    public EyeTrackingDemo() {
        setupUI();
        setupEvents();
        startAnimation();
    }
    
    private void setupUI() {
        setTitle("🎯 眼動追蹤模擬器 - 無依賴版本");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        
        // 主面板
        mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawVisualizations(g);
            }
        };
        mainPanel.setLayout(null);
        mainPanel.setBackground(Color.BLACK);
        
        // 注視點指示器
        gazePoint = new JLabel("👁") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // 繪製注視點光環
                for (int i = 0; i < 3; i++) {
                    g2d.setColor(new Color(gazeColor.getRed(), gazeColor.getGreen(), gazeColor.getBlue(), 50 - i * 15));
                    g2d.fillOval(i * 5, i * 5, gazeSize + (3 - i) * 10, gazeSize + (3 - i) * 10);
                }
                
                // 中心點
                g2d.setColor(gazeColor);
                g2d.fillOval(10, 10, gazeSize, gazeSize);
                
                super.paintComponent(g);
            }
        };
        gazePoint.setBounds(currentGaze.x - 25, currentGaze.y - 25, 50, 50);
        gazePoint.setText("");
        mainPanel.add(gazePoint);
        
        // 控制面板
        JPanel controlPanel = new JPanel();
        controlPanel.setBackground(Color.DARK_GRAY);
        controlPanel.setBounds(10, 10, 300, 100);
        
        startBtn = new JButton("開始追蹤");
        startBtn.addActionListener(e -> toggleTracking());
        
        calibrateBtn = new JButton("校準");
        calibrateBtn.addActionListener(e -> startCalibration());
        
        statusLabel = new JLabel("狀態: 待機中");
        statusLabel.setForeground(Color.WHITE);
        
        controlPanel.add(startBtn);
        controlPanel.add(calibrateBtn);
        controlPanel.add(statusLabel);
        mainPanel.add(controlPanel);
        
        // 日誌區域
        logArea = new JTextArea();
        logArea.setBackground(Color.DARK_GRAY);
        logArea.setForeground(Color.GREEN);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(logArea);
        scrollPane.setBounds(10, 580, 300, 80);
        mainPanel.add(scrollPane);
        
        // 說明標籤
        JLabel instructionLabel = new JLabel("<html><font color='white'>" +
                "操作說明:<br/>" +
                "• 移動滑鼠 = 眼動追蹤<br/>" +
                "• 點擊「開始追蹤」啟動<br/>" +
                "• 點擊「校準」進行校準<br/>" +
                "• ESC = 退出程式" +
                "</font></html>");
        instructionLabel.setBounds(320, 10, 300, 100);
        mainPanel.add(instructionLabel);
        
        add(mainPanel);
        
        logMessage("眼動追蹤模擬器初始化完成");
    }
    
    private void setupEvents() {
        // 滑鼠追蹤
        mainPanel.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                if (isTracking) {
                    updateGazePosition(e.getPoint());
                }
            }
        });
        
        // 鍵盤控制
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_ESCAPE:
                        System.exit(0);
                        break;
                    case KeyEvent.VK_SPACE:
                        toggleTracking();
                        break;
                    case KeyEvent.VK_C:
                        startCalibration();
                        break;
                }
            }
        });
        
        setFocusable(true);
    }
    
    private void startAnimation() {
        animationTimer = new Timer(16, e -> {
            // 更新視覺效果
            if (isTracking) {
                gazeColor = new Color(255, (int)(Math.sin(System.currentTimeMillis() * 0.01) * 127 + 128), 0);
                gazeSize = (int)(20 + Math.sin(System.currentTimeMillis() * 0.02) * 5);
            }
            repaint();
        });
        animationTimer.start();
    }
    
    private void toggleTracking() {
        isTracking = !isTracking;
        
        if (isTracking) {
            startBtn.setText("停止追蹤");
            statusLabel.setText("狀態: 追蹤中");
            logMessage("開始眼動追蹤");
        } else {
            startBtn.setText("開始追蹤");
            statusLabel.setText("狀態: 已停止");
            logMessage("停止眼動追蹤");
        }
    }
    
    private void updateGazePosition(Point newPos) {
        currentGaze = newPos;
        gazePoint.setBounds(currentGaze.x - 25, currentGaze.y - 25, 50, 50);
        
        // 記錄注視歷史
        gazeHistory.add(new Point(newPos));
        if (gazeHistory.size() > 100) {
            gazeHistory.remove(0);
        }
        
        statusLabel.setText(String.format("狀態: 追蹤中 (%d, %d)", newPos.x, newPos.y));
    }
    
    private void startCalibration() {
        if (isCalibrating) return;
        
        isCalibrating = true;
        calibrateBtn.setEnabled(false);
        calibrationPoints.clear();
        
        logMessage("開始校準程序...");
        
        // 模擬校準點
        Point[] targets = {
            new Point(200, 200),
            new Point(500, 200),
            new Point(800, 200),
            new Point(200, 350),
            new Point(500, 350),
            new Point(800, 350),
            new Point(200, 500),
            new Point(500, 500),
            new Point(800, 500)
        };
        
        Timer calibTimer = new Timer(1000, null);
        final int[] index = {0};
        
        calibTimer.addActionListener(e -> {
            if (index[0] < targets.length) {
                Point target = targets[index[0]];
                calibrationPoints.add(target);
                logMessage(String.format("校準點 %d/9: (%d, %d)", index[0] + 1, target.x, target.y));
                index[0]++;
            } else {
                calibTimer.stop();
                finishCalibration();
            }
        });
        
        calibTimer.start();
    }
    
    private void finishCalibration() {
        isCalibrating = false;
        calibrateBtn.setEnabled(true);
        logMessage("校準完成！精度: 優秀");
        statusLabel.setText("狀態: 校準完成");
    }
    
    private void drawVisualizations(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // 繪製注視軌跡
        if (gazeHistory.size() > 1) {
            g2d.setColor(new Color(0, 255, 255, 100));
            g2d.setStroke(new BasicStroke(2));
            
            for (int i = 1; i < gazeHistory.size(); i++) {
                Point p1 = gazeHistory.get(i - 1);
                Point p2 = gazeHistory.get(i);
                g2d.drawLine(p1.x, p1.y, p2.x, p2.y);
            }
        }
        
        // 繪製校準點
        if (isCalibrating && !calibrationPoints.isEmpty()) {
            g2d.setColor(Color.YELLOW);
            for (Point p : calibrationPoints) {
                g2d.fillOval(p.x - 10, p.y - 10, 20, 20);
            }
        }
    }
    
    private void logMessage(String message) {
        String timestamp = String.format("[%tT] ", System.currentTimeMillis());
        logArea.append(timestamp + message + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            new EyeTrackingDemo().setVisible(true);
            
            System.out.println("==========================================");
            System.out.println("🎯 眼動追蹤模擬器 v1.0");
            System.out.println("==========================================");
            System.out.println("功能特色:");
            System.out.println("• 滑鼠追蹤模擬眼動");
            System.out.println("• 視覺化注視點和軌跡");
            System.out.println("• 校準模擬");
            System.out.println("• 即時狀態顯示");
            System.out.println("• 無外部依賴");
            System.out.println("==========================================");
        });
    }
}
