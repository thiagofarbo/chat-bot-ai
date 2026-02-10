package com.chatbot.controller;

import com.chatbot.service.ChatBotService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ChatBotController {

    private final ChatBotService chatBotService;

    @GetMapping("/chat-bot")
    public String answer(@RequestParam("message") final String message) {
        return chatBotService.answer(message);
    }

    @GetMapping("/get-questions/{username}")
    public List<String> getQuestionsByUserId(@PathVariable final String username) {
        return chatBotService.getQuestionsByUserId(username);
    }
}
