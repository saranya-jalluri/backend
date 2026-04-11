package com.klu;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.klu.entity.User;
import com.klu.repository.UserRepository;

@SpringBootApplication
public class HeritageApplication {

    public static void main(String[] args) {
        SpringApplication.run(HeritageApplication.class, args);
    }

    // 🔥 ADD THIS HERE
    @Bean
    CommandLineRunner init(UserRepository repo) {
        return args -> {
            if (repo.findByEmail("admin@gmail.com") == null) {
                User admin = new User();
                admin.setEmail("admin@gmail.com");
                admin.setPassword("admin123");
                admin.setRole("admin");
                repo.save(admin);

                System.out.println("✅ Admin user created!");
            }
        };
    }
}