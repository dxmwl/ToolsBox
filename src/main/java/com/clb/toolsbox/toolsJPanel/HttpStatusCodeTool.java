package com.clb.toolsbox.toolsJPanel;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * author : 常利兵
 * github : <a href="https://github.com/dxmwl">github</a>
 * time   : 2025/6/20 23:23
 * file   : HttpStatusCodeTool.java
 * desc   : HTTP状态码查询工具
 */
public class HttpStatusCodeTool extends JPanel {
    public HttpStatusCodeTool() {
        setLayout(new BorderLayout(10, 10));
        initializeUI();
    }

    private void initializeUI() {
        // 创建标题面板
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel titleLabel = new JLabel("HTTP 状态码查询工具");
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 18));
        titlePanel.add(titleLabel);

        // 创建说明面板
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextArea infoArea = new JTextArea(3, 60);
        infoArea.setText("提示: 该表格列出了所有标准的HTTP状态码及其对应的含义。\nHTTP状态码分为以下几类：\n1xx 消息响应\n2xx 成功响应\n3xx 重定向\n4xx 客户端错误\n5xx 服务器端错误\n滚动条可查看全部内容");
        infoArea.setLineWrap(true);
        infoArea.setWrapStyleWord(true);
        infoArea.setEditable(false);
        infoArea.setBackground(getBackground());
        infoPanel.add(infoArea);

        // 创建HTTP状态码数据模型
        List<Object[]> statusCodeList = new ArrayList<>();

        // 1xx 消息响应
        addStatusCode(statusCodeList, 100, "Continue", "继续");
        addStatusCode(statusCodeList, 101, "Switching Protocols", "切换协议");
        addStatusCode(statusCodeList, 102, "Processing", "处理中");

        // 2xx 成功响应
        addStatusCode(statusCodeList, 200, "OK", "请求成功");
        addStatusCode(statusCodeList, 201, "Created", "已创建");
        addStatusCode(statusCodeList, 202, "Accepted", "已接受");
        addStatusCode(statusCodeList, 203, "Non-Authoritative Information", "非授权信息");
        addStatusCode(statusCodeList, 204, "No Content", "无内容");
        addStatusCode(statusCodeList, 205, "Reset Content", "重置内容");
        addStatusCode(statusCodeList, 206, "Partial Content", "部分内容");
        addStatusCode(statusCodeList, 207, "Multi-Status", "多状态");
        addStatusCode(statusCodeList, 208, "Already Reported", "已经报告");
        addStatusCode(statusCodeList, 226, "IM Used", "IM使用");

        // 3xx 重定向
        addStatusCode(statusCodeList, 300, "Multiple Choices", "多种选择");
        addStatusCode(statusCodeList, 301, "Moved Permanently", "永久移动");
        addStatusCode(statusCodeList, 302, "Found", "临时移动");
        addStatusCode(statusCodeList, 303, "See Other", "查看其他位置");
        addStatusCode(statusCodeList, 304, "Not Modified", "未修改");
        addStatusCode(statusCodeList, 305, "Use Proxy", "使用代理");
        addStatusCode(statusCodeList, 307, "Temporary Redirect", "临时重定向");
        addStatusCode(statusCodeList, 308, "Permanent Redirect", "永久重定向");

        // 4xx 客户端错误
        addStatusCode(statusCodeList, 400, "Bad Request", "错误请求");
        addStatusCode(statusCodeList, 401, "Unauthorized", "未授权");
        addStatusCode(statusCodeList, 402, "Payment Required", "需要付款");
        addStatusCode(statusCodeList, 403, "Forbidden", "禁止访问");
        addStatusCode(statusCodeList, 404, "Not Found", "未找到");
        addStatusCode(statusCodeList, 405, "Method Not Allowed", "方法不允许");
        addStatusCode(statusCodeList, 406, "Not Acceptable", "不可接受");
        addStatusCode(statusCodeList, 407, "Proxy Authentication Required", "需要代理身份验证");
        addStatusCode(statusCodeList, 408, "Request Timeout", "请求超时");
        addStatusCode(statusCodeList, 409, "Conflict", "冲突");
        addStatusCode(statusCodeList, 410, "Gone", "消失");
        addStatusCode(statusCodeList, 411, "Length Required", "需要长度");
        addStatusCode(statusCodeList, 412, "Precondition Failed", "前提条件失败");
        addStatusCode(statusCodeList, 413, "Payload Too Large", "负载过大");
        addStatusCode(statusCodeList, 414, "URI Too Long", "URI过长");
        addStatusCode(statusCodeList, 415, "Unsupported Media Type", "不支持的媒体类型");
        addStatusCode(statusCodeList, 416, "Range Not Satisfiable", "范围不可满足");
        addStatusCode(statusCodeList, 417, "Expectation Failed", "期望失败");
        addStatusCode(statusCodeList, 418, "I'm a teapot", "我是茶壶");
        addStatusCode(statusCodeList, 421, "Misdirected Request", "错误导向请求");
        addStatusCode(statusCodeList, 422, "Unprocessable Entity", "无法处理的实体");
        addStatusCode(statusCodeList, 423, "Locked", "锁定");
        addStatusCode(statusCodeList, 424, "Failed Dependency", "依赖失败");
        addStatusCode(statusCodeList, 426, "Upgrade Required", "需要升级");
        addStatusCode(statusCodeList, 428, "Precondition Required", "需要前提条件");
        addStatusCode(statusCodeList, 429, "Too Many Requests", "请求过多");
        addStatusCode(statusCodeList, 431, "Request Header Fields Too Large", "请求头字段过大");
        addStatusCode(statusCodeList, 451, "Unavailable For Legal Reasons", "因法律原因不可用");

        // 5xx 服务器端错误
        addStatusCode(statusCodeList, 500, "Internal Server Error", "内部服务器错误");
        addStatusCode(statusCodeList, 501, "Not Implemented", "未实现");
        addStatusCode(statusCodeList, 502, "Bad Gateway", "错误网关");
        addStatusCode(statusCodeList, 503, "Service Unavailable", "服务不可用");
        addStatusCode(statusCodeList, 504, "Gateway Timeout", "网关超时");
        addStatusCode(statusCodeList, 505, "HTTP Version Not Supported", "不支持的HTTP版本");
        addStatusCode(statusCodeList, 506, "Variant Also Negotiates", "变体也协商");
        addStatusCode(statusCodeList, 507, "Insufficient Storage", "存储空间不足");
        addStatusCode(statusCodeList, 508, "Loop Detected", "检测到循环");
        addStatusCode(statusCodeList, 510, "Not Extended", "未扩展");
        addStatusCode(statusCodeList, 511, "Network Authentication Required", "需要网络身份验证");

        // 转换为二维数组
        Object[][] httpStatusCodeData = statusCodeList.toArray(new Object[0][]);

        // 创建表格
        JTable table = createStyledTable(httpStatusCodeData, new String[]{"状态码", "英文描述", "中文描述"});

        // 添加滚动面板
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(800, 400));

        // 组装界面
        add(titlePanel, BorderLayout.NORTH);
        add(infoPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);
    }

    /**
     * 添加一个状态码到列表中
     * @param list 状态码列表
     * @param code 状态码
     * @param englishDescription 英文描述
     * @param chineseDescription 中文描述
     */
    private void addStatusCode(List<Object[]> list, int code, String englishDescription, String chineseDescription) {
        list.add(new Object[]{String.valueOf(code), englishDescription, chineseDescription});
    }

    /**
     * 创建样式统一的表格
     * @param data 数据
     * @param columnNames 列名
     * @return 样式统一的JTable
     */
    private JTable createStyledTable(Object[][] data, String[] columnNames) {
        JTable table = new JTable(data, columnNames);

        // 设置字体以支持中文和特殊字符
        Font font;
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        if (isFontAvailable(ge, "微软雅黑")) {
            font = new Font("微软雅黑", Font.PLAIN, 14);
        } else if (isFontAvailable(ge, "宋体")) {
            font = new Font("宋体", Font.PLAIN, 14);
        } else {
            font = new Font("Arial", Font.PLAIN, 14); // 默认字体
        }

        table.setRowHeight(25);
        table.setFont(font);
        table.getTableHeader().setFont(new Font("微软雅黑", Font.BOLD, 14));

        // 设置列宽
        for (int i = 0; i < table.getColumnCount(); i++) {
            int columnWidth = 150;
            if (i == 0) columnWidth = 100;  // 状态码列窄一些
            if (i == 2) columnWidth = 300;  // 中文描述列宽一些
            table.getColumnModel().getColumn(i).setPreferredWidth(columnWidth);
        }

        return table;
    }

    /**
     * 检查系统是否支持指定字体
     * @param ge GraphicsEnvironment 对象
     * @param fontName 要检查的字体名称
     * @return 如果支持返回 true，否则返回 false
     */
    private boolean isFontAvailable(GraphicsEnvironment ge, String fontName) {
        for (String name : ge.getAvailableFontFamilyNames()) {
            if (name.equals(fontName)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        // 测试用的主方法
        JFrame frame = new JFrame("HTTP状态码查询工具");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().add(new HttpStatusCodeTool());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
