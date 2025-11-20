package com.example.springai9.service;

import com.example.springai9.entiry.Answer;
import com.example.springai9.entiry.Movie;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.converter.ListOutputConverter;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.convert.support.DefaultConversionService;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

@Service
public class ChatService {

    private final ChatClient chatClient;
    String system_prompt;
    public ChatService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
        ClassPathResource resource = new ClassPathResource("prompt.txt");
        try {
            Path path = resource.getFile().toPath();
            system_prompt = Files.readString(path, StandardCharsets.UTF_8);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String chatmessage(String message) {
        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }

    public ChatResponse chatjson(String message) {
        return chatClient.prompt()
                .user(message)
                .call()
                .chatResponse();
    }

    public Answer chatobject(String message) {
         return chatClient.prompt()
                 .user(message)
                 .call()
                 .entity(Answer.class);
    }

    private final String recipeTemplate= """
           Answer for {foodName} for {question} ?
           """;

    public Answer recipe(String foodName, String question) {
          return chatClient.prompt()
                  .user(userSpec->userSpec.text(recipeTemplate)
                          .param("foodName", foodName)
                          .param("question", question)
                  )
                  .call()
                  .entity(Answer.class);
    }

    public List<String> chatlist(String message) {
        return chatClient.prompt()
                .user(message)
                .call()
                .entity(new ListOutputConverter(new DefaultConversionService()));
    }

    public Map<String, String> chatmap(String message) {
         return chatClient.prompt()
                 .user(message)
                 .call()
                 .entity(new ParameterizedTypeReference<Map<String, String>>(){ });
    }

    public List<Movie> chatmovie(String directorName) {
        String template= """
                            "Generate a list of movies directed by {directorName}. If the director is unknown, return null.
                             한국 영화는 한글로 표기해줘.
                              Each movie should include a title and release year. {format}"
                """;
        List<Movie> movieList=chatClient.prompt()
                .user(userSpec->userSpec.text(template)
                        .param("directorName", directorName)
                        .param("format", "json")
                )
                .call()
                .entity(new ParameterizedTypeReference<List<Movie>>() {});
        return movieList;
    }

    public String chatplace(String tone, String message) {
        return chatClient.prompt()
                .user(message)
                .system(sp->sp.text(system_prompt)
                        .param("tone", tone)
                )
                .call()
                .content();
    }

    public String getResponse(String message){
        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }

    public void startChat(){
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter your message:");
        while (true){
            String message=scanner.nextLine();
            if(message.equals("exit")){
                System.out.println("Exiting chat...");
                break;
            }
            String response=getResponse(message);
            System.out.println("Bot: " + response);
        }
        scanner.close();
    }
}
