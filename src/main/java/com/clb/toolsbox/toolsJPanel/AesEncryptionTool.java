package com.clb.toolsbox.toolsJPanel;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Base64;

/**
 * author : 常利兵
 * github : <a href="https://github.com/dxmwl">github</a>
 * time   : 2025/6/8 15:40
 * file   : EncryptionTool.java
 * desc   : 加解密工具面板，支持 AES 和 DES 算法
 */
public class AesEncryptionTool extends JPanel {

    private JTextArea inputArea;
    private JTextArea outputArea;
    private JTextField keyField;
    private JComboBox<String> algorithmSelector;

    // 支持的加密算法类型
    private static final String[] ALGORITHMS = {"AES", "DES"};
    private static final int KEY_SIZE_AES = 16; // AES 密钥长度为 16 字节
    private static final int KEY_SIZE_DES = 8;  // DES 密钥长度为 8 字节

    public AesEncryptionTool() {
        setLayout(new BorderLayout(10, 10));
        initializeUI();
    }

    private void initializeUI() {
        // 输入区域
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 5, 5));

        inputPanel.add(new JLabel("密钥（AES=16位, DES=8位）:"));
        keyField = new JTextField();
        inputPanel.add(keyField);

        inputPanel.add(new JLabel("选择算法:"));
        algorithmSelector = new JComboBox<>(ALGORITHMS);
        inputPanel.add(algorithmSelector);

        inputPanel.add(new JLabel("输入文本:"));
        inputArea = new JTextArea(5, 20);
        JScrollPane inputScroll = new JScrollPane(inputArea);
        inputPanel.add(inputScroll);

        // 按钮区域
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton encryptBtn = new JButton("加密");
        JButton decryptBtn = new JButton("解密");

        encryptBtn.addActionListener(this::performEncryption);
        decryptBtn.addActionListener(this::performDecryption);

        buttonPanel.add(encryptBtn);
        buttonPanel.add(decryptBtn);

        // 输出区域
        JPanel resultPanel = new JPanel(new BorderLayout());
        resultPanel.add(new JLabel("输出结果:"), BorderLayout.NORTH);
        outputArea = new JTextArea(8, 40);
        outputArea.setEditable(false);
        JScrollPane outputScroll = new JScrollPane(outputArea);
        resultPanel.add(outputScroll, BorderLayout.CENTER);

        // 组合所有组件
        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(resultPanel, BorderLayout.SOUTH);
    }

    private void performEncryption(ActionEvent e) {
        String plainText = inputArea.getText().trim();
        String keyStr = keyField.getText().trim();
        String algorithm = (String) algorithmSelector.getSelectedItem();

        if (plainText.isEmpty() || keyStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "请输入文本和密钥！", "错误", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!validateKeyLength(keyStr, algorithm)) {
            return;
        }

        try {
            byte[] encrypted = encrypt(plainText, keyStr, algorithm);
            outputArea.setText(Base64.getEncoder().encodeToString(encrypted));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "加密失败: " + ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void performDecryption(ActionEvent e) {
        String cipherText = inputArea.getText().trim();
        String keyStr = keyField.getText().trim();
        String algorithm = (String) algorithmSelector.getSelectedItem();

        if (cipherText.isEmpty() || keyStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "请输入密文和密钥！", "错误", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!validateKeyLength(keyStr, algorithm)) {
            return;
        }

        try {
            byte[] decoded = Base64.getDecoder().decode(cipherText);
            byte[] decrypted = decrypt(decoded, keyStr, algorithm);
            outputArea.setText(new String(decrypted));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "解密失败: " + ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean validateKeyLength(String key, String algorithm) {
        int requiredLength = algorithm.equals("AES") ? KEY_SIZE_AES : KEY_SIZE_DES;
        if (key.length() != requiredLength) {
            JOptionPane.showMessageDialog(this,
                    algorithm + " 密钥必须为 " + requiredLength + " 个字符",
                    "错误", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private byte[] encrypt(String data, String key, String algorithm) throws Exception {
        Cipher cipher = Cipher.getInstance(algorithm + "/ECB/PKCS5Padding");
        SecretKey secretKey = new SecretKeySpec(key.getBytes(), algorithm);
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        return cipher.doFinal(data.getBytes());
    }

    private byte[] decrypt(byte[] cipherText, String key, String algorithm) throws Exception {
        Cipher cipher = Cipher.getInstance(algorithm + "/ECB/PKCS5Padding");
        SecretKey secretKey = new SecretKeySpec(key.getBytes(), algorithm);
        cipher.init(Cipher.DECRYPT_MODE, secretKey);
        return cipher.doFinal(cipherText);
    }
}
