package com.springsec.abhispringsec.service;

import com.springsec.abhispringsec.entity.Role;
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
                admin.setRole(Role.ADMIN);

                userDetailsReporitory.save(admin);
                System.out.println("Admin User Created");
            }

            if(userDetailsReporitory.findByUsername("user").isEmpty()){
                Users user = new Users();
                user.setUsername("user");
                user.setPassword(passwordEncoder.encode("user1234"));
                user.setRole(Role.USER);

                userDetailsReporitory.save(user);
                System.out.println("Admin User Created");
            }

        };
    }
}
