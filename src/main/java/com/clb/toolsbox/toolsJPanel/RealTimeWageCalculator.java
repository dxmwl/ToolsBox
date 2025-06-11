package com.clb.toolsbox.toolsJPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class RealTimeWageCalculator extends JPanel {
    private JTextField monthlyWageField;
    private JTextField workDaysField;
    private JTextField workHoursField;
    private JLabel[] resultLabels;
    private JLabel accumulatedIncomeLabel;
    private double wagePerSecond = 0.0;
    // 新增字段：记录点击“计算”的时间
    private LocalDateTime calculationStartTime;

    public RealTimeWageCalculator() {
        setLayout(new BorderLayout());

        // 创建卡片面板来包含所有内容
        JPanel cardPanel = new JPanel();
        cardPanel.setLayout(new BoxLayout(cardPanel, BoxLayout.Y_AXIS));
        cardPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 用户输入部分
        JPanel inputPanel = createInputPanel();
        cardPanel.add(inputPanel);

        // 计算结果部分
        JPanel resultPanel = createResultPanel();
        cardPanel.add(resultPanel);

        // 累计收入显示部分
        JPanel accumulatedIncomePanel = createAccumulatedIncomePanel();
        cardPanel.add(accumulatedIncomePanel);

        // 添加到主面板
        add(cardPanel, BorderLayout.CENTER);
    }

    // 创建用户输入面板
    private JPanel createInputPanel() {
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new BoxLayout(inputPanel, BoxLayout.Y_AXIS));

        // 第一行：每月工资 + 每月工作天数
        JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row1.add(new JLabel("请输入每月工资 ($):"));
        monthlyWageField = new JTextField(10);
        row1.add(monthlyWageField);
        inputPanel.add(row1);

        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row2.add(new JLabel("请输入每月工作天数:"));
        workDaysField = new JTextField(10);
        row2.add(workDaysField);
        inputPanel.add(row2);

        JPanel row3 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row3.add(new JLabel("请输入每天工作小时数:"));
        workHoursField = new JTextField(10);
        row3.add(workHoursField);
        inputPanel.add(row3);

        JButton calculateButton = new JButton("计算");
        calculateButton.setAlignmentX(Component.CENTER_ALIGNMENT); // 按钮居中
        calculateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double monthlyWage = Double.parseDouble(monthlyWageField.getText());
                    int workDays = Integer.parseInt(workDaysField.getText());
                    int workHours = Integer.parseInt(workHoursField.getText());

                    wagePerSecond = monthlyWage / (workDays * workHours * 3600);
                    double wagePerMinute = wagePerSecond * 60;
                    double wagePerHour = wagePerMinute * 60;
                    double wagePerDay = wagePerHour * workHours;

                    resultLabels[0].setText(String.format("每秒钟挣的钱: ￥%.5f", wagePerSecond));
                    resultLabels[1].setText(String.format("每分钟挣的钱: ￥%.5f", wagePerMinute));
                    resultLabels[2].setText(String.format("每小时挣的钱: ￥%.5f", wagePerHour));
                    resultLabels[3].setText(String.format("每天挣的钱: ￥%.5f", wagePerDay));

                    // 记录点击“计算”的时间
                    calculationStartTime = LocalDateTime.now();

                    startAccumulatedIncomeTimer();

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(RealTimeWageCalculator.this, "请输入有效的数字！", "错误", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        inputPanel.add(calculateButton);

        return inputPanel;
    }

    // 创建计算结果面板
    private JPanel createResultPanel() {
        JPanel resultPanel = new JPanel();
        resultPanel.setLayout(new GridLayout(2, 2, 10, 10)); // 每行显示两个结果

        resultLabels = new JLabel[4];
        String[] labelsText = {"每秒钟挣的钱: $0.00000", "每分钟挣的钱: $0.00000", "每小时挣的钱: $0.00000", "每天挣的钱: $0.00000"};

        for (int i = 0; i < labelsText.length; i++) {
            resultLabels[i] = new JLabel(labelsText[i], SwingConstants.CENTER);
            resultLabels[i].setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
            resultPanel.add(resultLabels[i]);
        }

        return resultPanel;
    }

    // 创建累计收入面板
    private JPanel createAccumulatedIncomePanel() {
        JPanel accumulatedIncomePanel = new JPanel();
        accumulatedIncomePanel.setLayout(new BorderLayout());
        accumulatedIncomePanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0)); // 上方留白

        accumulatedIncomeLabel = new JLabel("累计收入: $0.00", SwingConstants.CENTER);
        accumulatedIncomeLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 40)); // 字体更大
        accumulatedIncomePanel.add(accumulatedIncomeLabel, BorderLayout.CENTER);

        return accumulatedIncomePanel;
    }

    // 启动累计收入更新定时器
    private void startAccumulatedIncomeTimer() {
        Timer timer = new Timer(1000, e -> { // 每秒更新一次
            LocalDateTime now = LocalDateTime.now();
            long secondsWorked = ChronoUnit.SECONDS.between(calculationStartTime, now);
            double accumulatedIncome = wagePerSecond * secondsWorked;

            // 直接更新，保留3位小数
            accumulatedIncomeLabel.setText(String.format("累计收入: ￥%.3f", accumulatedIncome));
        });
        timer.start();
    }

    // 测试方法
    public static void main(String[] args) {
        JFrame frame = new JFrame("实时工资计算器");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 400);
        frame.add(new RealTimeWageCalculator());
        frame.setVisible(true);
    }
}
