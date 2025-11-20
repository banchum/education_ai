package com.example.springai10;

import com.example.springai10.service.ChatService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Flux;

import java.util.stream.Collectors;

@SpringBootTest
class ChatServiceTest {

    @Autowired
    ChatService service;

    @Test
    void syncChatTest() {
      String res_string = service.syncChat("Spring AI 에 대해서 정리해줘");
      System.out.println(res_string);
    }

    @Test
    void streamChatTest() {
        Flux<String> fluxString = service.streamChat("Spring AI 에 대해서 정리해줘");
        fluxString.collectList().block().stream().forEach(System.out::println);
    }
}
