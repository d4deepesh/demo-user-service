package com.example.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/actuator/health", "/actuator/info").permitAll()  // public endpoints
                        .requestMatchers("/actuator/**").authenticated()                    // secure other actuator
                        //.anyRequest().authenticated()                                      // secure APIs
                        .anyRequest().permitAll()                                         // All normal APIs are public
                )
                .httpBasic(Customizer.withDefaults())     // enable Basic Auth
                .csrf(csrf -> csrf.disable());            // disable CSRF for APIs

        return http.build();
    }
}
