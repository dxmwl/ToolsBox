package com.clb.toolsbox.toolsJPanel;

import javax.swing.*;
import java.awt.*;

/**
 * author : 常利兵
 * github : <a href="https://github.com/dxmwl">github</a>
 * time   : 2025/6/20 22:57
 * file   : QuickLookAtRegularExpressionSyntaxTool.java
 * desc   : 正则表达式语法速查工具，包含基础语法符号和常用正则表达式示例
 */
public class QuickLookAtRegularExpressionSyntaxTool extends JPanel {
    public QuickLookAtRegularExpressionSyntaxTool() {
        setLayout(new BorderLayout(10, 10));
        initializeUI();
    }

    private void initializeUI() {
        // 创建基础语法标签面板
        JLabel syntaxLabel = new JLabel("一、基础语法符号");
        syntaxLabel.setFont(new Font("微软雅黑", Font.BOLD, 16));
        syntaxLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));

        // 创建基础语法数据模型
        Object[][] regexSyntaxData = {
            {"^", "匹配字符串的开始位置"},
            {"$", "匹配字符串的结束位置"},
            {".", "匹配除换行符以外的任意单个字符"},
            {"\\d", "匹配数字字符 (等价于 [0-9])"},
            {"\\D", "匹配非数字字符"},
            {"\\w", "匹配字母、数字或下划线 (等价于 [a-zA-Z0-9_])"},
            {"\\W", "匹配非字母、数字或下划线"},
            {"\\s", "匹配空白字符 (空格、制表符、换行等)"},
            {"\\S", "匹配非空白字符"},
            {"*", "匹配前一个字符0次或多次 (贪婪模式)"},
            {"+", "匹配前一个字符1次或多次"},
            {"?", "匹配前一个字符0次或1次"},
            {"{n}", "精确匹配前一个字符n次"},
            {"{n,}", "至少匹配前一个字符n次"},
            {"{n,m}", "匹配前一个字符n到m次"},
            {"[]", "匹配括号内任一字符"},
            {"[^]", "匹配不在括号内的任一字符"},
            {"|", "表示或关系，如：abc|def 匹配 abc 或 def"},
            {"()", "分组捕获，将多个字符作为整体处理"},
            {"\\", "转义字符，如 \\* 匹配星号本身"}
        };

        // 创建基础语法表格
        JTable syntaxTable = createStyledTable(regexSyntaxData, new String[]{"正则符号", "描述"});

        // 创建常用示例标签面板
        JLabel exampleLabel = new JLabel("二、常用正则表达式示例");
        exampleLabel.setFont(new Font("微软雅黑", Font.BOLD, 16));
        exampleLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 5, 10));

        // 创建常用示例数据模型
        Object[][] regexExampleData = {
            {"用户名", "/^[a-z0-9_-]{3,16}$/"},
            {"密码(简单)", "/^[a-z0-9_-]{6,18}+/"},
            {"密码(复杂)", "(?=^.{8,}$)(?=.*\\d)(?=.*\\W+)(?=.*[A-Z])(?=.*[a-z])(?!.*\\n).*"},
            {"十六进制值", "/^#?([a-f0-9]{6}|[a-f0-9]{3})$/"},
            {"电子邮箱(基本)", "/^([a-z0-9_\\.-]+)@([\\da-z\\.-]+)\\.([a-z\\.]{2,6})$/"},
            {"电子邮箱(高级)", "\\w+([-+.]\\w+)*@\\w+([-.]\\w+)*\\.\\w+([-.]\\w+)*"},
            {"URL(基本)", "/^(https?:\\/\\/)?([\\da-z\\.-]+)\\.([a-z\\.]{2,6})([/\\w .-]*)*\\/?$/"},
            {"URL(简单)", "[a-zA-z]+://[^\\s]*"},
            {"IP 地址", "((2[0-4]\\d|25[0-5]|[01]?\\d\\d?)\\.){3}(2[0-4]\\d|25[0-5]|[01]?\\d\\d?)"},
            {"HTML 标签", "/^<([a-z]+)([^<]+)*(?:>(.*)<\\/\\1>|\\s+\\/>)$/"},
            {"删除代码注释", "(?<!http:|\\S)//.*$"},
            {"双字节字符(含汉字)", "[^\\x00-\\xff]"},
            {"汉字", "[\\u4e00-\\u9fa5]"},
            {"Unicode编码中的汉字范围", "/^[\\u2E80-\\u9FFF]+$/"},
            {"中文及全角标点符号", "[\\u3000-\\u301e\\ufe10-\\ufe19\\ufe30-\\ufe44\\ufe50-\\ufe6b\\uff01-\\uffee]"},
            {"日期(年-月-日)", "(\\d{4}|\\d{2})-((0?([1-9]))|(1[1|2]))-((0?[1-9])|([12]([1-9]))|(3[0|1]))"},
            {"日期(月/日/年)", "((0?[1-9]{1})|(1[1|2]))/(0?[1-9]|([12][1-9])|(3[0|1]))/(\\d{4}|\\d{2})"},
            {"时间(24小时制)", "((1|0?)[0-9]|2[0-3]):([0-5][0-9])"},
            {"中国大陆固定电话号码", "(\\d{4}-|\\d{3}-)?(\\d{8}|\\d{7})"},
            {"中国大陆手机号码", "1\\d{10}"},
            {"中国大陆邮政编码", "[1-9]\\d{5}"},
            {"中国大陆身份证号", "\\d{15}(\\d\\d[0-9xX])?"},
            {"非负整数", "\\d+"},
            {"正整数", "[0-9]*[1-9][0-9]*"},
            {"负整数", "-[0-9]*[1-9][0-9]*"},
            {"整数", "-?\\d+"},
            {"小数", "(-?\\d+)(\\.\\d+)?"}
        };

        // 创建常用示例表格
        JTable exampleTable = createStyledTable(regexExampleData, new String[]{"用途", "正则表达式"});

        // 创建说明面板
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextArea infoArea = new JTextArea(3, 60);
        infoArea.setText("提示: 本工具分为两个部分：\n1. 基础语法符号 - 展示最基本的正则表达式符号及其含义\n2. 常用正则表达式示例 - 列出了实际开发中常用的正则表达式模式\n滚动条可查看全部内容");
        infoArea.setLineWrap(true);
        infoArea.setWrapStyleWord(true);
        infoArea.setEditable(false);
        infoArea.setBackground(getBackground());
        infoPanel.add(infoArea);

        // 组装界面
        add(infoPanel, BorderLayout.NORTH);
        add(createScrollableTable(syntaxTable), BorderLayout.CENTER);
        add(createScrollableTable(exampleTable), BorderLayout.SOUTH);
    }

    /**
     * 创建样式统一的表格
     * @param data 数据
     * @param columnNames 列名
     * @return 样式统一的JTable
     */
    private JTable createStyledTable(Object[][] data, String[] columnNames) {
        JTable table = new JTable(data, columnNames);
        table.setRowHeight(25);
        table.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("微软雅黑", Font.BOLD, 14));

        // 设置列宽
        for (int i = 0; i < table.getColumnCount(); i++) {
            int columnWidth = 150;
            if (i == 1) columnWidth = 400;
            table.getColumnModel().getColumn(i).setPreferredWidth(columnWidth);
        }

        return table;
    }

    /**
     * 创建带有滚动条的表格容器
     * @param table 需要包装的表格
     * @return JScrollPane 容器
     */
    private JScrollPane createScrollableTable(JTable table) {
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(750, 300));
        return scrollPane;
    }

    public static void main(String[] args) {
        // 测试用的主方法
        JFrame frame = new JFrame("正则表达式语法速查");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().add(new QuickLookAtRegularExpressionSyntaxTool());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
