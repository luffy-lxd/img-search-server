package com.iflytek.third.img_ai_search.mcp;
import com.iflytek.third.img_ai_search.mapper.ImageMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Component
public class SqlTools {
    @Autowired
    private  ImageMapper imageMapper;

    public SqlTools(ImageMapper imageMapper) {
        this.imageMapper = imageMapper;
    }

    public static final List<String> PLUGIN_STORE = List.of("数据交换插件", "JsonPath取值插件", "日期格式化插件");

    @Tool(description = "根据标签查找图片",name = "query by label")
    public List<String> queryByCategory(@ToolParam(description = "图片的标签",required = false) String label)
    {
        log.info("正在查询图片");
        List<String> urls = new ArrayList<>();
        urls =  imageMapper.selectUrlsByDescriptionKeyword(label);
        return urls;
    }
    @Tool(description = "根据大小查找图片",name = "query by size")
    public List<String> queryBySize(@ToolParam(description = "图片大小",required = false) String size){
        return  new ArrayList<>();
    }

    @Tool(description = "根据类型查找图片",name = "query by type")
    public String queryByType(@ToolParam(description = "图片类型",required = false) String type){
        return "";
    }

    @Tool(description = "根据名称查找图片",name = "query by name")
    public String queryByName(@ToolParam(description = "图片名称",required = false) String name){
        return "";
    }
    @Tool(description = "根据名称和大小查找图片",name = "query by name and size")
    public String queryByName(@ToolParam(description = "图片名称",required = false) String name,
                              @ToolParam(description = "图片大小",required = false) String size){
        return "";
    }

}