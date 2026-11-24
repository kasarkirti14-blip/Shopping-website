package com.telusko.Springecom1.config;

import com.telusko.Springecom1.security.JwtAuthenticationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthFilter;
    private final AuthenticationProvider authenticationProvider;

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .authorizeHttpRequests(auth -> auth
                        // 1. Public Authentication Endpoints
                        .requestMatchers("/api/auth/**", "/error").permitAll()

                        // 2. Allow Public Access to Read Products (GET calls for home/search/product details)
                        .requestMatchers(HttpMethod.GET, "/api/products/**", "/api/product/**").permitAll()

                        // 3. Secured Product Modifications (Add, Update, Delete requires Authentication)
                        .requestMatchers(HttpMethod.POST, "/api/product/**", "/api/products/**").authenticated()
                        .requestMatchers(HttpMethod.PUT, "/api/product/**", "/api/products/**").authenticated()
                        .requestMatchers(HttpMethod.DELETE, "/api/product/**", "/api/products/**").authenticated()

                        // 4. Secured Cart, Orders, and Payment Endpoints
                        .requestMatchers("/api/cart/**", "/api/payments/**").authenticated()
                        .requestMatchers("/api/orders/**").hasAnyAuthority("CUSTOMER", "ADMIN", "ROLE_CUSTOMER", "ROLE_ADMIN")

                        // 5. Require Authentication for all other endpoints
                        .anyRequest().authenticated()
                )
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authenticationProvider(authenticationProvider)
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    // Explicit CORS definition allowing React app (port 5173) to send requests and headers
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(List.of("http://localhost:5173")); // Front-end Vite Dev Server URL
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("Authorization", "Content-Type", "Accept", "X-Requested-With"));
        config.setExposedHeaders(List.of("Authorization"));
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }
}