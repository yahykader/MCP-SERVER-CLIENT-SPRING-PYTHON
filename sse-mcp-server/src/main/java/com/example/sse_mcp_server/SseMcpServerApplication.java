package com.example.sse_mcp_server;

import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.example.sse_mcp_server.tools.StockToolsService;

@SpringBootApplication
public class SseMcpServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SseMcpServerApplication.class, args);
	}

    @Bean
    public MethodToolCallbackProvider getMethodToolCallbackProvider() {
        return  MethodToolCallbackProvider.builder()
                .toolObjects(new StockToolsService())
                .build();
    }

}
