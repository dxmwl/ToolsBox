package com.clb.toolsbox.toolsJPanel;

import org.bouncycastle.jce.provider.BouncyCastleProvider;

import javax.crypto.Cipher;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.Security;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

public class RSAEncryptionTool extends JPanel {

    private JTextArea publicKeyArea;
    private JTextArea privateKeyArea;
    private JTextArea inputArea;
    private JTextArea outputArea;

    private RSAPublicKey publicKey;
    private RSAPrivateKey privateKey;

    public RSAEncryptionTool() {
        setLayout(new BorderLayout(10, 10));
        Security.addProvider(new BouncyCastleProvider());

        // 创建 UI
        createUI();
        initKeyArea();
        // 初始化密钥
        generateNewKeyPair();
    }

    private void initKeyArea() {
        publicKeyArea.setText("----- 公钥 (Base64) -----\n\n等待生成...");
        privateKeyArea.setText("----- 私钥 (Base64) -----\n\n等待生成...");
        publicKeyArea.setEditable(true);  // 允许用户输入
        privateKeyArea.setEditable(true);  // 允许用户输入
    }

    private void createUI() {
    // 密钥显示区域
    JPanel keyPanel = new JPanel(new GridLayout(1, 2, 10, 10));
    keyPanel.setBorder(BorderFactory.createTitledBorder(null, "RSA 密钥", TitledBorder.LEFT, TitledBorder.TOP));

    // 公钥
    JPanel publicKeyPanel = new JPanel(new BorderLayout());
    publicKeyPanel.setBorder(BorderFactory.createTitledBorder("公钥 (Base64)"));
    publicKeyArea = new JTextArea();
    publicKeyArea.setEditable(true);
    publicKeyArea.setLineWrap(true);
    publicKeyArea.setWrapStyleWord(true);

    // 设置最大高度 + 滚动条
    JScrollPane publicKeyScroll = new JScrollPane(publicKeyArea);
    publicKeyScroll.setPreferredSize(new Dimension(Integer.MAX_VALUE, 80)); // 固定高度
    publicKeyPanel.add(publicKeyScroll, BorderLayout.CENTER);

    // 私钥
    JPanel privateKeyPanel = new JPanel(new BorderLayout());
    privateKeyPanel.setBorder(BorderFactory.createTitledBorder("私钥 (Base64)"));
    privateKeyArea = new JTextArea();
    privateKeyArea.setEditable(true);
    privateKeyArea.setLineWrap(true);
    privateKeyArea.setWrapStyleWord(true);

    // 设置最大高度 + 滚动条
    JScrollPane privateKeyScroll = new JScrollPane(privateKeyArea);
    privateKeyScroll.setPreferredSize(new Dimension(Integer.MAX_VALUE, 80)); // 固定高度
    privateKeyPanel.add(privateKeyScroll, BorderLayout.CENTER);

    keyPanel.add(publicKeyPanel);
    keyPanel.add(privateKeyPanel);

    // 刷新密钥按钮
    JButton refreshButton = new JButton("刷新密钥");
    refreshButton.addActionListener(e -> generateNewKeyPair());
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    buttonPanel.add(refreshButton);
    keyPanel.add(buttonPanel);

    // 输入输出区域
    JPanel ioPanel = new JPanel();
    ioPanel.setLayout(new BoxLayout(ioPanel, BoxLayout.Y_AXIS));
    ioPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

    // 输入区域
    JPanel inputPanel = new JPanel(new BorderLayout());
    inputPanel.setBorder(BorderFactory.createTitledBorder("输入文本"));
    inputArea = new JTextArea(5, 30);
    inputArea.setLineWrap(true);
    inputArea.setWrapStyleWord(true);
    inputPanel.add(new JScrollPane(inputArea), BorderLayout.CENTER);

    // 按钮
    JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
    JButton encryptBtn = new JButton("使用公钥加密");
    JButton decryptBtn = new JButton("使用私钥解密");

    encryptBtn.addActionListener(e -> performEncrypt());
    decryptBtn.addActionListener(e -> performDecrypt());

    actionPanel.add(encryptBtn);
    actionPanel.add(decryptBtn);

    // 输出区域
    JPanel outputPanel = new JPanel(new BorderLayout());
    outputPanel.setBorder(BorderFactory.createTitledBorder("输出结果"));
    outputArea = new JTextArea(5, 30);
    outputArea.setEditable(false);
    outputArea.setLineWrap(true);
    outputArea.setWrapStyleWord(true);
    outputPanel.add(new JScrollPane(outputArea), BorderLayout.CENTER);

    // 组合所有组件
    ioPanel.add(inputPanel);
    ioPanel.add(actionPanel);
    ioPanel.add(outputPanel);

    add(keyPanel, BorderLayout.NORTH);
    add(ioPanel, BorderLayout.CENTER);
}

    private void generateNewKeyPair() {
        try {
            KeyPairGenerator kpg = KeyPairGenerator.getInstance("RSA", "BC");
            kpg.initialize(2048);
            KeyPair kp = kpg.generateKeyPair();
            this.publicKey = (RSAPublicKey) kp.getPublic();
            this.privateKey = (RSAPrivateKey) kp.getPrivate();

            publicKeyArea.setText(Base64.getEncoder().encodeToString(publicKey.getEncoded()));
            privateKeyArea.setText(Base64.getEncoder().encodeToString(privateKey.getEncoded()));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "生成密钥失败: " + ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

private void performEncrypt() {
    String plainText = inputArea.getText().trim();
    String publicKeyStr = publicKeyArea.getText().trim();

    if (plainText.isEmpty()) {
        JOptionPane.showMessageDialog(this, "请输入要加密的内容", "提示", JOptionPane.INFORMATION_MESSAGE);
        return;
    }
    if (publicKeyStr.isEmpty() || publicKeyStr.equals("----- 公钥 (Base64) -----\n\n等待生成...")) {
        JOptionPane.showMessageDialog(this, "请输入有效的 Base64 格式公钥", "错误", JOptionPane.ERROR_MESSAGE);
        return;
    }

    try {
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding", "BC");
        X509EncodedKeySpec keySpec = new X509EncodedKeySpec(Base64.getDecoder().decode(publicKeyStr));
        cipher.init(Cipher.ENCRYPT_MODE, KeyFactory.getInstance("RSA").generatePublic(keySpec));
        byte[] encrypted = cipher.doFinal(plainText.getBytes());
        outputArea.setText(Base64.getEncoder().encodeToString(encrypted));
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "加密失败: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
    }
}


    private void performDecrypt() {
    String cipherText = inputArea.getText().trim();
    String privateKeyStr = privateKeyArea.getText().trim();

    if (cipherText.isEmpty()) {
        JOptionPane.showMessageDialog(this, "请输入要解密的内容", "提示", JOptionPane.INFORMATION_MESSAGE);
        return;
    }
    if (privateKeyStr.isEmpty() || privateKeyStr.equals("----- 私钥 (Base64) -----\n\n等待生成...")) {
        JOptionPane.showMessageDialog(this, "请输入有效的 Base64 格式私钥", "错误", JOptionPane.ERROR_MESSAGE);
        return;
    }

    try {
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding", "BC");
        PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(Base64.getDecoder().decode(privateKeyStr));
        cipher.init(Cipher.DECRYPT_MODE, KeyFactory.getInstance("RSA").generatePrivate(keySpec));
        byte[] decrypted = cipher.doFinal(Base64.getDecoder().decode(cipherText));
        outputArea.setText(new String(decrypted));
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "解密失败: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
    }
}

}
