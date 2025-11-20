// src/main/java/com/yourorg/bloodbank/config/SecurityConfig.java
package com.yourorg.bloodbank.config;

import com.yourorg.bloodbank.security.JwtFilter;
import com.yourorg.bloodbank.security.JwtUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfigurationSource;

@Configuration
public class SecurityConfig {

    private final JwtUtils jwtUtils;
    private final CorsConfigurationSource corsConfigurationSource;

    public SecurityConfig(JwtUtils jwtUtils, CorsConfigurationSource corsConfigurationSource){
        this.jwtUtils = jwtUtils;
        this.corsConfigurationSource = corsConfigurationSource;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        JwtFilter jwtFilter = new JwtFilter(jwtUtils);

        http
            .cors().configurationSource(corsConfigurationSource) // use our CORS config
            .and()
            .csrf().disable()
            .authorizeHttpRequests(auth -> auth
                // allow preflight requests
                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                // authentication endpoints should be public
                .requestMatchers("/api/auth/**").permitAll()

                // hospitals listing is public
                .requestMatchers("/api/hospitals", "/api/hospitals/**").permitAll()

                // allow anonymous GET on deliveries list (so front-end can GET without login)
                .requestMatchers(HttpMethod.GET, "/api/deliveries").permitAll()

                // everything else under /api/deliveries requires auth (e.g. PUT status)
                .requestMatchers("/api/deliveries/**").authenticated()

                // other API endpoints — adapt as you need
                .anyRequest().permitAll()
            )
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
