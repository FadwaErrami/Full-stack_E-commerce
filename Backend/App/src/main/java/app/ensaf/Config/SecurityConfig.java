package app.ensaf.Config;

import app.ensaf.security.JwtFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

private final JwtFilter jwtFilter;

public SecurityConfig(JwtFilter jwtFilter) {
    this.jwtFilter = jwtFilter;
}

@Bean
SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http
        .csrf(csrf -> csrf.disable())
        .authorizeHttpRequests(auth -> auth
            // Endpoints publics (pas besoin d'authentification)
            .requestMatchers(
                "/api/auth/**",          // Inscription / login
                "/api/users/create",     // Création manuelle depuis Postman
                "/api/test/public",      // Endpoint public de test
                "/error",
                "/swagger-ui/**",
                "/v3/api-docs/**"
            ).permitAll()
            
            // Endpoints avec rôles spécifiques
            .requestMatchers("/api/test/admin").hasRole("ADMIN")
            .requestMatchers("/api/users/all").hasAnyRole("ADMIN", "MANAGER")
            
            // Tous les autres endpoints nécessitent une authentification
            .anyRequest().authenticated()
        )
        .sessionManagement(session -> 
            session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
        )
        .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

    return http.build();
}

@Bean
PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
}

}