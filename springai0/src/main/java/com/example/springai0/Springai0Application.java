package com.example.springai0;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Springai0Application {
	public static void main(String[] args) {
		SpringApplication.run(Springai0Application.class, args);
	}
    // 스프링 부트 초기화 마지막 단계에서 수행 시켜 줌
	@Bean
	public CommandLineRunner runner(ChatModel model) {
		System.out.println("초기화 과정에서 자동으로 생성된 ChatModel 객체 : " +  model);
		return args -> {
			String response = model.call("스티브 잡스의 명언을 세 개 알려줘");
			System.out.println("[결과] " + response);
			System.out.println("[결과] " + model.call("네 이름을 알려줘"));
		};
	}
}
