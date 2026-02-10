package com.chatbot.repository;

import com.chatbot.domain.User;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import java.util.List;

@Component
public interface CustomUserRepository {

    List<String> getMessagesByUsername(String username);
}
