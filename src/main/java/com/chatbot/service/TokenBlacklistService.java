package com.chatbot.service;

import com.chatbot.repository.RevokedTokenRepository;
import com.chatbot.domain.RevokedToken;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TokenBlacklistService {

    private final RevokedTokenRepository revokedTokenRepository;

    public void revokeToken(String token, Date expiry) {
        RevokedToken rt = new RevokedToken();
        rt.setToken(token);
        rt.setExpiry(expiry);
        revokedTokenRepository.save(rt);
    }

    public boolean isTokenRevoked(String token) {
        Optional<RevokedToken> found = revokedTokenRepository.findByToken(token);
        if (found.isEmpty()) return false;
        RevokedToken rt = found.get();
        // optionally remove expired revoked tokens
        if (rt.getExpiry() != null && rt.getExpiry().before(new Date())) {
            revokedTokenRepository.delete(rt);
            return false;
        }
        return true;
    }
}
