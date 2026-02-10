package com.chatbot.repository;

import com.chatbot.domain.RevokedToken;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface RevokedTokenRepository extends MongoRepository<RevokedToken, String> {
    Optional<RevokedToken> findByToken(String token);
}
