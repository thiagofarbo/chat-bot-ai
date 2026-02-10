package com.chatbot.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "user-messages")
public class User {

    @Id
    private String id;

    private String username;

    private List<String> messages;

    public User(String username, List<String> messages) {
        this.username = username;
        this.messages = messages;
    }
}
