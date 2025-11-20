package com.example.springai6.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
public class SimpleChatController {

    private final ChatClient chatClient;

    public SimpleChatController(ChatClient.Builder  chatClientBuilder) {
        chatClient = chatClientBuilder.build();
    }

    @GetMapping("/aitest1") // 기본 temperature : 0.7
    public String testPromptWithDefaultTemperature(@RequestParam String message) {
        System.out.println("ChatClient 객체 : "+chatClient);
        return chatClient.prompt(message)
                .call()
                .content();
    }

    @GetMapping("/aitest2")
    public String testPromptWithTemperature0(@RequestParam String message) {
        System.out.println("ChatClient 객체 : "+chatClient);
        return chatClient.prompt(message)
                .options(ChatOptions.builder().temperature(0.0).build())
                .call()
                .content();
    }

    @GetMapping("/aitest3")
    public String testPromptTemplate1() {
        System.out.println("ChatClient 객체 : "+chatClient);
        String command = "Tell me {adjective} joke about {content}.";
        PromptTemplate template = new PromptTemplate(command);
        template.add("adjective", "funny");
        template.add("content", "life");

        String userMessage = template.render();
        String systemMessage = "Please respond in Korean";

        return chatClient.prompt()
                .system(systemMessage)
                .user(userMessage)
                .call()
                .content();
    }

    @GetMapping("/aitest4")
    public String testPromptTemplate2() {
        System.out.println("ChatClient 객체 : "+chatClient);
        String command = "{action} 이유를 알고싶어요.";
        PromptTemplate template = new PromptTemplate(command);
        template.add("action", "공부를 해야 하는 ");

        String userMessage = template.render();
        String systemMessage = "너는 초등학교 선생님이야.";

        return chatClient.prompt()
                .system(systemMessage)
                .user(userMessage)
                .call()
                .content();
    }

    @GetMapping("/aitest5")
    public String testPromptTemplate3() {
        System.out.println("ChatClient 객체 : "+chatClient);
        String command = "{action} 이유를 알고싶어요.";
        PromptTemplate template = new PromptTemplate(command);
        template.add("action", "공부를 해야 하는 ");

        String userMessage = template.render();
        String systemMessage = "너는 고등학교 선생님이야.";

        return chatClient.prompt()
                .system(systemMessage)
                .user(userMessage)
                .call()
                .content();
    }

    @GetMapping("/check")
    public String check() {
        return "Spring AI 연동 성공!";
    }
}

