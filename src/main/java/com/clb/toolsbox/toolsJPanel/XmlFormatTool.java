package com.clb.toolsbox.toolsJPanel;

import com.intellij.ui.components.JBScrollPane;
import com.intellij.util.ui.GridBag;
import com.intellij.util.ui.JBUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.StringReader;
import java.io.StringWriter;

import javax.xml.transform.*;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;

/**
 * author : 常利兵
 * github : <a href="https://github.com/dxmwl">github</a>
 * time   : 2025/6/18 15:30
 * file   : XmlFormatTool.java
 * desc   : XML格式化工具面板，提供图形界面进行XML数据的美化和格式化
 */
public class XmlFormatTool extends JPanel {
    private JTextArea inputTextArea;
    private JTextArea outputTextArea;
    private JButton formatButton;

    public XmlFormatTool() {
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(0, JBUI.scale(5)));

        // 创建输入面板
        JPanel inputPanel = new JPanel(new BorderLayout(JBUI.scale(5), JBUI.scale(5)));
        inputPanel.setBorder(BorderFactory.createTitledBorder("XML 输入"));

        inputTextArea = new JTextArea(10, 30);  // 原始设置
        inputTextArea.setLineWrap(true);
        JBScrollPane inputScrollPane = new JBScrollPane(inputTextArea);

        inputPanel.add(inputScrollPane, BorderLayout.CENTER);

        // 创建按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, JBUI.scale(10), JBUI.scale(5)));

        formatButton = new JButton("美化XML");
        formatButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                formatXml();
            }
        });

        buttonPanel.add(formatButton);

        // 创建输出面板 - 修改了JTextArea的构造参数使其更高
        JPanel outputPanel = new JPanel(new BorderLayout(JBUI.scale(5), JBUI.scale(5)));
        outputPanel.setBorder(BorderFactory.createTitledBorder("美化后的 XML"));

        outputTextArea = new JTextArea(20, 30);  // 修改这里：将高度从10行增加到20行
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
     * 格式化XML内容
     */
    private void formatXml() {
        String input = inputTextArea.getText();
        if (input == null || input.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "请输入需要格式化的XML内容", "提示", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        try {
            String formattedXml = prettyPrintXml(input);
            outputTextArea.setText(formattedXml);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "XML格式化失败: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * 美化XML字符串
     *
     * @param xmlString 需要美化的XML字符串
     * @return 美化后的XML字符串
     * @throws TransformerException 如果XML格式不正确或转换失败
     */
    public static String prettyPrintXml(String xmlString) throws TransformerException {
        TransformerFactory factory = TransformerFactory.newInstance();
        Transformer transformer = factory.newTransformer();

        // 设置输出属性
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");

        // 将输入字符串转换为源
        StreamSource source = new StreamSource(new StringReader(xmlString));

        // 创建结果容器
        StringWriter writer = new StringWriter();
        StreamResult result = new StreamResult(writer);

        // 执行转换
        transformer.transform(source, result);

        return writer.toString();
    }

    /**
     * 获取此工具的UI组件
     *
     * @return 返回该面板
     */
    public JComponent getComponent() {
        return this;
    }
}
