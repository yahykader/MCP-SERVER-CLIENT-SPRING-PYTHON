package com.example.mcp_client.controllers;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.mcp_client.AgentAI.AgentAI;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@CrossOrigin({"*"})
public class AgenticController {

    private AgentAI agentAI;

    public AgenticController(AgentAI agentAI) {
        this.agentAI = agentAI;
    }

    @ GetMapping(
            value = {"/ask"},
            produces = {"text/plain"}
    )
    public String askLLM(@RequestParam(defaultValue = "Hello") String query) {
        return this.agentAI.askLLM(query);
    }

}