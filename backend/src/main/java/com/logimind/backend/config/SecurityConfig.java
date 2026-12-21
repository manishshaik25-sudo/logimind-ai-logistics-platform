
package com.logimind.backend.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;

@Configuration
public class SecurityConfig {

    @Bean
    PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories
                .createDelegatingPasswordEncoder();
    }

    @Bean
    UserDetailsService users(
            @Value("${logimind.auth.password:}") String password,
            PasswordEncoder passwordEncoder) {

        if (password.length() < 12) {
            throw new IllegalStateException(
                "Set APP_PASSWORD to at least 12 characters"
            );
        }

        return new InMemoryUserDetailsManager(
            User.withUsername("operator")
                .password(passwordEncoder.encode(password))
                .roles("OPERATOR")
                .build()
        );
    }

    @Bean
    SecurityFilterChain security(HttpSecurity http) throws Exception {

        return http
            .authorizeHttpRequests(a -> a
                .requestMatchers("/api/health").permitAll()
                .anyRequest().authenticated()
            )
            .formLogin(f -> f.defaultSuccessUrl("/", true))
            .logout(l -> l.logoutSuccessUrl("/login"))
            .csrf(c -> c.csrfTokenRepository(
                CookieCsrfTokenRepository.withHttpOnlyFalse()
            ))
            .build();
    }
}
