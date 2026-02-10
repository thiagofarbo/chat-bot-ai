package com.chatbot.config;

import com.chatbot.repository.UserLoginRepository;
import com.chatbot.domain.UserLogin;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer implements CommandLineRunner {

    private final UserLoginRepository repo;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserLoginRepository repo, PasswordEncoder passwordEncoder) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if (repo.findByUsername("admin").isEmpty()) {
            UserLogin u = new UserLogin();
            u.setUsername("admin");
            u.setPassword(passwordEncoder.encode("Tgo1234@"));
            repo.save(u);
            System.out.println("Created admin user with username=admin and password=Tgo1234@ (hashed in DB)");
        }
    }
}
