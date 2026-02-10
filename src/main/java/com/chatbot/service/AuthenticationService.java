package com.chatbot.service;

import com.chatbot.repository.UserLoginRepository;
import com.chatbot.domain.UserLogin;
import com.chatbot.config.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final UserLoginRepository userLoginRepository;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    public String authenticate(String username, String password) throws AuthenticationException {
        Optional<UserLogin> userOpt = userLoginRepository.findByUsername(username);
        if (userOpt.isEmpty()) {
            throw new RuntimeException("Usuário não encontrado");
        }

        // Delegate authentication to Spring Security. The UserDetailsService must return a
        // UserDetails with the encoded password stored in the database.
        try {
            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(username, password)
            );
        } catch (AuthenticationException ex) {
            throw new RuntimeException("Credenciais inválidas", ex);
        }

        // generate JWT
        return jwtUtil.generateToken(username);
    }
}
