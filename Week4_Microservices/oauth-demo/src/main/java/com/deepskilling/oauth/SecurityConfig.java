package com.deepskilling.oauth;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

/** OAuth 2.1 / OIDC login with an Authorization Server (e.g. Google, Okta, Keycloak). */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(a -> a
                    .requestMatchers("/", "/login/**", "/error").permitAll()
                    .anyRequest().authenticated())
            .oauth2Login(l -> {})  // enables /oauth2/authorization/{registrationId}
            .logout(l -> l.logoutSuccessUrl("/").permitAll());
        return http.build();
    }
}
