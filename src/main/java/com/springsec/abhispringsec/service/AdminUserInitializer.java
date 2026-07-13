package com.springsec.abhispringsec.service;

import com.springsec.abhispringsec.entity.Users;
import com.springsec.abhispringsec.repository.UserDetailsReporitory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminUserInitializer {
    @Bean
    public CommandLineRunner createAdminUser(UserDetailsReporitory userDetailsReporitory, PasswordEncoder passwordEncoder){
        return args -> {
            if(userDetailsReporitory.findByUsername("admin").isEmpty()){
                Users admin = new Users();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin1234"));
                admin.setRole("ROLE_ADMIN");

                userDetailsReporitory.save(admin);
                System.out.println("Admin User Created");
            }

        };
    }
}
