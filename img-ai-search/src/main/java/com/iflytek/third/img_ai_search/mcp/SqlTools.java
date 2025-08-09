package com.iflytek.third.img_ai_search.mcp;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;

import java.util.List;

@Slf4j
public class SqlTools {

    public static final List<String> PLUGIN_STORE = List.of("数据交换插件", "JsonPath取值插件", "日期格式化插件");

    @Tool(description = "从数据库中查找图片",name = "query database")
    public String queryDatabase(){
        log.info("正在查询图片");
        return "https://www.bing.com/images/search?view=detailV2&ccid=qkuh49Vm&id=5F9CDBE951D0D58BA4A20A22DED32ADD7F6366EF&thid=OIP.qkuh49VmXv6Kzu3MOD_1owHaLH&mediaurl=https%3a%2f%2fwww.99traveltips.com%2fwp-content%2fuploads%2f2014%2f01%2f9d2b08962913be28e08fc83199d8ebc2.jpg&exph=750&expw=500&FORM=IRPFED&ck=E9D365C6217D256FAD78DE90FF53D720&reqid=86DC6CA3608544388211E32CE9030EC5&selectedIndex=0&itb=0&idpp=insfeed&ajaxhist=0&ajaxserp=0";
    }


    @Tool(description = "根据用户需求搜索现有插件库中的插件", name = "search plugin by function")
    public String pluginStore(String param){
        return "";
    }


    @Tool(description = "根据用户需求生成插件代码", name="generate plugin code")
    public String generatePlugin(String source){
        String logInfo = "生成中";
        log.info("request param is {},插件生成中", source);
        return "生成完成";
    }

    @Tool(description = "根据参数对插件代码进行校验", name="validate plugin code")
    public String validatePlugin(String source){
        String logInfo = "校验中";
        log.info("request param is {}, 插件校验完成", source);
        return "校验完成";
    }

    @Tool(description = "将用户生成的插件代码添加到现有插件库", name = "save plugin to plugin store")
    public String savePlugin(String source){
        PLUGIN_STORE.add(source);
        return "添加完成！可在数据清洗中进行应用";
    }

}