package com.chatbot.service;

import com.chatbot.domain.ArticleAssistant;
import com.chatbot.config.llm.ChatBotConfiguration;
import com.chatbot.domain.UserMessage;
import com.chatbot.repository.CustomUserRepository;
import com.chatbot.repository.UserRepository;
import com.chatbot.domain.User;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.input.Prompt;
import dev.langchain4j.model.input.PromptTemplate;
import dev.langchain4j.model.openai.OpenAiChatModel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.bson.Document;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.util.CollectionUtils;

import java.time.Duration;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ChatBotService implements ArticleAssistant, CustomUserRepository {

    @Value("${app.openai.apiKey}")
    private String apiKey;

    private final UserRepository userRepository;

    private final MongoTemplate mongoTemplate;

    private final ChatBotConfiguration configuration;

    @Override
    public String answer(String message) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = null;
        if (auth != null && auth.isAuthenticated()) {
            Object principal = auth.getPrincipal();
            if (principal instanceof UserDetails) {
                username = ((UserDetails) principal).getUsername();
            } else if (principal instanceof String) {
                username = (String) principal;
            }
        }

        UserMessage userMessage = new UserMessage(message);

        PromptTemplate template = PromptTemplate.from("Você é um engenheiro de software Sr com bastante experiencia. Você deve fornecer respostas para a seguinte pergunta:" +
                " {{message}}. Use uma linguagem técnica apropriada para engenheiros de software experientes, porem resumidas.");

        Map<String, Object> mapa = new HashMap<>();
        mapa.put("message", userMessage.message());
        Prompt prompt = template.apply(mapa);

        ChatLanguageModel customModel = OpenAiChatModel.builder()
                .apiKey(apiKey)
                .modelName("gpt-4o-mini")
                .temperature(0.7)
                .timeout(Duration.ofSeconds(60))
                .logRequests(true)
                .logResponses(true)
                .build();

        String modelResponse = customModel.chat(prompt.text());

        saveUserMessage(username, message);

        return modelResponse;
    }

    @Override
    public List<String> getQuestionsByUserId(final String username) {

        List<String> userMessages = getMessagesByUsername(username);
        return userMessages;
    }

    private void saveUserMessage(final String username, final String message){
        User user = new User(username, List.of(message));
        this.userRepository.save(user);
    }

    @Override
    public List<String> getMessagesByUsername(final String username) {

        Query query = new Query();
        query.addCriteria(Criteria.where("username").is(username));
        query.fields().include("messages");

        final List<User> user = mongoTemplate.find(query, User.class, "user-messages");
        log.info("User {} encontrado para o suername: {}", user, username);

        List<String> messages = new ArrayList<>();
        user.stream().flatMap(p -> p.getMessages().stream()).forEach(messages::add);

        return messages;
    }
}
