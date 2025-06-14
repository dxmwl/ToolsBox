package com.clb.toolsbox.toolsJPanel;

import com.intellij.ui.components.JBScrollPane;
import com.intellij.util.ui.JBUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * author : 常利兵
 * github : <a href="https://github.com/dxmwl">github</a>
 * time   : 2025/6/14 22:21
 * file   : MD5Tool.java
 * desc   : MD5加解密工具面板，提供图形界面进行MD5加密操作
 */
public class MD5Tool extends JPanel {
    private JTextArea inputTextArea;
    private JTextArea outputTextArea;
    private JButton encryptButton;
    private JButton decryptButton;

    public MD5Tool() {
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(0, JBUI.scale(5)));

        // 创建输入面板
        JPanel inputPanel = new JPanel(new BorderLayout(JBUI.scale(5), JBUI.scale(5)));
        inputPanel.setBorder(BorderFactory.createTitledBorder("输入内容"));

        inputTextArea = new JTextArea(5, 20);
        inputTextArea.setLineWrap(true);
        JBScrollPane inputScrollPane = new JBScrollPane(inputTextArea);

        inputPanel.add(inputScrollPane, BorderLayout.CENTER);

        // 创建按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, JBUI.scale(10), JBUI.scale(5)));

        encryptButton = new JButton("加密为MD5");
        encryptButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                encryptContent();
            }
        });

        decryptButton = new JButton("验证MD5");
        decryptButton.setEnabled(false); // MD5不可逆，暂时禁用解密功能

        buttonPanel.add(encryptButton);
        buttonPanel.add(decryptButton);

        // 创建输出面板
        JPanel outputPanel = new JPanel(new BorderLayout(JBUI.scale(5), JBUI.scale(5)));
        outputPanel.setBorder(BorderFactory.createTitledBorder("MD5结果"));

        outputTextArea = new JTextArea(5, 20);
        outputTextArea.setEditable(false);
        outputTextArea.setLineWrap(true);
        JBScrollPane outputScrollPane = new JBScrollPane(outputTextArea);

        outputPanel.add(outputScrollPane, BorderLayout.CENTER);

        // 组装主面板
        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(outputPanel, BorderLayout.SOUTH);
    }

    /**
     * 执行加密操作
     */
    private void encryptContent() {
        String input = inputTextArea.getText();
        if (input == null || input.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "请输入需要加密的内容", "提示", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String encrypted = calculateMD5(input);
        outputTextArea.setText(encrypted);
    }

    /**
     * (可选) 验证MD5值（需要连接彩虹表数据库或使用在线API）
     */
    private void verifyMD5() {
        // TODO: 实现MD5验证逻辑（通常需要查询彩虹表）
        JOptionPane.showMessageDialog(this, "MD5验证功能需要特殊实现", "提示", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * 获取此工具的UI组件
     * @return 返回该面板
     */
    public JComponent getComponent() {
        return this;
    }

    /**
     * 计算字符串的MD5哈希值
     * @param input 需要计算的字符串
     * @return 十六进制表示的MD5哈希值
     */
    public String calculateMD5(String input) {
        try {
            // 创建MD5摘要算法实例
            MessageDigest md = MessageDigest.getInstance("MD5");

            // 将输入字符串转换为字节并进行哈希计算
            byte[] messageDigest = md.digest(input.getBytes());

            // 将字节数组转换为十六进制字符串
            StringBuilder hexString = new StringBuilder();
            for (byte b : messageDigest) {
                String hex = Integer.toHexString(0xff & b);
                if(hex.length() == 1) hexString.append('0'); // 补零
                hexString.append(hex);
            }

            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("MD5 algorithm not found", e);
        }
    }
}
