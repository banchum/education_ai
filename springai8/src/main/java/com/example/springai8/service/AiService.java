package com.example.springai8.service;

import com.example.springai8.dto.SentimentResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.image.ImageModel;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.stereotype.Service;

@Service
public class AiService {

    private final ChatClient chatClient;
    private final ImageModel imageModel;

    public AiService(ChatClient.Builder builder, ImageModel imageModel) {
        chatClient = builder.build();
        this.imageModel = imageModel;
    }
    // 단순 텍스트 응답
    public String getSimpleTextResponse(String input) {
        return chatClient.prompt()
                .user(input)
                .call()
                .content();
    }
    // 객체 형태로 응답 받고 매핑
    public SentimentResponse getSentimentAnalysis(String input) {
        String prompt = "Analyze the sentiment of this sentence and respond with enum POSITIVE, NEUTRAL or NEGATIVE and a reason: " + input;
        return chatClient.prompt()
                .user(prompt)
                .call()
                .entity(SentimentResponse.class);
    }
    public String generateImageUrl(String description) {
        ImageResponse response = imageModel.call(new ImagePrompt(description));
        return response.getResult().getOutput().getUrl();
    }
}