package com.raw.database.config;

import com.raw.database.model.User;
import com.raw.database.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedUsers(UserRepository repo, PasswordEncoder encoder)
    {
        return args -> 
        {
            if (repo.count() == 0) 
            {
                User admin = new User();
                admin.setUsername("raw_secretary");
                admin.setPassword(encoder.encode("admin123"));
                admin.setRole("ROLE_ADMIN");
                repo.save(admin);
                for (int i=1;i<=5;i++)
                {
                    User u = new User();
                    u.setUsername("secretary"+i);
                    u.setPassword(encoder.encode("user123"+i));
                    u.setRole("ROLE_USER");
                    repo.save(u);
                }
            }
        };
    }
}
