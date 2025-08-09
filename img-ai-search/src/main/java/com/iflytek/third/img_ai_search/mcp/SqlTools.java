package com.iflytek.third.img_ai_search.mcp;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;

import java.util.List;

@Slf4j
public class SqlTools {

    public static final List<String> PLUGIN_STORE = List.of("数据交换插件", "JsonPath取值插件", "日期格式化插件");

    @Tool(description = "列出现有插件库中的所有插件",name = "list all plugins")
    public List<String> listPluginStore(){
        return PLUGIN_STORE;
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
