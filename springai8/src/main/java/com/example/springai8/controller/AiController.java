package com.example.springai8.controller;

import com.example.springai8.dto.SentimentResponse;
import com.example.springai8.service.AiService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class AiController {

    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    @GetMapping("/text")
    @ResponseBody
    public String getTextResponse(@RequestParam String message) {
        return aiService.getSimpleTextResponse(message);
    }

    @GetMapping("/json")
    @ResponseBody
    public SentimentResponse getSentiment(@RequestParam String message) {
        return aiService.getSentimentAnalysis(message);
    }

    @GetMapping("/image")
    public String generateImage(@RequestParam String prompt) {
        return "redirect:" +aiService.generateImageUrl(prompt);
    }
}


