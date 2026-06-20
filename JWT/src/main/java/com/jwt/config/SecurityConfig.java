// This file is used to configure security settings for the application. 
// It defines a bean for password encoding using BCryptPasswordEncoder, which is a widely used algorithm for hashing passwords securely. 
// By defining this bean, it allows other parts of the application to use it for encoding passwords before storing them in the database or for verifying user credentials during authentication.

package com.jwt.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor // dependency injection for jwtAuthentication
public class SecurityConfig {

    private final JwtAuthentication jwtAuthentication; // dependency injection
    @Bean
    public PasswordEncoder passwordEncoder(){
            return new BCryptPasswordEncoder();
        }
        
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        http
        .csrf(csrf->csrf.disable()) // Cross Site Request Forgery
        .headers(headers->headers.frameOptions(frame->frame.disable()))  // i frames 

        .sessionManagement(
            sm->sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .authorizeHttpRequests(auth->auth.requestMatchers("/login**","/register","/h2-console/**").permitAll()
    .anyRequest().authenticated()).addFilterBefore(jwtAuthentication, UsernamePasswordAuthenticationFilter.class);
    return http.build();
    }
    
}