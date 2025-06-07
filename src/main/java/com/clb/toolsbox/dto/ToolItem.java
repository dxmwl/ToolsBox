package com.clb.toolsbox.dto;

/**
 * author : 常利兵
 * github : <a href="https://github.com/dxmwl">github</a>
 * time   : 2025/6/7 17:17
 * file   : null.java
 * desc   :
 */
public class ToolItem {
    private Integer toolsId;
    private String name;
    private String description;

    public ToolItem(Integer toolsId, String name, String description) {
        this.toolsId = toolsId;
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return name;
    }

    public Integer getToolsId() {
        return toolsId;
    }

    public void setToolsId(Integer toolsId) {
        this.toolsId = toolsId;
    }
}
