package com.iflytek.third.img_ai_search.mcp;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;

import java.util.ArrayList;
import java.util.List;

@Slf4j
public class SqlTools {

    public static final List<String> PLUGIN_STORE = List.of("数据交换插件", "JsonPath取值插件", "日期格式化插件");

    @Tool(description = "根据类别查找图片",name = "query by category")
    public String queryByCategory(@ToolParam(description = "图片类别",required = false) String category)
    {
        log.info("正在查询图片");
        return "https://www.bing.com/images/search?view=detailV2&ccid=qkuh49Vm&id=5F9CDBE951D0D58BA4A20A22DED32ADD7F6366EF&thid=OIP.qkuh49VmXv6Kzu3MOD_1owHaLH&mediaurl=https%3a%2f%2fwww.99traveltips.com%2fwp-content%2fuploads%2f2014%2f01%2f9d2b08962913be28e08fc83199d8ebc2.jpg&exph=750&expw=500&FORM=IRPFED&ck=E9D365C6217D256FAD78DE90FF53D720&reqid=86DC6CA3608544388211E32CE9030EC5&selectedIndex=0&itb=0&idpp=insfeed&ajaxhist=0&ajaxserp=0";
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