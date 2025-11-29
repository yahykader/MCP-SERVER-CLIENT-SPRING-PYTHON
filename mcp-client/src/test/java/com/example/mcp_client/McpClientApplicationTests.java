package com.example.mcp_client;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "spring.ai.mcp.client.stdio.enabled=false"
})
class McpClientApplicationTests {

}
