package com.example.springai4;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.ollama.api.OllamaModel;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Springai4Application {

	public static void main(String[] args) {
		SpringApplication.run(Springai4Application.class, args);
	}
	@Bean
	public CommandLineRunner runner1(ChatModel model) {
		System.out.println("runner1 : " + model);
		return args -> {
			String response = model.call("너에 대해서 소개해줘");
			System.out.println("-".repeat(100));
			System.out.println("[ 결과1 ] " + response);
		};
	}
	@Bean
	public CommandLineRunner runner2(ChatModel chatModel) {
		System.out.println("runner2 : " + chatModel);
		return args -> {
			ChatResponse response = chatModel.call(
					new Prompt("너에 대해서 소개해줘",
					                  ChatOptions.builder().model(String.valueOf(OllamaModel.LLAVA)).build()
					)
			);
			System.out.println("-".repeat(100));
			System.out.println("[ 결과2 ] " + response.getResult().getOutput().getText());
		};
	}
}
