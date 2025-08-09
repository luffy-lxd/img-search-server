package com.iflytek.third.img_ai_search;

import com.iflytek.third.img_ai_search.mcp.SqlTools;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ImgAiSearchApplication {

    public static void main(String[] args) {
        SpringApplication.run(ImgAiSearchApplication.class, args);
    }


    @Bean
    ToolCallbackProvider authorTools() {
        return MethodToolCallbackProvider
                .builder()
                .toolObjects(new SqlTools())
                .build();
    }


}
