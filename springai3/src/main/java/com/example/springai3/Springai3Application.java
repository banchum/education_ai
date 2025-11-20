package com.example.springai3;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Springai3Application {

	public static void main(String[] args) {
		SpringApplication.run(Springai3Application.class, args);
	}

	@Bean
	public CommandLineRunner runner(ChatModel model) {
		System.out.println("초기화 과정에서 자동으로 생성된 ChatModel 객체 : " +  model);
		return args -> {
			String response =model.call("스티브잡스의 명언을 세 개 알려줘 그리고 네 이름도 알려줘");
			System.out.println("[결과] " + response);
		};
	}
}
