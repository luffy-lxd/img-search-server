package com.iflytek.third.img_ai_search;

import com.iflytek.third.img_ai_search.mcp.SqlTools;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@MapperScan("com.iflytek.third.img_ai_search.mapper")
public class ImgAiSearchApplication {

    @Autowired
    private SqlTools sqlTools;
    public static void main(String[] args) {
        SpringApplication.run(ImgAiSearchApplication.class, args);
    }


    @Bean
    ToolCallbackProvider authorTools() {
        return MethodToolCallbackProvider
                .builder()
                .toolObjects(sqlTools)
                .build();
    }


}
