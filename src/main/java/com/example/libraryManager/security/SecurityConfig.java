package com.example.libraryManager.security;

import com.example.libraryManager.service.CustomerDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration // Indique que cette classe est une configuration Spring (remplace XML)
@EnableWebSecurity // Active Spring Security dans le projet
@EnableMethodSecurity // Active la sécurité au niveau des méthodes (@PreAuthorize, @Secured)
public class SecurityConfig {

    private final CustomerDetailsService userDetailsService; // Service personnalisé pour récupérer les infos utilisateurs

    public SecurityConfig(CustomerDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService; // Injection du service pour l'authentification
    }

    @Bean //transforme l’objet créé par la méthode en “bean Spring” qu'on peut utiliser partout dans l'application via injection (@Autowired ou constructeur).
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        // Configuration principale de la sécurité HTTP
        http
                .csrf(csrf -> csrf.disable()) // Désactive la protection CSRF (utile pour les API REST)
                .cors(Customizer.withDefaults()) // Active CORS (Cross-Origin Resource Sharing) avec configuration par défaut
                .authorizeHttpRequests(auth -> auth
                        // Définition des accès selon les rôles
                        .requestMatchers("/api/admin/**").hasRole("ADMIN") // Seules les admins peuvent accéder aux endpoints commençant par /api/admin/
                        .requestMatchers("/api/members/**").hasRole("MEMBER") // Seuls les membres peuvent accéder à /api/members/**
                        .requestMatchers("/api/auth/register").permitAll() // Tout le monde peut s'inscrire
                        .requestMatchers("/api/auth/login").permitAll() // Tout le monde peut se connecter
                        .requestMatchers(
                                "/swagger-ui/**",
                                "/v3/api-docs/**"
                        ).permitAll() // Swagger (documentation) accessible à tous
                        .anyRequest().authenticated() // Toutes les autres requêtes nécessitent une authentification
                )
                .httpBasic(Customizer.withDefaults()); // Utilisation de l’authentification HTTP Basic (login/password simple)

        return http.build(); // Construction du SecurityFilterChain
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        // Fournit le AuthenticationManager qui gère l'authentification des utilisateurs
        return configuration.getAuthenticationManager();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        // Configuration CORS personnalisée pour autoriser les requêtes venant du frontend
        CorsConfiguration configuration = new CorsConfiguration();

        configuration.setAllowedOrigins(List.of("http://localhost:4200")); // Autorise les requêtes depuis Angular (ou autre frontend)
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS")); // Méthodes HTTP autorisées
        configuration.setAllowedHeaders(List.of("*")); // Tous les headers sont autorisés
        configuration.setAllowCredentials(true); // Permet l’envoi des cookies / JWT

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration); // Applique cette config à toutes les routes

        return source;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        // Bean pour encoder les mots de passe en utilisant BCrypt
        // Utile pour stocker les mots de passe hashés dans la BDD
        return new BCryptPasswordEncoder();
    }
}