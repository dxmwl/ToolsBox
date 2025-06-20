package com.clb.toolsbox.toolsJPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.regex.Pattern;

/**
 * author : 常利兵
 * github : <a href="https://github.com/dxmwl">github</a>
 * time   : 2025/6/20 22:47
 * file   : RegularExpressionTestTool.java
 * desc   : 正则表达式生成和测试工具
 */
public class RegularExpressionTool extends JPanel {
    private JComboBox<String> patternSelector;
    private JTextField inputField;
    private JTextArea resultArea;
    private JButton generateButton;
    private JButton testButton;

    public RegularExpressionTool() {
        setLayout(new BorderLayout(10, 10));
        initializeUI();
    }

    private void initializeUI() {
        // 创建顶部控制面板
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));

        // 正则模式选择下拉框
        String[] patterns = {
            "邮箱地址",
            "手机号码",
            "身份证号码",
            "IP地址",
            "URL",
            "日期(YYYY-MM-DD)",
            "时间(HH:mm:ss)",
            "用户名(字母数字组合)"
        };
        patternSelector = new JComboBox<>(patterns);
        patternSelector.setPreferredSize(new Dimension(150, 30));

        // 生成按钮
        generateButton = new JButton("生成正则");
        generateButton.addActionListener(this::generateRegex);

        // 测试按钮
        testButton = new JButton("测试匹配");
        testButton.addActionListener(this::testMatch);

        // 添加组件到控制面板
        controlPanel.add(new JLabel("选择模式:"));
        controlPanel.add(patternSelector);
        controlPanel.add(generateButton);
        controlPanel.add(testButton);

        // 输入文本框
        inputField = new JTextField(30);
        inputField.setFont(new Font("Arial", Font.PLAIN, 14));

        // 结果显示区域
        resultArea = new JTextArea(10, 40);
        resultArea.setEditable(false);
        resultArea.setWrapStyleWord(true);
        resultArea.setLineWrap(true);
        JScrollPane scrollPane = new JScrollPane(resultArea);

        // 组装整个界面
        add(controlPanel, BorderLayout.NORTH);
        add(inputField, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);
    }

    private void generateRegex(ActionEvent e) {
        String selectedPattern = (String) patternSelector.getSelectedItem();
        String regex = "";

        switch (selectedPattern) {
            case "邮箱地址":
                regex = "^[a-zA-Z0-9_-]+@[a-zA-Z0-9_-]+(\\.[a-zA-Z0-9_-]+)+$";
                break;
            case "手机号码":
                regex = "^1[3-9]\\d{9}$";
                break;
            case "身份证号码":
                regex = "(^\\d{15}$)|(^\\d{18}$)|(^\\d{17}(\\d|X|x)$)";
                break;
            case "IP地址":
                regex = "\\b((25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.){3}(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\b";
                break;
            case "URL":
                regex = "^(https?://)?([\\da-z.-]+)\\.([a-z.]{2,6})([/\\w.-]*)*/?$";
                break;
            case "日期(YYYY-MM-DD)":
                regex = "^\\d{4}-(0[1-9]|1[0-2])-(0[1-9]|[12][0-9]|3[01])$";
                break;
            case "时间(HH:mm:ss)":
                regex = "^([01][0-9]|2[0-3]):[0-5][0-9]:[0-5][0-9]$";
                break;
            case "用户名(字母数字组合)":
                regex = "^[a-zA-Z][a-zA-Z0-9_]{4,15}$";
                break;
        }

        inputField.setText(regex);
        resultArea.setText("已生成正则表达式: " + regex + "\n\n提示: 在上方输入框输入要测试的字符串，点击'测试匹配'按钮进行验证");
    }

    private void testMatch(ActionEvent e) {
        String regex = inputField.getText();
        String input = JOptionPane.showInputDialog(this, "请输入要测试的字符串:", "测试正则表达式", JOptionPane.PLAIN_MESSAGE);

        if (input != null && !input.isEmpty()) {
            boolean matches = Pattern.matches(regex, input);
            String message = matches ? "匹配成功！\n\"" + input + "\" 符合该正则表达式的要求。"
                                 : "匹配失败！\n\"" + input + "\" 不符合该正则表达式的要求。";

            JOptionPane.showMessageDialog(this, message, "测试结果",
                matches ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.WARNING_MESSAGE);
        }
    }

    public static void main(String[] args) {
        // 测试用的主方法
        JFrame frame = new JFrame("正则表达式测试工具");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().add(new RegularExpressionTool());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
