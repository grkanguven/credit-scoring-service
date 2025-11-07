//package com.credit.creditscoringservice;
//
//import com.credit.creditscoringservice.entity.User;
//import com.credit.creditscoringservice.repository.UserRepository;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//
//@Configuration
//public class TestUserSetup {
//
//    @Bean
//    CommandLineRunner init(UserRepository userRepository) {
//        return args -> {
//            if (userRepository.findByUsername("newtestuser").isEmpty()) {
//                BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
//                User user = new User();
//                user.setUsername("newtestuser");
//                user.setEmail("newtestuser@example.com");
//                user.setPassword(encoder.encode("123456")); //  hash
//                user.setRole("ROLE_USER");
//                userRepository.save(user);
//                System.out.println("New test user created: newtestuser / 123456");
//            }
//        };
//    }
//}
