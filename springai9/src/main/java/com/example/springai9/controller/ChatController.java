package com.example.springai9.controller;

import com.example.springai9.entiry.Answer;
import com.example.springai9.entiry.Movie;
import com.example.springai9.service.ChatService;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class ChatController {

    private final ChatService chatService;
    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

   @GetMapping("/chatstring")
   public String chatmessage(@RequestParam("message") String message){
       return chatService.chatmessage(message);
   }

   @GetMapping("/chatresponse")
   public ChatResponse chatresponse(@RequestParam("message")String message){
       return chatService.chatjson(message);
   }

   @GetMapping("/chatobject")
    public Answer chatobject(@RequestParam("message")String message){
        return chatService.chatobject(message);
   }

   @GetMapping("/recipe")
    public Answer recipe(String foodName, String question){
         return chatService.recipe(foodName, question);
   }

   @GetMapping("/chatlist")
    public List<String> chatlist(String message){
          return chatService.chatlist(message);
   }

    @GetMapping("/chatmap")
    public Map<String, String> chatmap(String message){
        return chatService.chatmap(message);
    }

    @GetMapping("/chatmovie")
    public List<Movie> chatmovie(String directorName){
           return chatService.chatmovie(directorName);
    }

    @GetMapping("/chatplace")
    public String chatplace(String tone, String message){
        return chatService.chatplace(tone, message);
    }
}
