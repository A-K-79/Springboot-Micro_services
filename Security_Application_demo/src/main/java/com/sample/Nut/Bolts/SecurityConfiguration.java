package com.sample.Nut.Bolts;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;



@Configuration
@EnableWebSecurity
public class SecurityConfiguration {
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .anyRequest().authenticated()
            )
            //.formLogin(form -> form.successHandler(loginSuccessHandler()))
            .httpBasic(Customizer.withDefaults());

            return http.build();
    }

    // @Bean
    // public AuthenticationSuccessHandler loginSuccessHandler() {
    //     return (request, response, authentication) -> {
    //         boolean isAdmin = authentication.getAuthorities().stream()
    //                 .anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN"));
    //         if (isAdmin) {
    //             response.sendRedirect("/admin");
    //             return;
    //         }

    //         response.sendRedirect("/user1");
    //     };
    // }

    @Bean
    public UserDetailsService userDetailsService() {
         UserDetails user1 = User.withUsername("user1").password("{noop}1111").roles("USER1").build();
         UserDetails admin = User.withUsername("admin").password("{noop}2222").roles("ADMIN").build();
        return new InMemoryUserDetailsManager(user1, admin);
    }
}
