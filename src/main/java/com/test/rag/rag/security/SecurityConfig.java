package com.test.rag.rag.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AnonymousAuthenticationFilter;

import java.time.Duration;

@Configuration
public class SecurityConfig {

    @Value("${chat.api-key:}")
    private String apiKey;

    @Value("${chat.rate.capacity:100}")
    private long rateCapacity;

    @Value("${chat.rate.period:60}")
    private long ratePeriodSeconds;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        // ✅ Public endpoints (no auth, no filters)
                        .requestMatchers(
                                "/actuator/**",
                                "/h2-console/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/v3/api-docs/**"
                        ).permitAll()
                        // ✅ Protected endpoints
                        .requestMatchers("/api/v1/chat/**").authenticated()
                        // everything else denied
                        .anyRequest().denyAll()
                )
                // 👇 Only attach filters inside the DSL so they apply to protected APIs
                .securityMatcher("/api/v1/chat/**")
                .addFilterBefore(new RateLimitFilter(rateCapacity, Duration.ofSeconds(ratePeriodSeconds)),
                        AnonymousAuthenticationFilter.class)
                .addFilterBefore(new ApiKeyAuthFilter(apiKey),
                        AnonymousAuthenticationFilter.class)
                .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()));

        return http.build();
    }
}
