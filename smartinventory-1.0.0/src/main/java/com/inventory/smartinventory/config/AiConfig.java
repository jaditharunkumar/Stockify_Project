package com.inventory.smartinventory.config;

import org.springframework.context.annotation.*;
import org.springframework.ai.chat.client.ChatClient;

@Configuration
public class AiConfig {
	@Bean
	ChatClient chatClient(ChatClient.Builder builder) {
		return builder.build();
	}
}
