package com.example.springai5.controller;

import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
public class SimpleChatController {

    private final ChatModel model;

    public SimpleChatController(ChatModel openaiModel) {
        this.model = openaiModel;
    }

    @GetMapping("/aitest1") // 기본 temperature : 0.7
    public String testPromptWithDefaultTemperature(@RequestParam String message) {
        return model.call(message);
    }

    @GetMapping("/aitest2")
    public String testPromptWithTemperature0(@RequestParam String message) {
        Prompt prompt = new Prompt(message, ChatOptions.builder().temperature(0.0).build());
        return model.call(prompt).getResult().getOutput().getText();
    }

    @GetMapping("/aitest3")
    public String testPromptTemplate1() {
        String command = "Tell me {adjective} joke about {content}.";
        PromptTemplate template = new PromptTemplate(command);
        template.add("adjective", "funny");
        template.add("content", "life");

        String message = template.render();           // "Tell me a funny joke about life."
        Message userMessage = new UserMessage(message);
        Message systemMessage = new SystemMessage("Please respond in Korean");

        Prompt prompt = new Prompt(java.util.List.of(systemMessage, userMessage));
        String response = model.call(prompt).getResult().getOutput().getText();
        return response;
    }

    @GetMapping("/aitest4")
    public String testPromptTemplate2() {
        String command = "{action} 이유를 알고싶어요.";
        PromptTemplate template = new PromptTemplate(command);
        template.add("action", "공부를 해야 하는 ");

        String message = template.render();
        Message userMessage = new UserMessage(message);
        Message systemMessage = new SystemMessage("너는 초등학교 선생님이야.");

        Prompt prompt = new Prompt(java.util.List.of(systemMessage, userMessage));
        String response = model.call(prompt).getResult().getOutput().getText();
        return response;
    }

    @GetMapping("/aitest5")
    public String testPromptTemplate3() {
        String command = "{action} 이유를 알고싶어요.";
        PromptTemplate template = new PromptTemplate(command);
        template.add("action", "공부를 해야 하는 ");

        String message = template.render();
        Message userMessage = new UserMessage(message);
        Message systemMessage = new SystemMessage("너는 고등학교 선생님이야.");

        Prompt prompt = new Prompt(java.util.List.of(systemMessage, userMessage));
        String response = model.call(prompt).getResult().getOutput().getText();
        return response;
    }

    @GetMapping("/check")
    public String check() {
        return "Spring AI 연동 성공!";
    }
}

