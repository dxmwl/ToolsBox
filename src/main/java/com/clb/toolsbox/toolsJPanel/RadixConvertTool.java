package com.clb.toolsbox.toolsJPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class RadixConvertTool extends JPanel {
    private JTextField inputField;
    private JTextField outputField;
    private JComboBox<String> inputRadixCombo;
    private JComboBox<String> outputRadixCombo;
    private JButton convertButton;
    private JTextArea historyArea;

    public RadixConvertTool() {
        initializeUI();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));

        // 输入面板
        JPanel inputPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // 输入标签
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        inputPanel.add(new JLabel("输入数值:"), gbc);

        // 输入文本框
        inputField = new JTextField(20);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        inputPanel.add(inputField, gbc);

        // 输入进制标签
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        inputPanel.add(new JLabel("输入进制:"), gbc);

        // 输入进制选择框
        inputRadixCombo = new JComboBox<>(new String[]{"2", "8", "10", "16"});
        inputRadixCombo.setSelectedItem("10");
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        inputPanel.add(inputRadixCombo, gbc);

        // 输出进制标签
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        inputPanel.add(new JLabel("输出进制:"), gbc);

        // 输出进制选择框
        outputRadixCombo = new JComboBox<>(new String[]{"2", "8", "10", "16"});
        outputRadixCombo.setSelectedItem("2");
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        inputPanel.add(outputRadixCombo, gbc);

        // 转换按钮
        convertButton = new JButton("转换");
        convertButton.addActionListener(this::convert);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        inputPanel.add(convertButton, gbc);

        // 输出标签
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        inputPanel.add(new JLabel("转换结果:"), gbc);

        // 输出文本框
        outputField = new JTextField(20);
        outputField.setEditable(false);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        inputPanel.add(outputField, gbc);

        // 历史记录标签
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        JLabel historyLabel = new JLabel("转换历史:");
        inputPanel.add(historyLabel, gbc);

        // 历史记录区域
        historyArea = new JTextArea(8, 20);
        historyArea.setEditable(false);
        JScrollPane historyScroll = new JScrollPane(historyArea);
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        inputPanel.add(historyScroll, gbc);

        add(inputPanel, BorderLayout.CENTER);
    }

    private void convert(ActionEvent e) {
        try {
            String input = inputField.getText().trim();
            if (input.isEmpty()) {
                JOptionPane.showMessageDialog(this, "请输入要转换的数值", "提示", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int inputRadix = Integer.parseInt((String) inputRadixCombo.getSelectedItem());
            int outputRadix = Integer.parseInt((String) outputRadixCombo.getSelectedItem());

            // 将输入转换为十进制
            long value = Long.parseLong(input, inputRadix);

            // 将十进制转换为目标进制
            String result;
            switch (outputRadix) {
                case 2:
                    result = Long.toBinaryString(value);
                    break;
                case 8:
                    result = Long.toOctalString(value);
                    break;
                case 10:
                    result = String.valueOf(value);
                    break;
                case 16:
                    result = Long.toHexString(value).toUpperCase();
                    break;
                default:
                    result = Long.toString(value, outputRadix);
            }

            outputField.setText(result);

            // 添加到历史记录
            String historyEntry = String.format("%s (base %s) = %s (base %s)",
                    input, inputRadix, result, outputRadix);
            historyArea.append(historyEntry + "\n");
            historyArea.setCaretPosition(historyArea.getDocument().getLength());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "输入格式错误，请检查输入数值和选择的进制是否匹配", "错误", JOptionPane.ERROR_MESSAGE);
        }
    }
}
