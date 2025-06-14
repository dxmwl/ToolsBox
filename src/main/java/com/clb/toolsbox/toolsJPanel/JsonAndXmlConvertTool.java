package com.clb.toolsbox.toolsJPanel;

import com.intellij.ui.components.JBScrollPane;
import com.intellij.util.ui.JBUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.xml.transform.*;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import java.io.StringReader;
import java.io.StringWriter;
import org.json.JSONObject;
import org.json.XML;

/**
 * author : 常利兵
 * github : <a href="https://github.com/dxmwl">github</a>
 * time   : 2025/6/19 14:30
 * file   : JsonAndXmlConvertTool.java
 * desc   : JSON与XML相互转换工具，提供图形界面进行格式转换
 */
public class JsonAndXmlConvertTool extends JPanel {
    private JTextArea inputTextArea;
    private JTextArea outputTextArea;
    private JButton jsonToXmlButton;
    private JButton xmlToJsonButton;

    public JsonAndXmlConvertTool() {
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(0, JBUI.scale(5)));

        // 创建输入面板
        JPanel inputPanel = new JPanel(new BorderLayout(JBUI.scale(5), JBUI.scale(5)));
        inputPanel.setBorder(BorderFactory.createTitledBorder("输入内容"));

        inputTextArea = new JTextArea(10, 30);
        inputTextArea.setLineWrap(true);
        JBScrollPane inputScrollPane = new JBScrollPane(inputTextArea);

        inputPanel.add(inputScrollPane, BorderLayout.CENTER);

        // 创建按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, JBUI.scale(10), JBUI.scale(5)));

        jsonToXmlButton = new JButton("JSON 转 XML");
        xmlToJsonButton = new JButton("XML 转 JSON");

        jsonToXmlButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                convertJsonToXml();
            }
        });

        xmlToJsonButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                convertXmlToJson();
            }
        });

        buttonPanel.add(jsonToXmlButton);
        buttonPanel.add(xmlToJsonButton);

        // 创建输出面板
        JPanel outputPanel = new JPanel(new BorderLayout(JBUI.scale(5), JBUI.scale(5)));
        outputPanel.setBorder(BorderFactory.createTitledBorder("转换结果"));

        outputTextArea = new JTextArea(15, 30);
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
     * 将JSON转换为XML
     */
    private void convertJsonToXml() {
        String input = inputTextArea.getText();
        if (input == null || input.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "请输入需要转换的JSON内容", "提示", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        try {
            JSONObject jsonObject = new JSONObject(input);
            String xmlString = XML.toString(jsonObject);

            // 格式化XML以便更好显示
            String formattedXml = prettyPrintXml(xmlString);
            outputTextArea.setText(formattedXml);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "JSON转XML失败: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * 将XML转换为JSON
     */
    private void convertXmlToJson() {
        String input = inputTextArea.getText();
        if (input == null || input.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "请输入需要转换的XML内容", "提示", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        try {
            JSONObject jsonObject = XML.toJSONObject(input);
            outputTextArea.setText(jsonObject.toString(4));  // 4空格缩进
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "XML转JSON失败: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * 美化XML字符串以便显示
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
     * @return 返回该面板
     */
    public JComponent getComponent() {
        return this;
    }
}
