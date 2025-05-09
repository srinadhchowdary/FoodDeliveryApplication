package com.example.foodiesapi.config;

import com.example.foodiesapi.service.AppUserDetailsService;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.List;

@Configuration // Marks this class as a configuration class (like a settings file)
@EnableWebSecurity // Enables Spring Security for your application
@AllArgsConstructor
public class SecurityConfig {

    private final AppUserDetailsService userDetailsService;


    /**
     * This method defines the security filter chain.
     * It tells Spring Security which APIs are public and which are protected (need authentication).
     * It also disables CSRF (not needed for stateless REST APIs),
     * enables CORS (to allow frontend apps to call this backend),
     * and sets the session management to STATELESS (no server-side sessions, good for JWT).
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .cors(Customizer.withDefaults()) // Enable CORS using the corsFilter() bean
                .csrf(AbstractHttpConfigurer::disable) // Disable CSRF protection (we're using a stateless API)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/register", "/api/login", "/api/foods/**") // These endpoints are public
                        .permitAll()
                        .anyRequest().authenticated() // All other endpoints require authentication
                )
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS) // Don't use server sessions (JWT-based)
                );

        return http.build(); // Return the configured SecurityFilterChain
    }

    /**
     * This bean provides the password encoder.
     * We use BCrypt, which is a strong hashing algorithm for storing passwords securely.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * This bean defines the CORS filter.
     * It allows frontend applications (like React or Angular apps) to make requests to this backend.
     * You can customize which domains are allowed, what methods they can use, and what headers they can send.
     */
    @Bean
    public CorsFilter corsFilter() {
        return new CorsFilter(corsConfigurationSource()); // Use the method below to configure the rules
    }

    /**
     * This method returns a CORS configuration source.
     * It defines which frontend URLs (origins) are allowed to access your backend,
     * what HTTP methods (GET, POST, etc.) are allowed,
     * which headers are allowed (like Authorization for JWT),
     * and whether credentials like cookies or tokens are allowed to be sent.
     */
    private UrlBasedCorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration config = new CorsConfiguration();

        // These are the frontend apps (running on different ports) that are allowed to call your backend
        //config.setAllowedOrigins(List.of("*")); // Use specific domains in production
        config.setAllowedOrigins(List.of("http://localhost:5173", "http://localhost:5174"));

        // These are the HTTP methods the frontend is allowed to use
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"));

        // These are the headers the frontend can include in requests
        config.setAllowedHeaders(List.of("Authorization", "Content-Type"));

        // Allow credentials (like cookies or tokens) to be sent with requests
        config.setAllowCredentials(true);

        // Register the configuration for all URL paths
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config); // Apply to all endpoints

        return source;
    }

    @Bean
    public AuthenticationManager authenticationManager(){
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return new ProviderManager(authProvider);
    }

}
