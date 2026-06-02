package com.ex05.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity(securedEnabled = true)
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/auth/**").permitAll()
                        .requestMatchers("/public/**").permitAll()

                        .requestMatchers("/admin/**").hasRole("ADMIN")

                        .requestMatchers("/moderator/**")
                        .hasAnyRole("GAME_MODERATOR", "ADMIN")

                        .requestMatchers("/games/play/**", "/items/buy/**", "/comments/**")
                        .hasAnyRole("PLAYER", "GAME_MODERATOR", "ADMIN")

                        .requestMatchers("/profile/**")
                        .authenticated()

                        .anyRequest().authenticated()
                );

        return http.build();
    }
}