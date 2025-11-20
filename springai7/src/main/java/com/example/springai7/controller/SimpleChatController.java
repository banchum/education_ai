package com.example.springai7.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SimpleChatController {

    private final ChatClient chatClient;
    private final ChatMemory chatMemory;

    public SimpleChatController(ChatClient.Builder  chatClientBuilder, ChatMemory chatMemory) {
        chatClient = chatClientBuilder
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .build();
        this.chatMemory = chatMemory;
    }

    @GetMapping("/memtest")
    public String testPromptWithDefaultTemperature(@RequestParam String conid, @RequestParam String message) {
        printChatMemoryContents(conid);
        return chatClient.prompt()
                .user(message)
                .advisors(advisor -> advisor.param(ChatMemory.CONVERSATION_ID, conid))
                .call()
                .content();
    }

    public void printChatMemoryContents(String conversationId) {
        List<Message> messages = chatMemory.get(conversationId);

        System.out.println("=== ChatMemory Contents ===");
        for (Message message : messages) {
            System.out.println("Role: " + message.getMessageType().getValue());
            System.out.println("Content: " + message.getText());
            System.out.println("---".repeat(10));
        }
        System.out.println("***".repeat(20));
    }
}

