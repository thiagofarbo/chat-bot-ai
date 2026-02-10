package com.chatbot.domain;

import java.util.List;

public interface ArticleAssistant {
    String answer(String message);

    List<String> getQuestionsByUserId(String userId);
}
