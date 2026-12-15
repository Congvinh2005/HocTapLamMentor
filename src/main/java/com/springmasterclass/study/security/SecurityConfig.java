package com.springmasterclass.study.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // Bean định nghĩa chuỗi filter bảo mật cho toàn ứng dụng.
    @Bean
    public SecurityFilterChain securityFilterChain (HttpSecurity http){
        http
                // Tắt CSRF: REST stateless dùng Bearer token (không cookie) -> CSRF không áp dụng.
                .csrf(AbstractHttpConfigurer::disable)
                // Bật CORS: Spring Security tự tìm bean CorsConfigurationSource (theo type) bên dưới.
                .cors(Customizer.withDefaults())
                //Phần quyền cho endpoints
                .authorizeHttpRequests(auth-> auth
                        .requestMatchers("/api/v1/categories/**").permitAll()
                        .anyRequest().authenticated()
                )
                .sessionManagement(session-> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                );
        return http.build();
    }
}
