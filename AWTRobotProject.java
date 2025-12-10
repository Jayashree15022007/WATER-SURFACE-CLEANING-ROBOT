import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class SimpleAWTUI extends JFrame {

    private JTextPane logArea;
    private JButton startButton, stopButton;
    private Timer timer;
    private int step = 1;
    private int round = 1;

    public SimpleAWTUI() {
        setTitle("🤖 Autonomous Water Surface Cleaning Robot");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(20, 30, 48));

        // Layout
        setLayout(new BorderLayout(10, 10));

        // Text pane for colorful logs
        logArea = new JTextPane();
        logArea.setEditable(false);
        logArea.setBackground(new Color(240, 248, 255));
        logArea.setFont(new Font("Courier New", Font.PLAIN, 13));
        JScrollPane scrollPane = new JScrollPane(logArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(100, 150, 200), 2));
        add(scrollPane, BorderLayout.CENTER);

        // Buttons panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(45, 65, 95));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        startButton = new JButton("▶ Start Cleaning");
        startButton.setFont(new Font("Arial", Font.BOLD, 14));
        startButton.setBackground(new Color(34, 177, 76));
        startButton.setForeground(Color.WHITE);
        startButton.setFocusPainted(false);
        startButton.setBorder(BorderFactory.createLineBorder(new Color(0, 150, 0), 2));
        startButton.setPreferredSize(new Dimension(160, 45));
        
        stopButton = new JButton("⏹ Stop Cleaning");
        stopButton.setFont(new Font("Arial", Font.BOLD, 14));
        stopButton.setBackground(new Color(231, 76, 60));
        stopButton.setForeground(Color.WHITE);
        stopButton.setFocusPainted(false);
        stopButton.setBorder(BorderFactory.createLineBorder(new Color(200, 0, 0), 2));
        stopButton.setPreferredSize(new Dimension(160, 45));
        stopButton.setEnabled(false);
        
        buttonPanel.add(startButton);
        buttonPanel.add(Box.createHorizontalStrut(20));
        buttonPanel.add(stopButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // Timer simulates robot steps every 2 seconds
        timer = new Timer(2000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                simulateRobot();
            }
        });

        // Button actions
        startButton.addActionListener(e -> {
            appendColoredLog("🚀 Starting robot...", new Color(52, 152, 219), true);
            startButton.setEnabled(false);
            stopButton.setEnabled(true);
            timer.start();
        });

        stopButton.addActionListener(e -> {
            appendColoredLog("⛔ Stopping robot...", new Color(231, 76, 60), true);
            startButton.setEnabled(true);
            stopButton.setEnabled(false);
            timer.stop();
            step = 1;
            round = 1;
        });
    }

    private void simulateRobot() {
        if (step <= 3) {
            appendColoredLog("✈️  Navigating on water surface... step " + step, new Color(52, 73, 94), false);
            appendColoredLog("🧹 Cleaning waste from surface... round " + round, new Color(41, 128, 185), false);
            step++;
            round++;
        } else {
            appendColoredLog("✅ No obstacles detected. Continuing operation...", new Color(39, 174, 96), false);
            appendColoredLog("⚠️  ERROR! Robot encountered an unexpected issue.", new Color(255, 107, 107), true);
            timer.stop();
            startButton.setEnabled(true);
            stopButton.setEnabled(false);
            step = 1;
            round = 1;
        }
    }

    private void appendColoredLog(String message, Color color, boolean isBold) {
        StyledDocument doc = logArea.getStyledDocument();
        SimpleAttributeSet attrs = new SimpleAttributeSet();
        StyleConstants.setForeground(attrs, color);
        StyleConstants.setBold(attrs, isBold);
        StyleConstants.setFontSize(attrs, 13);
        try {
            doc.insertString(doc.getLength(), message + "\n", attrs);
        } catch (BadLocationException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SimpleAWTUI().setVisible(true);
        });
    }
}
