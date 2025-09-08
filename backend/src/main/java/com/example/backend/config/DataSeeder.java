package com.example.backend.config;

import com.example.backend.user.User;
import com.example.backend.user.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCrypt;

@Configuration
public class DataSeeder {

    @Bean
    public org.springframework.boot.CommandLineRunner seedAdminUser(UserRepository users) {
        return args -> {
            String email = "admin@example.com";
            if (users.findByEmail(email).isEmpty()) {
                User u = new User();
                u.setName("Admin");
                u.setEmail(email);
                u.setPasswordHash(BCrypt.hashpw("12345", BCrypt.gensalt()));
                users.save(u);
            }
        };
    }
}


