package com.example.mcp_client.controllers;

import com.example.mcp_client.AgentAI.AgentAI;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@CrossOrigin("*")
public class ChatController {
    private final AgentAI agentAI;

    public ChatController(AgentAI agentAI) {
        this.agentAI = agentAI;
    }

    @GetMapping("/")
    public String chatPage() {
        return "chat";
    }

    @PostMapping("/chat/send")
    @ResponseBody
    public String sendMessage(@RequestParam String message) {
        return agentAI.askLLM(message);
    }
}