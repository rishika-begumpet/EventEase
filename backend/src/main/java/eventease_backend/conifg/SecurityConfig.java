package eventease_backend.conifg;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.http.HttpMethod;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;

import eventease_backend.security.JwtAuthenticationFilter;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import jakarta.servlet.DispatcherType;

    @Configuration
    @EnableWebSecurity
    public class SecurityConfig {

        private final JwtAuthenticationFilter jwtAuthenticationFilter;

        public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
            this.jwtAuthenticationFilter = jwtAuthenticationFilter;
        }
        @Bean
        public AuthenticationManager authenticationManager(
                AuthenticationConfiguration configuration)
                throws Exception {

            return configuration.getAuthenticationManager();
        }


        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http)
                throws Exception {

            http
                    .csrf(csrf -> csrf.disable())
                    .sessionManagement(session ->
                            session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                    )
                    .authorizeHttpRequests(auth -> auth
                            .requestMatchers("/api/health").permitAll()
                            .requestMatchers(HttpMethod.POST, "/api/users").permitAll()
                            .requestMatchers(HttpMethod.POST, "/api/auth/login").permitAll()
                            .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
                            .requestMatchers("/api/admin/**").hasRole("ADMIN")
                            .requestMatchers(HttpMethod.GET, "/api/users/me").authenticated()
                            .requestMatchers(HttpMethod.PUT, "/api/users/me").authenticated()
                            .requestMatchers(HttpMethod.GET, "/api/users/*").hasRole("ADMIN")
                            .requestMatchers(HttpMethod.PUT, "/api/users/**").hasRole("ADMIN")
                            .requestMatchers(HttpMethod.DELETE, "/api/users/**").hasRole("ADMIN")
                            .requestMatchers("/api/organizer/**").hasAnyRole("ORGANIZER", "ADMIN")
                            .requestMatchers("/api/customer/**").hasAnyRole("CUSTOMER", "ADMIN")
                            .requestMatchers(HttpMethod.GET, "/api/users").hasRole("ADMIN")
                            .requestMatchers(HttpMethod.POST, "/api/events").hasAnyRole("ORGANIZER", "ADMIN")
                            .requestMatchers(HttpMethod.GET, "/api/events/my-events").hasAnyRole("ORGANIZER", "ADMIN")
                            .requestMatchers(HttpMethod.GET, "/api/events/published").permitAll()
                            .requestMatchers(HttpMethod.POST, "/api/events/*/publish")
                            .hasAnyRole("ORGANIZER", "ADMIN")
                            .anyRequest().authenticated()
                    );


            http.addFilterBefore(
                    jwtAuthenticationFilter,
                    UsernamePasswordAuthenticationFilter.class
            );

            return http.build();
        }
    }

