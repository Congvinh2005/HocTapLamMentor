package com.springmasterclass.study.security;

import com.springmasterclass.study.security.jwt.JwtAuthenticationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    @Lazy
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public UserDetailsService userDetailsService(){
        UserDetails userDetails = User.builder()
                .username("admin")
                .password("$2a$12$EoJ8D1Yq4rRND8A/DLV8Xe1w0Ya7rLtSk9qRoliOezfNCtE3Jwd4m")
                .roles("ADMIN", "USER", "MANAGER")
                .build();
        return new InMemoryUserDetailsManager(userDetails);

    }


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
                        .requestMatchers("/api/v1/auth/**").permitAll()
                        .anyRequest().authenticated()
                )
                .sessionManagement(session-> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }
}
