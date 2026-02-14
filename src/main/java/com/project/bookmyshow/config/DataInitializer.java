package com.project.bookmyshow.config;

import com.project.bookmyshow.model.User;
import com.project.bookmyshow.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    private final UserRepository userRepository;

    public DataInitializer(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) {

        if (userRepository.findByEmail("admin@bms.com").isEmpty()) {

            User admin = new User();
            admin.setName("Admin");
            admin.setEmail("admin@bms.com");
            admin.setPassword("admin123");
            admin.setPhoneNumber("9999999999");
            admin.setRole("ROLE_ADMIN");

            userRepository.save(admin);
        }
    }
}
