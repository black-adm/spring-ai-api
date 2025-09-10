package com.syscode42.apiai.controller;

import com.syscode42.apiai.dto.ChatMessage;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @PostMapping("/ai")
    ChatMessage chat(@RequestBody ChatMessage message) {
        var response = this.chatClient
                .prompt()
                .user(message.message())
                .call()
                .content();

        return new ChatMessage(response);
    }
}
