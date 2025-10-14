package co.Nitish.user_security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
  //  try to read the file and update 
@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api").permitAll()
                        .requestMatchers("/api/user").hasRole("USER")
                        .requestMatchers("/api/admin").hasRole("ADMIN") // New rule for ADMIN
                        .anyRequest().authenticated()
                )
                .formLogin(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    public InMemoryUserDetailsManager userDetailsService() {
        // Create users with username, password, and roles
        UserDetails user = User.withUsername("user")
                .password("user123") // Plain text password (for now)
                .roles("USER") // This grants the authority "ROLE_USER"
                .build();

        UserDetails admin = User.withUsername("admin")
                .password("admin123")
                .roles("ADMIN") // Grants the authority "ROLE_ADMIN"
                .build();

        // Create a second user with the USER role
        UserDetails nitish = User.withUsername("nitish")
                .password("nitish123")
                .roles("USER")
                .build();

        // Return the InMemoryUserDetailsManager with our created users
        return new InMemoryUserDetailsManager(user, admin, nitish);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        // !! WARNING !! This is only for learning.
        // It stores passwords in plain text. NEVER use this in production.
        return NoOpPasswordEncoder.getInstance();
    }
}
