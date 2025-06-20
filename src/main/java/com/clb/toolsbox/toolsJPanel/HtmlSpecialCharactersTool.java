package com.clb.toolsbox.toolsJPanel;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * author : 常利兵
 * github : <a href="https://github.com/dxmwl">github</a>
 * time   : 2025/6/20 23:17
 * file   : HtmlSpecialCharactersTool.java
 * desc   : HTML特殊字符对照表工具（增强版）
 */
public class HtmlSpecialCharactersTool extends JPanel {
    public HtmlSpecialCharactersTool() {
        setLayout(new BorderLayout(10, 10));
        initializeUI();
    }

    private void initializeUI() {
        // 创建标题面板
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel titleLabel = new JLabel("HTML 特殊字符对照表（完整版）");
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 18));
        titlePanel.add(titleLabel);

        // 创建说明面板
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextArea infoArea = new JTextArea(3, 60);
        infoArea.setText("提示: 该表格列出了完整的HTML特殊字符及其对应的HTML实体。\n这些实体可用于在HTML中显示保留字符或特殊符号。\n例如，要显示小于号(<)，应使用其对应的HTML实体(&lt;)。\n滚动条可查看全部内容");
        infoArea.setLineWrap(true);
        infoArea.setWrapStyleWord(true);
        infoArea.setEditable(false);
        infoArea.setBackground(getBackground());
        infoPanel.add(infoArea);

        // 创建HTML特殊字符数据模型（增加更多示例）
        List<Object[]> entitiesList = new ArrayList<>();

        // 基本字符
        addEntity(entitiesList, "<", "&lt;", "HTML开始标签符号");
        addEntity(entitiesList, ">", "&gt;", "HTML结束标签符号");
        addEntity(entitiesList, "&", "&amp;", "HTML实体引用符号");
        addEntity(entitiesList, "\"", "&quot;", "双引号");
        addEntity(entitiesList, "'", "&#39;", "单引号");

        // 货币符号
        addEntity(entitiesList, "¢", "&cent;", "分");
        addEntity(entitiesList, "£", "&pound;", "英镑");
        addEntity(entitiesList, "¥", "&yen;", "日元/人民币");
        addEntity(entitiesList, "€", "&euro;", "欧元");
        addEntity(entitiesList, "₣", "&franc;", "法郎");
        addEntity(entitiesList, "₤", "&lira;", "里拉");
        addEntity(entitiesList, "¤", "&circ;", "通用货币符号");
        addEntity(entitiesList, "฿", "&thinsp;", "泰铢");

        // 版权与商标
        addEntity(entitiesList, "©", "&copy;", "版权");
        addEntity(entitiesList, "®", "&reg;", "注册商标");
        addEntity(entitiesList, "™", "&#8482;", "商标");
        addEntity(entitiesList, "℠", "&#8480;", "服务商标");
        addEntity(entitiesList, "℗", "&#8471;", "录音版权");

        // 标点符号
        addEntity(entitiesList, "§", "&sect;", "章节符号");
        addEntity(entitiesList, "¶", "&para;", "段落标记");
        addEntity(entitiesList, "•", "&bull;", "项目符号");
        addEntity(entitiesList, "·", "&middot;", "中间点");
        addEntity(entitiesList, "…", "&hellip;", "省略号");
        addEntity(entitiesList, "—", "&mdash;", "长破折号");
        addEntity(entitiesList, "–", "&ndash;", "短破折号");
        addEntity(entitiesList, "‗", "&lowbar;", "下划线");
        addEntity(entitiesList, "†", "&dagger;", "脚注符号");
        addEntity(entitiesList, "‡", "&Dagger;", "双剑号");
        addEntity(entitiesList, "°", "&deg;", "度数符号");
        addEntity(entitiesList, "¿", "&iquest;", "反向问号");
        addEntity(entitiesList, "¡", "&iexcl;", "反向感叹号");
        addEntity(entitiesList, "«", "&laquo;", "左书名号");
        addEntity(entitiesList, "»", "&raquo;", "右书名号");
        addEntity(entitiesList, "‚", "&sbquo;", "低单引号");
        addEntity(entitiesList, "„", "&bdquo;", "低双引号");
        addEntity(entitiesList, "‰", "&permil;", "千分号");
        addEntity(entitiesList, "‱", "&pertenk;", "万分号");
        addEntity(entitiesList, "′", "&prime;", "分符号");
        addEntity(entitiesList, "″", "&Prime;", "秒符号");

        // 数学符号
        addEntity(entitiesList, "±", "&plusmn;", "正负号");
        addEntity(entitiesList, "×", "&times;", "乘号");
        addEntity(entitiesList, "÷", "&divide;", "除号");
        addEntity(entitiesList, "≠", "&ne;", "不等于");
        addEntity(entitiesList, "≈", "&asymp;", "约等于");
        addEntity(entitiesList, "≡", "&equiv;", "恒等于");
        addEntity(entitiesList, "≤", "&le;", "小于等于");
        addEntity(entitiesList, "≥", "&ge;", "大于等于");
        addEntity(entitiesList, "¬", "&not;", "逻辑非");
        addEntity(entitiesList, "∧", "&and;", "逻辑与");
        addEntity(entitiesList, "∨", "&or;", "逻辑或");
        addEntity(entitiesList, "∫", "&int;", "积分符号");
        addEntity(entitiesList, "∑", "&sum;", "求和符号");
        addEntity(entitiesList, "∏", "&prod;", "乘积符号");
        addEntity(entitiesList, "√", "&radic;", "平方根");
        addEntity(entitiesList, "∞", "&infin;", "无限符号");
        addEntity(entitiesList, "∠", "&ang;", "角度符号");
        addEntity(entitiesList, "∇", "&nabla;", "倒三角");
        addEntity(entitiesList, "∂", "&part;", "偏微分");
        addEntity(entitiesList, "∀", "&forall;", "全称量词");
        addEntity(entitiesList, "∃", "&exist;", "存在量词");
        addEntity(entitiesList, "∅", "&empty;", "空集");
        addEntity(entitiesList, "∈", "&isin;", "属于");
        addEntity(entitiesList, "∉", "&notin;", "不属于");
        addEntity(entitiesList, "∋", "&ni;", "包含");
        addEntity(entitiesList, "⊂", "&sub;", "子集");
        addEntity(entitiesList, "⊃", "&sup;", "超集");
        addEntity(entitiesList, "⊄", "&nsub;", "非子集");
        addEntity(entitiesList, "⊆", "&sube;", "子集或等于");
        addEntity(entitiesList, "⊇", "&supe;", "超集或等于");
        addEntity(entitiesList, "⊕", "&oplus;", "圆圈加");
        addEntity(entitiesList, "⊗", "&otimes;", "圆圈乘");
        addEntity(entitiesList, "⊥", "&perp;", "垂直");
        addEntity(entitiesList, "⋅", "&sdot;", "点乘");

        // 希腊字母
        addEntity(entitiesList, "Α", "&Alpha;", "大写阿尔法");
        addEntity(entitiesList, "α", "&alpha;", "小写阿尔法");
        addEntity(entitiesList, "Β", "&Beta;", "大写贝塔");
        addEntity(entitiesList, "β", "&beta;", "小写贝塔");
        addEntity(entitiesList, "Γ", "&Gamma;", "大写伽马");
        addEntity(entitiesList, "γ", "&gamma;", "小写伽马");
        addEntity(entitiesList, "Δ", "&Delta;", "大写德尔塔");
        addEntity(entitiesList, "δ", "&delta;", "小写德尔塔");
        addEntity(entitiesList, "Ε", "&Epsilon;", "大写伊普西龙");
        addEntity(entitiesList, "ε", "&epsilon;", "小写伊普西龙");
        addEntity(entitiesList, "Ζ", "&Zeta;", "大写泽塔");
        addEntity(entitiesList, "ζ", "&zeta;", "小写泽塔");
        addEntity(entitiesList, "Η", "&Eta;", "大写伊塔");
        addEntity(entitiesList, "η", "&eta;", "小写伊塔");
        addEntity(entitiesList, "Θ", "&Theta;", "大写西塔");
        addEntity(entitiesList, "θ", "&theta;", "小写西塔");
        addEntity(entitiesList, "Ι", "&Iota;", "大写约塔");
        addEntity(entitiesList, "ι", "&iota;", "小写约塔");
        addEntity(entitiesList, "Κ", "&Kappa;", "大写卡帕");
        addEntity(entitiesList, "κ", "&kappa;", "小写卡帕");
        addEntity(entitiesList, "Λ", "&Lambda;", "大写兰姆达");
        addEntity(entitiesList, "λ", "&lambda;", "小写兰姆达");
        addEntity(entitiesList, "Μ", "&Mu;", "大写缪");
        addEntity(entitiesList, "μ", "&mu;", "小写缪");
        addEntity(entitiesList, "Ν", "&Nu;", "大写纽");
        addEntity(entitiesList, "ν", "&nu;", "小写纽");
        addEntity(entitiesList, "Ξ", "&Xi;", "大写克西");
        addEntity(entitiesList, "ξ", "&xi;", "小写克西");
        addEntity(entitiesList, "Ο", "&Omicron;", "大写奥密克戎");
        addEntity(entitiesList, "ο", "&omicron;", "小写奥密克戎");
        addEntity(entitiesList, "Π", "&Pi;", "大写派");
        addEntity(entitiesList, "π", "&pi;", "小写派");
        addEntity(entitiesList, "Ρ", "&Rho;", "大写柔");
        addEntity(entitiesList, "ρ", "&rho;", "小写柔");
        addEntity(entitiesList, "Σ", "&Sigma;", "大写西格玛");
        addEntity(entitiesList, "σ", "&sigma;", "小写西格玛");
        addEntity(entitiesList, "Τ", "&Tau;", "大写陶");
        addEntity(entitiesList, "τ", "&tau;", "小写陶");
        addEntity(entitiesList, "Υ", "&Upsilon;", "大写尤普西龙");
        addEntity(entitiesList, "υ", "&upsilon;", "小写尤普西龙");
        addEntity(entitiesList, "Φ", "&Phi;", "大写斐");
        addEntity(entitiesList, "φ", "&phi;", "小写斐");
        addEntity(entitiesList, "Χ", "&Chi;", "大写卡伊");
        addEntity(entitiesList, "χ", "&chi;", "小写卡伊");
        addEntity(entitiesList, "Ψ", "&Psi;", "大写普赛");
        addEntity(entitiesList, "ψ", "&psi;", "小写普赛");
        addEntity(entitiesList, "Ω", "&Omega;", "大写欧米伽");
        addEntity(entitiesList, "ω", "&omega;", "小写欧米伽");

        // 其他常用符号
        addEntity(entitiesList, "♠", "&spades;", "黑桃");
        addEntity(entitiesList, "♣", "&clubs;", "梅花");
        addEntity(entitiesList, "♥", "&hearts;", "红心");
        addEntity(entitiesList, "♦", "&diams;", "方块");
        addEntity(entitiesList, "♂", "&#9794;", "男性");
        addEntity(entitiesList, "♀", "&#9792;", "女性");
        addEntity(entitiesList, "☀", "&#9728;", "太阳");
        addEntity(entitiesList, "☁", "&#9729;", "云");
        addEntity(entitiesList, "☂", "&#9730;", "伞");
        addEntity(entitiesList, "☃", "&#9731;", "雪人");
        addEntity(entitiesList, "☎", "&#9742;", "电话");
        addEntity(entitiesList, "☺", "&#9786;", "笑脸");
        addEntity(entitiesList, "☻", "&#9787;", "微笑脸");
        addEntity(entitiesList, "♞", "&#9822;", "国际象棋骑士");
        addEntity(entitiesList, "♟", "&#9817;", "国际象棋兵");
        addEntity(entitiesList, "⚽", "&#9752;", "足球");
        addEntity(entitiesList, "⚾", "&#9753;", "棒球");
        addEntity(entitiesList, "⛳", "&#9875;", "高尔夫旗杆");
        addEntity(entitiesList, "⛵", "&#9873;", "帆船");
        addEntity(entitiesList, "⛄", "&#9732;", "雪人头");
        addEntity(entitiesList, "❤", "&#10084;", "爱心");

        // 转换为二维数组
        Object[][] htmlEntitiesData = entitiesList.toArray(new Object[0][]);

        // 创建表格
        JTable table = createStyledTable(htmlEntitiesData, new String[]{"原始字符", "HTML Entity", "描述"});

        // 添加滚动面板
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(600, 400));

        // 组装界面
        add(titlePanel, BorderLayout.NORTH);
        add(infoPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);
    }

    /**
     * 添加一个实体到列表中
     * @param list 实体列表
     * @param character 原始字符
     * @param entity HTML实体
     * @param description 描述
     */
    private void addEntity(List<Object[]> list, String character, String entity, String description) {
        list.add(new Object[]{character, entity, description});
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
//        Font font;
//        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
//        if (isFontAvailable(ge, "微软雅黑")) {
//            font = new Font("微软雅黑", Font.PLAIN, 14);
//        } else if (isFontAvailable(ge, "宋体")) {
//            font = new Font("宋体", Font.PLAIN, 14);
//        } else {
//            font = new Font("Arial", Font.PLAIN, 14); // 默认字体
//        }

        table.setRowHeight(25);
//        table.setFont(font);
//        table.getTableHeader().setFont(new Font("微软雅黑", Font.BOLD, 14));

        // 设置列宽
        for (int i = 0; i < table.getColumnCount(); i++) {
            int columnWidth = 150;
            if (i == 1) columnWidth = 200;
            if (i == 2) columnWidth = 300;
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
        JFrame frame = new JFrame("HTML特殊字符对照表");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().add(new HtmlSpecialCharactersTool());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
